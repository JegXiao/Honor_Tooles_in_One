package me.jegxiao.honortoolbox.core

import android.content.Context
import android.content.Intent
import android.content.pm.PackageInfo
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.provider.Settings
import androidx.core.content.FileProvider
import me.jegxiao.honortoolbox.BuildConfig
import me.jegxiao.honortoolbox.R
import org.json.JSONObject
import java.io.File
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL
import java.util.concurrent.Executors

data class UpdateInfo(
    val version: String,
    val releaseUrl: String,
    val apkUrl: String,
    val notes: String,
)

sealed class UpdateCheckResult {
    data class Available(val info: UpdateInfo) : UpdateCheckResult()
    data class UpToDate(val currentVersion: String) : UpdateCheckResult()
    data class Failed(val message: String) : UpdateCheckResult()
}

sealed class UpdateDownloadResult {
    data class Ready(val file: File) : UpdateDownloadResult()
    data class Failed(val message: String) : UpdateDownloadResult()
}

/**
 * 手动检查 GitHub Releases，并下载最新 APK 到 cacheDir/updates。
 * 不进行后台轮询；只有用户点击「检查更新」时才会发起网络请求。
 */
object UpdateChecker {

    const val APK_DOWNLOAD_URL =
        "https://github.com/JegXiao/Honor_Tooles_in_One/releases/latest/download/Honor_Tooles_in_One.apk"

    private const val API_URL =
        "https://api.github.com/repos/JegXiao/Honor_Tooles_in_One/releases/latest"
    private const val APK_MIME = "application/vnd.android.package-archive"
    private const val CONNECT_TIMEOUT_MS = 10_000
    private const val READ_TIMEOUT_MS = 20_000

    private val executor = Executors.newSingleThreadExecutor()
    private val mainHandler = Handler(Looper.getMainLooper())

    fun check(context: Context, callback: (UpdateCheckResult) -> Unit) {
        val appContext = context.applicationContext
        executor.execute {
            val result = try {
                val current = BuildConfig.VERSION_NAME
                var connection: HttpURLConnection? = null
                try {
                    val conn = openConnection(API_URL, current)
                    connection = conn
                    val code = conn.responseCode
                    when {
                        code == HttpURLConnection.HTTP_FORBIDDEN -> UpdateCheckResult.Failed(
                            appContext.getString(R.string.update_api_rate_limited)
                        )

                        code != HttpURLConnection.HTTP_OK -> UpdateCheckResult.Failed(
                            appContext.getString(R.string.update_http_error, code)
                        )

                        else -> {
                            val body = conn.inputStream.bufferedReader().use { it.readText() }
                            val json = JSONObject(body)
                            val tag = json.optString("tag_name").trim()
                            if (tag.isEmpty()) {
                                UpdateCheckResult.Failed(
                                    appContext.getString(R.string.update_bad_response)
                                )
                            } else {
                                val latest = VersionUtils.normalize(tag)
                                if (VersionUtils.compare(latest, current) > 0) {
                                    val apkUrl = findApkUrl(json)
                                    if (apkUrl == null) {
                                        UpdateCheckResult.Failed(
                                            appContext.getString(R.string.update_no_apk)
                                        )
                                    } else {
                                        UpdateCheckResult.Available(
                                            UpdateInfo(
                                                version = latest,
                                                releaseUrl = json.optString("html_url"),
                                                apkUrl = apkUrl,
                                                notes = json.optString("body"),
                                            )
                                        )
                                    }
                                } else {
                                    UpdateCheckResult.UpToDate(current)
                                }
                            }
                        }
                    }
                } finally {
                    connection?.disconnect()
                }
            } catch (_: Exception) {
                UpdateCheckResult.Failed(
                    appContext.getString(R.string.update_network_error)
                )
            }
            mainHandler.post { callback(result) }
        }
    }

