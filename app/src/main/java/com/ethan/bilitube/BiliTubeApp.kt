package com.ethan.bilitube

import android.app.Application
import android.os.Build
import androidx.annotation.OptIn
import androidx.media3.common.util.UnstableApi
import coil3.ImageLoader
import coil3.PlatformContext
import coil3.SingletonImageLoader
import coil3.disk.DiskCache
import coil3.disk.directory
import coil3.memory.MemoryCache
import coil3.network.ktor3.KtorNetworkFetcherFactory
import com.ethan.bilitube.network.HttpClientFactory
import org.conscrypt.Conscrypt
import java.security.Security

class BiliTubeApp: Application(), SingletonImageLoader.Factory {    // 为 Coil 图片加载库提供自定义配置
    companion object {
        private val TAG = BiliTubeApp::class.simpleName
    }

    override fun onCreate() {
        super.onCreate()
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.S) {
            Security.insertProviderAt(Conscrypt.newProvider(), 1)
        }
    }

    @OptIn(UnstableApi::class)
    override fun newImageLoader(context: PlatformContext): ImageLoader {
        return ImageLoader.Builder(this)
            .memoryCache {  // 内存缓存配置
                MemoryCache.Builder()
                    .maxSizePercent(this, 0.25)     // 限制图片内存缓存不超过设备总内存的 25%，防止内存溢出。
                    .build()
            }
            .diskCache {    // 磁盘缓存配置
                DiskCache.Builder()
                    .directory(this.cacheDir.resolve("image_cache"))    // 指定图片磁盘缓存位置：app_cache_dir/image_cache
                    .maxSizePercent(0.15)       // 限制磁盘缓存不超过总存储空间的 15%
                    .build()
            }
            .components {   // 网络组件配置
                add(KtorNetworkFetcherFactory(httpClient = { HttpClientFactory.coilClient }))   // 使用 Ktor 作为网络客户端来下载图片，替代默认的 HTTP 实现。
            }
            .build()
    }
}