package com.finhub.auth_service.configuration;

import com.finhub.auth_service.event.*;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.DefaultKafkaConsumerFactory;
import org.springframework.kafka.support.serializer.JsonDeserializer;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class KafkaConsumerConfig {

    /* ProfileCreatedEvent Consumer Configuration */
    @Bean
    public ConsumerFactory<String, ProfileCreatedEvent> profileCreatedEventConsumerFactory() {
        Map<String, Object> props = new HashMap<>();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        props.put(ConsumerConfig.GROUP_ID_CONFIG, "auth-group");
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, JsonDeserializer.class);
        props.put(JsonDeserializer.TRUSTED_PACKAGES, "*");

        return new DefaultKafkaConsumerFactory<>(props, new StringDeserializer(),
                new JsonDeserializer<>(ProfileCreatedEvent.class, false));

    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, ProfileCreatedEvent> profileCreatedEventListenerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, ProfileCreatedEvent> factory =
                new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(profileCreatedEventConsumerFactory());
        return factory;
    }

    /* WalletCreatedEvent Consumer Configuration */
    @Bean
    public ConsumerFactory<String, WalletCreatedEvent> walletCreatedEventConsumerFactory() {
        Map<String, Object> props = new HashMap<>();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        props.put(ConsumerConfig.GROUP_ID_CONFIG, "auth-group");
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, JsonDeserializer.class);
        props.put(JsonDeserializer.TRUSTED_PACKAGES, "*");

        return new DefaultKafkaConsumerFactory<>(props, new StringDeserializer(),
                new JsonDeserializer<>(WalletCreatedEvent.class, false));

    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, WalletCreatedEvent> walletCreatedEventListenerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, WalletCreatedEvent> factory =
                new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(walletCreatedEventConsumerFactory());
        return factory;
    }

    /* ProfileCreationFailedEvent Consumer Configuration */
    @Bean
    public ConsumerFactory<String, ProfileCreationFailedEvent> profileCreationFailedEventConsumerFactory() {
        Map<String, Object> props = new HashMap<>();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        props.put(ConsumerConfig.GROUP_ID_CONFIG, "auth-group");
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, JsonDeserializer.class);
        props.put(JsonDeserializer.TRUSTED_PACKAGES, "*");

        return new DefaultKafkaConsumerFactory<>(props, new StringDeserializer(),
                new JsonDeserializer<>(ProfileCreationFailedEvent.class, false));

    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, ProfileCreationFailedEvent> profileCreationFailedEventListenerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, ProfileCreationFailedEvent> factory =
                new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(profileCreationFailedEventConsumerFactory());
        return factory;
    }

    /* WalletCreationFailedEvent Consumer Configuration */
    @Bean
    public ConsumerFactory<String, WalletCreationFailedEvent> walletCreationFailedEventConsumerFactory() {
        Map<String, Object> props = new HashMap<>();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        props.put(ConsumerConfig.GROUP_ID_CONFIG, "auth-group");
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, JsonDeserializer.class);
        props.put(JsonDeserializer.TRUSTED_PACKAGES, "*");

        return new DefaultKafkaConsumerFactory<>(props, new StringDeserializer(),
                new JsonDeserializer<>(WalletCreationFailedEvent.class, false));

    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, WalletCreationFailedEvent> walletCreationFailedEventListenerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, WalletCreationFailedEvent> factory =
                new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(walletCreationFailedEventConsumerFactory());
        return factory;
    }


    /* ProfileDeletedEvent Consumer Configuration */
    @Bean
    public ConsumerFactory<String, ProfileDeletedEvent> profileDeletedEventConsumerFactory() {
        Map<String, Object> props = new HashMap<>();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        props.put(ConsumerConfig.GROUP_ID_CONFIG, "auth-group");
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, JsonDeserializer.class);
        props.put(JsonDeserializer.TRUSTED_PACKAGES, "*");

        return new DefaultKafkaConsumerFactory<>(props, new StringDeserializer(),
                new JsonDeserializer<>(ProfileDeletedEvent.class, false));

    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, ProfileDeletedEvent> profileDeletedEventListenerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, ProfileDeletedEvent> factory =
                new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(profileDeletedEventConsumerFactory());
        return factory;
    }


    /* ProfileDeleteFailedEvent Consumer Configuration */
    @Bean
    public ConsumerFactory<String, ProfileDeleteFailedEvent> profileDeleteFailedEventConsumerFactory() {
        Map<String, Object> props = new HashMap<>();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
        props.put(ConsumerConfig.GROUP_ID_CONFIG, "auth-group");
        props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class);
        props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, JsonDeserializer.class);
        props.put(JsonDeserializer.TRUSTED_PACKAGES, "*");

        return new DefaultKafkaConsumerFactory<>(props, new StringDeserializer(),
                new JsonDeserializer<>(ProfileDeleteFailedEvent.class, false));

    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, ProfileDeleteFailedEvent> profileDeleteFailedEventListenerFactory() {
        ConcurrentKafkaListenerContainerFactory<String, ProfileDeleteFailedEvent> factory =
                new ConcurrentKafkaListenerContainerFactory<>();
        factory.setConsumerFactory(profileDeleteFailedEventConsumerFactory());
        return factory;
    }

}