    fun download(
        context: Context,
        info: UpdateInfo,
        onProgress: (Int) -> Unit,
        callback: (UpdateDownloadResult) -> Unit
    ) {
        val appContext = context.applicationContext
        executor.execute {
            var connection: HttpURLConnection? = null
            var target: File? = null
            val result = try {
                val dir = File(appContext.cacheDir, "updates").apply { mkdirs() }
                dir.listFiles()?.filter { it.isFile }?.forEach { it.delete() }

                val file = File(dir, "Honor_Tooles_in_One-${info.version}.apk")
                target = file

                val conn = openConnection(info.apkUrl, BuildConfig.VERSION_NAME)
                connection = conn
                val code = conn.responseCode
                if (code != HttpURLConnection.HTTP_OK) {
                    throw IOException(appContext.getString(R.string.update_http_error, code))
                }

                val total = conn.contentLengthLong
                if (total <= 0) {
                    mainHandler.post { onProgress(-1) }
                }
                conn.inputStream.use { input ->
                    file.outputStream().use { output ->
                        val buffer = ByteArray(64 * 1024)
                        var written = 0L
                        var lastPercent = -1
                        while (true) {
                            val read = input.read(buffer)
                            if (read < 0) break
                            output.write(buffer, 0, read)
                            written += read
                            if (total > 0) {
                                val percent = ((written * 100) / total)
                                    .toInt()
                                    .coerceIn(0, 100)
                                if (percent != lastPercent) {
                                    lastPercent = percent
                                    mainHandler.post { onProgress(percent) }
                                }
                            }
                        }
                    }
                }

                if (total > 0 && file.length() != total) {
                    throw IOException(appContext.getString(R.string.update_network_error))
                }

                val archive = packageArchiveInfo(appContext, file)
                    ?: throw IOException(appContext.getString(R.string.update_apk_invalid))
                if (archive.packageName != appContext.packageName) {
                    throw IOException(appContext.getString(R.string.update_package_mismatch))
                }
                if (versionCode(archive) <= BuildConfig.VERSION_CODE.toLong()) {
                    throw IOException(appContext.getString(R.string.update_version_not_newer))
                }

                UpdateDownloadResult.Ready(file)
            } catch (e: Exception) {
                target?.delete()
                UpdateDownloadResult.Failed(
                    e.message ?: appContext.getString(R.string.update_network_error)
                )
            } finally {
                connection?.disconnect()
            }
            mainHandler.post { callback(result) }
        }
    }

    fun hasInstallPermission(context: Context): Boolean =
        Build.VERSION.SDK_INT < Build.VERSION_CODES.O ||
            context.packageManager.canRequestPackageInstalls()

    fun install(context: Context, file: File): Boolean {
        if (!hasInstallPermission(context)) return false
        return try {
            val uri = FileProvider.getUriForFile(
                context,
                "${context.packageName}.fileprovider",
                file
            )
            val intent = Intent(Intent.ACTION_VIEW).apply {
                setDataAndType(uri, APK_MIME)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
            true
        } catch (_: Exception) {
            false
        }
    }

    fun openUnknownSourcesSettings(context: Context): Boolean {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.O) return false
        return try {
            context.startActivity(
                Intent(
                    Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                    Uri.parse("package:${context.packageName}")
                ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            )
            true
        } catch (_: Exception) {
            false
        }
    }

    private fun openConnection(url: String, currentVersion: String): HttpURLConnection =
        (URL(url).openConnection() as HttpURLConnection).apply {
            connectTimeout = CONNECT_TIMEOUT_MS
            readTimeout = READ_TIMEOUT_MS
            instanceFollowRedirects = true
            setRequestProperty("Accept", "application/vnd.github+json")
            setRequestProperty("User-Agent", "HonorToolbox/$currentVersion")
            setRequestProperty("X-GitHub-Api-Version", "2022-11-28")
        }

    private fun findApkUrl(json: JSONObject): String? {
        val assets = json.optJSONArray("assets") ?: return null
        var fallback: String? = null
        for (index in 0 until assets.length()) {
            val asset = assets.optJSONObject(index) ?: continue
            val name = asset.optString("name")
            val url = asset.optString("browser_download_url")
            if (url.isBlank()) continue
            if (name.equals("Honor_Tooles_in_One.apk", ignoreCase = true)) return url
            if (name.endsWith(".apk", ignoreCase = true)) fallback = url
        }
        return fallback
    }

    @Suppress("DEPRECATION")
    private fun packageArchiveInfo(context: Context, file: File): PackageInfo? =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            context.packageManager.getPackageArchiveInfo(
                file.absolutePath,
                PackageManager.PackageInfoFlags.of(0)
            )
        } else {
            context.packageManager.getPackageArchiveInfo(file.absolutePath, 0)
        }

    private fun versionCode(info: PackageInfo): Long =
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            info.longVersionCode
        } else {
            @Suppress("DEPRECATION")
            info.versionCode.toLong()
        }
}