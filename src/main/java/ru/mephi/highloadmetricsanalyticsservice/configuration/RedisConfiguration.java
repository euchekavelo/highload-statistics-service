package ru.mephi.highloadmetricsanalyticsservice.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.Jackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;
import ru.mephi.highloadmetricsanalyticsservice.model.Metric;

@Configuration
public class RedisConfiguration {

    @Bean
    public RedisTemplate<String, Metric> redisTemplate(RedisConnectionFactory connectionFactory) {
        RedisTemplate<String, Metric> template = new RedisTemplate<>();
        template.setConnectionFactory(connectionFactory);
        template.setKeySerializer(new StringRedisSerializer());
        template.setValueSerializer(new Jackson2JsonRedisSerializer<>(Metric.class));
        return template;
    }
}
