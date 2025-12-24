package com.personal.wd.receiver;

import org.springframework.amqp.rabbit.annotation.RabbitHandler;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

/**
 * @author dong.wang
 * @Date 2025-12-24 14:08
 **/
@Component
@RabbitListener(queues = "hello_queue")
public class MsgReceiver {

    @RabbitHandler
    public void process(String msg) {
        System.out.println("MsgReceiver.process: " + msg);
    }
}
