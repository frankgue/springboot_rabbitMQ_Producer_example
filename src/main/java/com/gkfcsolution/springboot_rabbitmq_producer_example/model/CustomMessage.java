package com.gkfcsolution.springboot_rabbitmq_producer_example.model;

import lombok.*;

import java.util.Date;

/**
 * Created on 2025 at 16:32
 * File: null.java
 * Project: springboot_rabbitMQ_Producer_example
 *
 * @author Frank GUEKENG
 * @date 06/10/2025
 * @time 16:32
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class CustomMessage {
    private String messageId;
    private String message;
    private Date messageDate;
}
