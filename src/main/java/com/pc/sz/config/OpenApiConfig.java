package com.pc.sz.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("毕业论文系统 API文档")
                        .version("1.0")
                        .description("购物商城系统接口文档")
                        .contact(new Contact()
                                .name("开发者")
                                .url("http://localhost:8080")
                                .email("email@example.com")));
    }
}
