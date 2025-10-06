package com.gkfcsolution.springboot_rabbitmq_consumer.listener;

import com.gkfcsolution.springboot_rabbitmq_consumer.config.MQConfig;
import com.gkfcsolution.springboot_rabbitmq_consumer.model.CustomMessage;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

/**
 * Created on 2025 at 17:08
 * File: null.java
 * Project: springboot_RabbitMQ_Consumer
 *
 * @author Frank GUEKENG
 * @date 06/10/2025
 * @time 17:08
 */
@Component
public class MessageListener {
    @RabbitListener(queues = MQConfig.QUEUE)
    public void listener(CustomMessage message){
        System.out.println("message = " + message);
    }
}
