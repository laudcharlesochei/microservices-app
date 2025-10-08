///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
// */
//package com.apigateway;
//
///**
// *
// * @author User
// */
//
//
//
///*
//import org.springframework.cloud.gateway.route.RouteLocator;
//import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.web.cors.CorsConfiguration;
//import org.springframework.web.cors.reactive.CorsConfigurationSource;
//import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;
//import org.springframework.web.filter.reactive.CorsWebFilter;
//
//import org.springframework.web.cors.reactive.CorsWebFilter;
//*/
//
//
//import org.springframework.cloud.gateway.route.RouteLocator;
//import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.web.cors.CorsConfiguration;
//import org.springframework.web.cors.reactive.CorsWebFilter;
//import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;
////import org.springframework.web.cors.reactive.CorsWebFilter;
//
//
//
//import org.springframework.web.filter.reactive.CorsWebFilter;
//
//
//
//@Configuration
//public class ApiGatewayConfiguration {
//
//    @Bean
//    public RouteLocator gatewayRoutes(RouteLocatorBuilder builder) {
//        return builder.routes()
//                .route("product_service", r -> r.path("/products/**")
//                        .uri("lb://product-service"))
//                .route("order_service", r -> r.path("/orders/**")
//                        .uri("lb://order-service"))
//                .build();
//    }
//
//    @Bean
//    public CorsWebFilter corsWebFilter() {
//        CorsConfiguration corsConfiguration = new CorsConfiguration();
//        corsConfiguration.addAllowedOrigin("*"); // You can specify the allowed origins here
//        corsConfiguration.addAllowedMethod("*");
//        corsConfiguration.addAllowedHeader("*");
//
//        UrlBasedCorsConfigurationSource corsConfigurationSource = new UrlBasedCorsConfigurationSource();
//        corsConfigurationSource.registerCorsConfiguration("/**", corsConfiguration);
//
//        return new CorsWebFilter(corsConfigurationSource);
//    }
//}
//


package com.apigateway;






import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Reactive CORS imports (Gateway is reactive)
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.reactive.UrlBasedCorsConfigurationSource;
import org.springframework.web.cors.reactive.CorsWebFilter;

@Configuration
public class ApiGatewayConfiguration {

    @Bean
    public RouteLocator gatewayRoutes(RouteLocatorBuilder builder) {
        return builder.routes()
            .route("product_service", r -> r
                .path("/products/**")
                // .filters(f -> f.stripPrefix(1)) // uncomment if you want to remove "/products"
                .uri("lb://product-service"))
            .route("order_service", r -> r
                .path("/orders/**")
                // .filters(f -> f.stripPrefix(1)) // uncomment if you want to remove "/orders"
                .uri("lb://order-service"))
            .build();
    }

    /**
     * Global CORS for the reactive Gateway.
     * If you need credentials (cookies/Authorization), set allowCredentials(true)
     * and replace addAllowedOrigin("*") with addAllowedOriginPattern("*").
     */
    @Bean
    public CorsWebFilter corsWebFilter() {
        CorsConfiguration cors = new CorsConfiguration();

        // For simple permissive setup:
        cors.addAllowedOrigin("*");       // or use addAllowedOriginPattern("*") if you later set allowCredentials(true)
        cors.addAllowedHeader("*");
        cors.addAllowedMethod("*");
        cors.setAllowCredentials(false);  // must be false when using "*" origins

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", cors);

        return new CorsWebFilter(source);
    }
}














