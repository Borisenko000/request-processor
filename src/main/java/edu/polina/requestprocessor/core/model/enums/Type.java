package edu.polina.requestprocessor.core.model.enums;

import lombok.Getter;

@Getter
public enum Type {
    SMS("sms-events"),
    EMAIL("email-events"),
    PUSH("push-events"),
    TG_MESSAGE("telegram-events");

    private final String topic;

    Type(String topic) {
        this.topic = topic;
    }
}
