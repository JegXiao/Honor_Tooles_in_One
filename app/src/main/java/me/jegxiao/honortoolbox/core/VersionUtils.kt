package me.jegxiao.honortoolbox.core

/** 版本号比较：支持 v1.4 / 1.5.0 这类常见 tag 与 versionName 写法。 */
object VersionUtils {

    fun normalize(version: String): String =
        version.trim().removePrefix("v").removePrefix("V")

    fun compare(a: String, b: String): Int {
        val left = parts(a)
        val right = parts(b)
        val size = maxOf(left.size, right.size)
        for (index in 0 until size) {
            val x = left.getOrElse(index) { 0 }
            val y = right.getOrElse(index) { 0 }
            if (x != y) return x.compareTo(y)
        }
        return 0
    }

    private fun parts(version: String): List<Int> =
        normalize(version)
            .split(Regex("[^0-9]+"))
            .filter { it.isNotEmpty() }
            .mapNotNull { it.toIntOrNull() }
}