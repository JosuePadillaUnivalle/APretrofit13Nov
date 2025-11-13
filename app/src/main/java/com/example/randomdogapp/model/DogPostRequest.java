package com.example.randomdogapp.model;

/**
 * Represents the request body used for the demonstrative POST call.
 */
public class DogPostRequest {

    private String name;
    private String description;

    public DogPostRequest(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}

