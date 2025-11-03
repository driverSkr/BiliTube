package com.ethan.bilitube.network

import android.content.Context
import androidx.annotation.OptIn
import androidx.media3.common.util.UnstableApi
import androidx.media3.database.StandaloneDatabaseProvider
import androidx.media3.datasource.cache.LeastRecentlyUsedCacheEvictor
import androidx.media3.datasource.cache.SimpleCache
import java.io.File

@UnstableApi
object CacheManager {

    @Volatile   // 确保多线程环境下的可见性，一个线程修改后其他线程立即可见
    private var mSimpleCacheInstance: SimpleCache? = null

    // 双重检查锁定模式
    @OptIn(UnstableApi::class)
    fun getSimpleCache(context: Context): SimpleCache {
        return mSimpleCacheInstance ?: synchronized(this) {
            mSimpleCacheInstance ?: buildSimpleCache(context).also { mSimpleCacheInstance = it }
        }
    }

    @OptIn(UnstableApi::class)
    private fun buildSimpleCache(context: Context): SimpleCache {
        return SimpleCache(
            File(context.cacheDir, "media_cache"),      // 缓存目录：context.cacheDir + "/media_cache"
            LeastRecentlyUsedCacheEvictor(100 * 1024 * 1024),           // 缓存清理策略：LRU（最近最少使用）算法，最大缓存 100MB
            StandaloneDatabaseProvider(context)                 // 数据库提供者：用于存储缓存元数据
        )
    }

    fun release() {
        synchronized(this) {
            mSimpleCacheInstance?.release()
            mSimpleCacheInstance = null
        }
    }
}