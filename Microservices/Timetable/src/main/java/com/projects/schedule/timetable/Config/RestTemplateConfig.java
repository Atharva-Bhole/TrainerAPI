package com.projects.schedule.timetable.Config;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.ArrayList;
import java.util.List;

@Configuration
public class RestTemplateConfig {
    @Bean
    public RestTemplate restTemplate() {
        RestTemplate rt = new RestTemplate();
        List<ClientHttpRequestInterceptor> interceptors = new ArrayList<>();
        interceptors.add((request, body, execution) -> {
            // forward Authorization header from incoming request, if present
            ServletRequestAttributes attrs = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            if (attrs != null) {
                HttpServletRequest servletRequest = attrs.getRequest();
                String auth = servletRequest.getHeader("Authorization");
                if (auth != null && !auth.isEmpty()) {
                    request.getHeaders().add("Authorization", auth);
                }
            }
            return execution.execute(request, body);
        });
        rt.setInterceptors(interceptors);
        return rt;
    }
}
