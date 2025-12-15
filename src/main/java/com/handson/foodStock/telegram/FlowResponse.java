package com.handson.foodStock.telegram;

public class FlowResponse {

    private final String messageToUser; // ההודעה שהמשתמש יקבל
    private final boolean completed;    // האם התהליך הושלם

    public FlowResponse(String messageToUser, boolean completed) {
        this.messageToUser = messageToUser;
        this.completed = completed;
    }

    public String getMessageToUser() {
        return messageToUser;
    }

    public boolean isCompleted() {
        return completed;
    }
}
