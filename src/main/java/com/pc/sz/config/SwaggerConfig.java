package com.pc.sz.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import springfox.documentation.builders.ApiInfoBuilder;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.ApiInfo;
import springfox.documentation.service.Contact;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

@Configuration // 标识为配置类
@EnableSwagger2 // 启用 Swagger2
public class SwaggerConfig implements WebMvcConfigurer {

    /**
     * 配置 Swagger 核心对象 Docket
     */
    @Bean
    public Docket createRestApi() {
        return new Docket(DocumentationType.SWAGGER_2) // 指定 Swagger 版本为 2.x
                .apiInfo(apiInfo()) // 配置 API 文档基本信息
                .select()
                // 配置接口扫描规则：只扫描带有 @ApiOperation 注解的方法
                .apis(RequestHandlerSelectors.basePackage("com.pc.sz.controller"))
                .paths(PathSelectors.any()) // 匹配所有路径
                .build()
                .enable(true); // 是否启用 Swagger（生产环境可设为 false 关闭）
    }

    /**
     * 配置 API 文档页面信息（标题、描述、版本等）
     */
    private ApiInfo apiInfo() {
        return new ApiInfoBuilder()
                .title("Spring Boot API 文档") // 文档标题
                .description("接口文档详情：包含用户管理、数据查询等接口") // 文档描述
                .version("1.0.0") // 接口版本
                .contact(new Contact("开发者", "https://xxx.com", "xxx@example.com")) // 联系人信息
                .license("Apache 2.0") // 许可协议
                .licenseUrl("https://www.apache.org/licenses/LICENSE-2.0") // 许可协议链接
                .build();
    }
}
