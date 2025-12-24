package com.personal.wd.controller;

import cn.hutool.core.text.CharSequenceUtil;
import cn.hutool.core.util.StrUtil;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author dong.wang
 * @Date 2025-12-24 14:02
 **/
@RestController
public class MsgController {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @GetMapping("/send")
    public String send(@RequestParam String msg) {
        rabbitTemplate.convertAndSend("hello_queue", msg);
        return CharSequenceUtil.format("send msg: {}", msg);
    }
}
