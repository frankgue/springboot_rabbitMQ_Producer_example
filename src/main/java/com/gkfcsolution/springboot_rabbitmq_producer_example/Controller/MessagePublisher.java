package com.gkfcsolution.springboot_rabbitmq_producer_example.Controller;

import com.gkfcsolution.springboot_rabbitmq_producer_example.config.MQConfig;
import com.gkfcsolution.springboot_rabbitmq_producer_example.model.CustomMessage;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;
import java.util.UUID;

/**
 * Created on 2025 at 16:46
 * File: null.java
 * Project: springboot_rabbitMQ_Producer_example
 *
 * @author Frank GUEKENG
 * @date 06/10/2025
 * @time 16:46
 */
@RestController
@RequestMapping("/publish")
public class MessagePublisher {
    @Autowired
    private RabbitTemplate template;

    @PostMapping
    public String publishMessage(@RequestBody CustomMessage message){
        message.setMessageId(UUID.randomUUID().toString());
        message.setMessageDate(new Date());
        template.convertAndSend(MQConfig.EXCHANGE, MQConfig.ROUTING_KEY, message);

        return "Message Published Successfully";
    }
}
