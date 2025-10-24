package com.example.model;

public class Document {
    private String id;
    private String content;

    public Document(String id, String content) {
        this.id = id;
        this.content = content;
    }

    // Getters and Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}
