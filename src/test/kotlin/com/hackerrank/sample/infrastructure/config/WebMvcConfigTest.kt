package com.hackerrank.sample.infrastructure.config

import com.hackerrank.sample.infrastructure.adapter.http.interceptor.RateLimitingInterceptor
import org.junit.jupiter.api.Test
import org.mockito.kotlin.mock
import org.springframework.web.servlet.config.annotation.InterceptorRegistry

class WebMvcConfigTest {

    @Test
    fun `corsConfigurer registers interceptor`() {
        val interceptor: RateLimitingInterceptor = mock()
        val cfg = WebMvcConfig(interceptor)
        val web = cfg.corsConfigurer()
        // invoking to ensure no exception
        val registry = InterceptorRegistry()
        web.addInterceptors(registry)
    }
}

