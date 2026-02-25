package com.fitness.activityservice.config;

import org.springframework.amqp.core.Queue;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqConfig {
    @Bean
    private Queue activityQueue()
    {
        return new Queue("activity.queue",true); //true means if rabbitMq restarts queue will be not get deleted it will be still present
    }
    public MessageConverter jsonMessageConverter()
    {
        return new Jackson2JsonMessageConverter(); //converts java obj to json before sending them to rabbitMq
    }
}
