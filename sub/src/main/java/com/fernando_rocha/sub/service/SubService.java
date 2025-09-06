package com.fernando_rocha.sub.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fernando_rocha.sub.model.JsonMessage;

@Service
public class SubService {

    @Autowired
    private ObjectMapper objectMapper;

    @KafkaListener(topics = "MY.TEST.TOPIC.1", groupId = "my-group-id")
    public void consume(String eventMessage) throws JsonMappingException, JsonProcessingException {

        JsonNode jsonMessage = objectMapper.readTree(eventMessage);
        JsonMessage message = objectMapper.treeToValue(jsonMessage, JsonMessage.class);

        System.out.println("Message received: " + message.toString());

    }

}
