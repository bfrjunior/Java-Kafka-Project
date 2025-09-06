package com.fernando_rocha.pub.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.messaging.support.GenericMessage;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fernando_rocha.pub.model.JsonMessage;

@Service
public class PubService {

    @Autowired
    private KafkaTemplate<String, String> producerTemplate;

    @Autowired
    private ObjectMapper objectMapper;

    public void send(String eventMessage) {
        System.out.println("Sending: " + eventMessage);

        JsonMessage jsonMessage = (JsonMessage) jsonObject(eventMessage, JsonMessage.class);

        producerTemplate.send(new GenericMessage<>(objectToJNode(jsonMessage)));
    }

    private Object jsonObject(String jsonString, Class<?> clazz) {
        try {
            return objectMapper.readValue(jsonString, clazz);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private JsonNode objectToJNode(Object jsonObject) {
        return objectMapper.convertValue(jsonObject, JsonNode.class);
    }
}
