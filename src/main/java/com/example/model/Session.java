package com.example.model;

import java.util.List;

public class Session {
    private String sessionId;
    private List<String> participants;

    public Session(String sessionId, List<String> participants) {
        this.sessionId = sessionId;
        this.participants = participants;
    }

    // Getters and Setters
    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public List<String> getParticipants() {
        return participants;
    }

    public void setParticipants(List<String> participants) {
        this.participants = participants;
    }
}
