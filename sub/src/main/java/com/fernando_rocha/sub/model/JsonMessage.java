package com.fernando_rocha.sub.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class JsonMessage {

    @JsonProperty("key1")
    private String key1;

    @JsonProperty
    private String key2;

}
