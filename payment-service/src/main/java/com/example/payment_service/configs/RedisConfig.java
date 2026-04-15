package com.example.payment_service.configs;

import com.example.payment_service.DTO.PaymentDTO;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class RedisConfig {

    @Bean
    public RedisTemplate<String, PaymentDTO> cacheManager(RedisConnectionFactory redisConnectionFactory) {
        RedisTemplate<String, PaymentDTO> tpl = new RedisTemplate<>();
        tpl.setConnectionFactory(redisConnectionFactory);
        tpl.setKeySerializer(new StringRedisSerializer());


        RedisSerializer<Object> serializer = RedisSerializer.json();
        tpl.setValueSerializer(serializer);
        tpl.afterPropertiesSet();
        return tpl;
    }
}
