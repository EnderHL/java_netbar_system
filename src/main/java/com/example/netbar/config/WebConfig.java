package com.example.netbar.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.resource.PathResourceResolver;

import java.io.IOException;

/**
 * Web配置类，用于配置静态资源访问路径等
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    /**
     * 配置静态资源访问路径
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 配置静态资源处理，支持SPA应用的history模式
        registry.addResourceHandler("/**")
                .addResourceLocations("classpath:/static/dist/")
                .resourceChain(true)
                .addResolver(new PathResourceResolver() {
                    @Override
                    protected org.springframework.core.io.Resource getResource(String resourcePath, org.springframework.core.io.Resource location) throws IOException {
                        org.springframework.core.io.Resource requestedResource = location.createRelative(resourcePath);
                        // 如果请求的资源存在，返回它
                        if (requestedResource.exists() && requestedResource.isReadable()) {
                            return requestedResource;
                        }
                        // 否则返回index.html，支持SPA的history模式
                        return new ClassPathResource("/static/dist/index.html");
                    }
                });
    }
    
    /**
     * 配置视图控制器，用于直接映射URL到视图
     */
    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        // 将根路径映射到index.html
        registry.addViewController("/")
                .setViewName("forward:/index.html");
        
        // 为常用路由添加视图控制器
        registry.addViewController("/login")
                .setViewName("forward:/index.html");
        
        registry.addViewController("/register")
                .setViewName("forward:/index.html");
        
        registry.addViewController("/admin/**")
                .setViewName("forward:/index.html");
    }
}