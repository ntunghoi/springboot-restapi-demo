package com.ntunghoi.demo.configuration;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;
import io.swagger.v3.oas.models.tags.Tag;

@Configuration
public class OpenApiConfig {
  public static final String TAG_NAME_LUCKY_NUMBER = "Lucky number";
  public static final String TAG_DESCRIPTION_LUCKY_MUMBER = "Lucky number";

  @Value("${app.openapi.version:1.0}")
  private String version;

  @Value("${app.openapi.dev-url:http://localhost:8080}")
  private String devUrl;

  @Value("${app.openapi.prd-url:http://com.ntunghoi/api}")
  private String prdUrl;

  @Bean
  public OpenAPI customOpenAPI() {
    Server devServer = new Server()
        .url(devUrl)
        .description(("Development environmewnt"));

    Server prdServer = new Server()
        .url(prdUrl)
        .description("Production environment");

    return new OpenAPI()
        .info(new Info().title("Demo RESTful API").version(version))
        .tags(List.of(new Tag().name(TAG_NAME_LUCKY_NUMBER).description(TAG_DESCRIPTION_LUCKY_MUMBER)))
        .servers(List.of(devServer, prdServer));
  }
}
