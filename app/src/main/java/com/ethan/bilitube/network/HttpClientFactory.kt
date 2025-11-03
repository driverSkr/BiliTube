package com.ethan.bilitube.network

import androidx.media3.common.util.UnstableApi
import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.request.header
import io.ktor.http.HttpHeaders
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

/**
 * Ktor 是由 JetBrains 公司开发和维护的网络库
 * Ktor 与 Kotlin 语言深度集成
 * 选择建议：
 * * 传统 Android 开发：OkHttp + Retrofit（谷歌生态）
 * * Kotlin 多平台/KMM：Ktor（JetBrains生态）
 * * Compose 新项目：两者都可以，根据团队偏好选择（注：二者可以结合使用）
 */
@UnstableApi    // 标记使用了不稳定API，需要显式同意
object HttpClientFactory {

    //模拟 Chrome 浏览器，避免被网站识别为爬虫
    const val USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/138.0.0.0 Safari/537.36"
    // B站域名，某些API可能需要来源验证
    const val REFERER = "https://www.bilibili.com"

    /**
     * 主HTTP客户端
     */
    val client: HttpClient by lazy {    // 懒加载，首次使用时初始化
        HttpClient(OkHttp) {    // 使用OkHttp引擎
            install(ContentNegotiation) {   // 安装内容协商插件, ContentNegotiation：自动处理JSON序列化/反序列化
                json(Json { ignoreUnknownKeys = true }) // 配置JSON序列化, ignoreUnknownKeys = true：忽略JSON中未知字段，提高兼容性
            }
            defaultRequest {    // 默认请求配置（对所有请求生效）
                header(HttpHeaders.UserAgent, USER_AGENT)   // 设置User-Agent头
            }
        }
    }

    /**
     * Coil专用客户端。 为图片加载库Coil提供专用的HTTP客户端，使用默认配置。
     */
    val coilClient by lazy { HttpClient(OkHttp) }
}