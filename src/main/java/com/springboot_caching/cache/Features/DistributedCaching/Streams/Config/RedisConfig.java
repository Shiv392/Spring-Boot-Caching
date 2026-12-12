package com.springboot_caching.cache.Features.DistributedCaching.Streams.Config;

import java.time.Duration;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.stream.Consumer;
import org.springframework.data.redis.connection.stream.MapRecord;
import org.springframework.data.redis.connection.stream.ReadOffset;
import org.springframework.data.redis.connection.stream.StreamOffset;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.stream.StreamMessageListenerContainer;

import com.springboot_caching.cache.Features.DistributedCaching.Streams.Consumers.EmailNotificationConsumer;
import com.springboot_caching.cache.Features.DistributedCaching.Streams.Consumers.SlackNotificationConsumer;

import io.lettuce.core.RedisBusyException;

@Configuration
public class RedisConfig {

    @Bean
    public StreamMessageListenerContainer<String, MapRecord<String, String, String>> streamMessageListener(
            RedisConnectionFactory connectionFactory,
            EmailNotificationConsumer emailConsumer,
            SlackNotificationConsumer slackConsumer,
            StringRedisTemplate redisTemplate,
            @Value("${app.redis-stream-name.email}") String _emailStreamName,
            @Value("${app.redis-stream-name.slack}") String _slackStreamName,
            @Value("${app.consumer-group.email}") String emailConsumerGroup,
            @Value("${app.consumer-group.slack}") String slackConsumerGroup
    ) {
        String emailStream = _emailStreamName;
        String slackStream = _slackStreamName;

        String emailGroup = emailConsumerGroup;
        String slackGroup = slackConsumerGroup;

        // Unique consumer names for each application instance
        String instanceId = UUID.randomUUID().toString();

        // Create groups (streams must already exist)
        createGroup(redisTemplate, emailStream, emailGroup);
        createGroup(redisTemplate, slackStream, slackGroup);

        var options = StreamMessageListenerContainer.StreamMessageListenerContainerOptions
                .builder()
                .pollTimeout(Duration.ofSeconds(1))
                .build();

        var container = StreamMessageListenerContainer
                .create(connectionFactory, options);

        // Email Consumer
        container.receive(
                Consumer.from(emailGroup, "email-" + instanceId),
                StreamOffset.create(emailStream, ReadOffset.lastConsumed()),
                emailConsumer::consume
        );

        // Slack Consumer
        container.receive(
                Consumer.from(slackGroup, "slack-" + instanceId),
                StreamOffset.create(slackStream, ReadOffset.lastConsumed()),
                slackConsumer::consume
        );

        container.start();

        return container;
    }

    private void createGroup(
            StringRedisTemplate redisTemplate,
            String stream,
            String group
    ) {
        try {
            redisTemplate.opsForStream()
                    .createGroup(stream, ReadOffset.from("0-0"), group);

        } catch (Exception ex) {

            Throwable cause = ex;

            while (cause != null) {
                if (cause instanceof RedisBusyException) {
                    // Group already exists, no issue
                    return;
                }

                cause = cause.getCause();
            }

            throw new RuntimeException(
                    "Failed to create Redis Consumer Group: " + group, ex
            );
        }
    }
}
