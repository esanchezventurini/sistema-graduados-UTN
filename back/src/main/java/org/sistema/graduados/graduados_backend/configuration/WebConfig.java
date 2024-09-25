package org.sistema.graduados.graduados_backend.configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    private final AdminInterceptor adminInterceptor;

    public WebConfig(AdminInterceptor adminInterceptor) {
        this.adminInterceptor = adminInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(adminInterceptor)
                .addPathPatterns("/api/posts/pending")
                .addPathPatterns("/api/posts/{postId}/approve")
                .addPathPatterns("/api/posts/{postId}/reject")
                .addPathPatterns("/api/jobPosts")
                .excludePathPatterns("/api/jobPosts/me")
                .addPathPatterns("/api/admin/**");
    }
}