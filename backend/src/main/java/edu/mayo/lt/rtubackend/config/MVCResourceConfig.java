package edu.mayo.lt.rtubackend.config;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.http.CacheControl;
import org.springframework.http.MediaType;
import org.springframework.http.converter.ByteArrayHttpMessageConverter;
import org.springframework.http.converter.FormHttpMessageConverter;
import org.springframework.http.converter.HttpMessageConverters;
import org.springframework.http.converter.StringHttpMessageConverter;
import org.springframework.http.converter.xml.Jaxb2RootElementHttpMessageConverter;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.servlet.config.annotation.ContentNegotiationConfigurer;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.resource.PathResourceResolver;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;


@Slf4j
@Configuration
@RequiredArgsConstructor
public class MVCResourceConfig implements WebMvcConfigurer {

    private final UserArgumentResolver userArgumentResolver;


    @Override
    public void addArgumentResolvers(List<HandlerMethodArgumentResolver> resolvers) {
        resolvers.add(userArgumentResolver);
    }

    /**
     *
     * http://localhost:8080/api/data.json will not automatically return a JSON response.
     * Instead, Spring Boot will ignore the .json extension and use the default content negotiation (usually based on the Accept header).
     * As a result, the client may receive a response in an unexpected format, such as HTML or XML, rather than JSON.
     *
     * */
    @Override
    public void configureContentNegotiation(ContentNegotiationConfigurer configurer) {
        configurer.mediaType("html", MediaType.TEXT_HTML);
        configurer.mediaType("json", MediaType.APPLICATION_JSON);
        configurer.mediaType("xml", MediaType.APPLICATION_XML);
    }



    @Override
    public void configureMessageConverters(HttpMessageConverters.ServerBuilder builder) {

        // Keep Spring’s default converters (recommended unless you truly want to replace everything)
        builder.registerDefaults(); // :contentReference[oaicite:1]{index=1}

        // Override / specify the main ones you care about
        builder.withStringConverter(new StringHttpMessageConverter());
        builder.withXmlConverter(new Jaxb2RootElementHttpMessageConverter());

        // Add extra converters (binary, form, etc.)
        builder.addCustomConverter(new ByteArrayHttpMessageConverter());
        builder.addCustomConverter(new FormHttpMessageConverter());

        // ✅ Don’t manually set a JSON converter unless you have a strong reason
        // Boot 4 will configure JSON automatically and apply your JsonMapperBuilderCustomizer
    }


    @Override
    public void addViewControllers(ViewControllerRegistry registry) {
        // forward root to Angular index.html directly
        registry.addViewController("/").setViewName("forward:/index.html");
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/**")
                .addResourceLocations("classpath:/static/")
                .setCacheControl(CacheControl.maxAge(0, TimeUnit.SECONDS).mustRevalidate())
                .setCacheControl(CacheControl.noCache())
                .setCacheControl(CacheControl.noStore())
                .setCachePeriod(0)
                .resourceChain(true)
                .addResolver(new PathResourceResolver() {

                    @Override
                    protected Resource getResource(String resourcePath, Resource location) throws IOException {
                        Resource requested = location.createRelative(resourcePath);

                        // 1️⃣ If this is index.html → do NOT cache
                        if ("index.html".equals(resourcePath)) {
                            return new ClassPathResource("/static/index.html");
                        }

                        // 2️⃣ If the requested asset exists → return it (hashed JS/CSS can be cached long-term)
                        if (requested.exists() && requested.isReadable()) {
                            return requested;
                        }

                        // 3️⃣ Fallback to index.html for Angular deep routes
                        return new ClassPathResource("/static/index.html");
                    }
                });
    }






    /**
     * this is not needed if we use a proxy in angular.json, but if we access the backend directly from another origin, we need CORS
     * */

//    @Override
//    public void addCorsMappings(CorsRegistry registry) {
//        registry.addMapping("/**")
//                .allowCredentials(true)
//                .allowedOrigins("http://localhost:4200")
//                .allowedMethods("*")
//                .allowedHeaders("*")
//                .exposedHeaders("message");
//    }

}
