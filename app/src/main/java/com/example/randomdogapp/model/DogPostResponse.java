package com.example.randomdogapp.model;

/**
 * Represents the response body for the demonstrative POST call.
 */
public class DogPostResponse {

    private boolean success;
    private String message;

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

    @Override
    public String toString() {
        return "DogPostResponse{" +
                "success=" + success +
                ", message='" + message + '\'' +
                '}';
    }
}

