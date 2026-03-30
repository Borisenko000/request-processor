package edu.polina.requestprocessor.core.kafka;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class Topics {

    @Bean
    public NewTopic smsTopic() {
        return TopicBuilder.name("sms-events")
                .partitions(1)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic telegramTopic() {
        return TopicBuilder.name("telegram-events")
                .partitions(1)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic emailTopic() {
        return TopicBuilder.name("email-events")
                .partitions(1)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic pushTopic() {
        return TopicBuilder.name("push-events")
                .partitions(1)
                .replicas(1)
                .build();
    }


}
