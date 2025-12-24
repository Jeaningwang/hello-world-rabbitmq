package com.personal.wd.config;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author dong.wang
 * @Date 2025-12-24 13:58
 **/
@Configuration
public class RabbitConfig {

    @Bean
    public Queue myQueue() {
        return new Queue("hello_queue", true);
    }

    @Bean
    public MessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
