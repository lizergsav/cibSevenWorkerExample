package hu.sg.worker.config;

import org.camunda.bpm.client.ExternalTaskClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ExternalTaskClientConfig {

    @Bean
    public ExternalTaskClient externalTaskClient(
            AppConfig properties) {

        return ExternalTaskClient.create()
                .baseUrl(properties.getBaseUrl())
                .asyncResponseTimeout(
                        properties.getAsyncResponseTimeout())
                .build();
    }
}
