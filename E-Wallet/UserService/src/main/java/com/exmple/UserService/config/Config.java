package com.exmple.UserService.config;

import com.exmple.UserService.model.User;
import io.lettuce.core.resource.DefaultClientResources;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.GenericJackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;
import org.springframework.kafka.core.DefaultKafkaProducerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.core.ProducerFactory;

import java.util.HashMap;
import java.util.Map;

@Configuration
public class Config {


    @Bean
    public RedisTemplate<String, User> redisTemplate(RedisConnectionFactory connectionFactory){

        RedisTemplate<String, User> redisTemplate = new RedisTemplate<>();
        redisTemplate.setConnectionFactory(connectionFactory);
        redisTemplate.setKeySerializer(new StringRedisSerializer());
        redisTemplate.setValueSerializer(new GenericJackson2JsonRedisSerializer());
        return redisTemplate;
    }

    @Bean(name = "otpRedis")
    public RedisTemplate<String,String> otpRedisTemplate(RedisConnectionFactory connectionFactory){
        RedisTemplate<String,String> redisTemplate = new RedisTemplate<>();
        redisTemplate.setConnectionFactory(connectionFactory);
        redisTemplate.setKeySerializer(new StringRedisSerializer());
        redisTemplate.setValueSerializer(new GenericJackson2JsonRedisSerializer());
        return redisTemplate;
    }

    // if you using local host you dont need this method local - means without cloud redis

    @Bean
    public RedisConnectionFactory redisConnectionFactory(){
        //set up the RedisConnectionFacto ry Programmatically
        String redisHost = "redis-19482.crce179.ap-south-1-1.ec2.redns.redis-cloud.com";
        int redisPort = 19482; // Default port change it necessary
        String redisPassword = "resdis paasword";

        LettuceConnectionFactory factory = new LettuceConnectionFactory(redisHost,redisPort);
        factory.setPassword(redisPassword); // Optional if redis require a password
        factory.setClientResources(DefaultClientResources.create()); //optional for a custom resources
        return factory;
    }


    @Bean
    public KafkaTemplate<String, String> kafkaTemplate(){
        KafkaTemplate<String,String> kafkaTemplate = new KafkaTemplate<>(producerFactory());
        return kafkaTemplate;
    }

    @Bean
    public ProducerFactory<String,String>producerFactory(){
        Map<String, Object> props = new HashMap<>();
        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG,"localhost:9092");
        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG,StringSerializer.class);
        return new DefaultKafkaProducerFactory<>(props);
    }
}
