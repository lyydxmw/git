package com.example.taskapi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI 配置（第 2 周任务 2）
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI taskApiOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("Task API")
                .description("第 2 周脚手架：统一响应、全局异常、参数校验演示项目")
                .version("1.0.0"));
    }
}
