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
                        .title("毕业论文 Docker分布式容器电商购物系统 API文档")
                        .version("1.0.0")
                        .description("电商购物系统接口文档")
                        .contact(new Contact()
                                .name("任鹏程")
                                .url("http://localhost:8080")
                                .email("yanxuan4612@outlook.com")));
    }
}
