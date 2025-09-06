package com.fernando_rocha.pub.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.fernando_rocha.pub.service.PubService;

@RestController
public class PubController {

    @Autowired
    private PubService pubService;

    @PostMapping("/publish/text")
    public void publishText(@RequestBody String text) {

        System.out.println("Resquest received: " + text);
        pubService.send(text);

    }

}
