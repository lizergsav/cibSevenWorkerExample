package hu.sg.worker.services;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.camunda.bpm.client.ExternalTaskClient;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class SendEmailWorker {

    private final ExternalTaskClient client;

    @PostConstruct
    public void subscribe() {

        client.subscribe("send-email")
                .lockDuration(10000)
                .handler((externalTask, externalTaskService) -> {

                    try {

                        String email =
                                externalTask.getVariable("email");

                        log.info("Sending email to {}", email);

                        // TODO:
                        // your business logic here

                        externalTaskService.complete(externalTask);

                        log.info("Task completed");

                    } catch (Exception e) {

                        log.error("Task failed", e);

                        externalTaskService.handleFailure(
                                externalTask,
                                "Email sending failed",
                                e.getMessage(),
                                3,
                                5000
                        );
                    }

                })
                .open();

        log.info("Subscribed to topic: send-email");
    }
}
