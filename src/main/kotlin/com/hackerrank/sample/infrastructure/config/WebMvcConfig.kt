package com.hackerrank.sample.infrastructure.config

import com.hackerrank.sample.infrastructure.adapter.http.interceptor.RateLimitingInterceptor
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.web.servlet.config.annotation.CorsRegistry
import org.springframework.web.servlet.config.annotation.InterceptorRegistry
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer

/**
 * Configuração web para CORS, interceptors e headers de segurança
 */
@Configuration
class WebMvcConfig(
    private val rateLimitingInterceptor: RateLimitingInterceptor
) {

    /**
     * Configura CORS para permitir requisições cross-origin
     */
    @Bean
    fun corsConfigurer(): WebMvcConfigurer {
        return object : WebMvcConfigurer {
            override fun addCorsMappings(registry: CorsRegistry) {
                registry.addMapping("/api/**")
                    .allowedOrigins("*")
                    .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                    .allowedHeaders("*")
                    .maxAge(3600)
            }

            /**
             * Registra interceptors para rate limiting e timeout
             */
            override fun addInterceptors(registry: InterceptorRegistry) {
                registry.addInterceptor(rateLimitingInterceptor)
                    .addPathPatterns("/api/**")
                    .order(1)
            }
        }
    }
}

