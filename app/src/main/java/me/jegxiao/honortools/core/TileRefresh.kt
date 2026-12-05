package me.jegxiao.honortools.core

import android.content.ComponentName
import android.content.Context
import android.service.quicksettings.TileService
import me.jegxiao.honortools.tiles.NavTileService
import me.jegxiao.honortools.tiles.PerfTileService
import me.jegxiao.honortools.tiles.ScreenTimeoutTileService
import me.jegxiao.honortools.tiles.WirelessDebugTileService

/** 在应用内改了状态后，让四个控制中心磁贴重新读取并刷新。 */
fun requestTileRefresh(context: Context) {
    val appContext = context.applicationContext
    listOf(
        NavTileService::class.java,
        ScreenTimeoutTileService::class.java,
        WirelessDebugTileService::class.java,
        PerfTileService::class.java
    ).forEach { service ->
        runCatching {
            TileService.requestListeningState(
                appContext,
                ComponentName(appContext, service)
            )
        }
    }
}