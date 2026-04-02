package com.codewiki.agent.config;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

@Configuration
@EnableConfigurationProperties({AgentProperties.class, LlmProperties.class})
public class AgentRuntimeConfiguration {

    @Bean
    public RestTemplate restTemplate(LlmProperties llmProperties) {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(llmProperties.getConnectTimeoutMillis());
        factory.setReadTimeout(llmProperties.getReadTimeoutMillis());
        return new RestTemplate(factory);
    }
}
