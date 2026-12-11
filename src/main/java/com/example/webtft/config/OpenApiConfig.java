package com.example.webtft.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Cấu hình SpringDoc OpenAPI 3 / Swagger UI cho toàn bộ hệ thống WebTFT.
 * Cung cấp tài liệu API trực quan tại: /swagger-ui/index.html
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI webTftOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("WebTFT - Hệ Thống Xây Dựng & Quản Lý Đội Hình ĐTCL REST API")
                        .description("Tài liệu đặc tả toàn bộ REST API của WebTFT:\n" +
                                "- Dữ liệu Game (Tướng, Trang bị, Tộc/Hệ)\n" +
                                "- Quản lý Đội hình (Team Comps CRUD & Tìm kiếm)")
                        .version("v1.0.0")
                        .contact(new Contact()
                                .name("WebTFT Development Team")
                                .email("contact@webtft.local"))
                        .license(new License().name("Apache 2.0").url("https://springdoc.org")));
    }
}
