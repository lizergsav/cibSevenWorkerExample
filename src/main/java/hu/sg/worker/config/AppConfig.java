package hu.sg.worker.config;


import lombok.Getter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Configuration
@ConfigurationProperties(prefix = "camunda.external-task")
public class AppConfig {

    private String baseUrl;
    private long asyncResponseTimeout;
    private long lockDuration;

    public void setBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    public void setAsyncResponseTimeout(long asyncResponseTimeout) {
        this.asyncResponseTimeout = asyncResponseTimeout;
    }

    public void setLockDuration(long lockDuration) {
        this.lockDuration = lockDuration;
    }

}
