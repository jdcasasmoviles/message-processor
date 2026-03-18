package org.example.dto;

public class MessageResponse {
    private boolean success;
    private String message;
    private String messageId;
    private long processingTimeMs;

    public MessageResponse() {}

    public MessageResponse(boolean success, String message, String messageId, long processingTimeMs) {
        this.success = success;
        this.message = message;
        this.messageId = messageId;
        this.processingTimeMs = processingTimeMs;
    }

    public static MessageResponse success(String messageId, long processingTimeMs) {
        return new MessageResponse(true, "Message published successfully", messageId, processingTimeMs);
    }

    public static MessageResponse error(String errorMessage) {
        return new MessageResponse(false, errorMessage, null, 0);
    }

    // Getters y Setters
    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getMessageId() {
        return messageId;
    }

    public void setMessageId(String messageId) {
        this.messageId = messageId;
    }

    public long getProcessingTimeMs() {
        return processingTimeMs;
    }

    public void setProcessingTimeMs(long processingTimeMs) {
        this.processingTimeMs = processingTimeMs;
    }
}