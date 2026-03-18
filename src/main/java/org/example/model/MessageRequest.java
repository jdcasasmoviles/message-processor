package org.example.model;

import java.time.Instant;
import java.util.UUID;

public class MessageRequest {
    private String id;
    private String content;
    private String source;
    private Instant timestamp;

    public MessageRequest() {
        this.id = UUID.randomUUID().toString();
        this.timestamp = Instant.now();
    }

    public MessageRequest(String content, String source) {
        this();
        this.content = content;
        this.source = source;
    }

    // Getters y Setters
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

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return "MessageRequest{" +
                "id='" + id + '\'' +
                ", content='" + content + '\'' +
                ", source='" + source + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}
