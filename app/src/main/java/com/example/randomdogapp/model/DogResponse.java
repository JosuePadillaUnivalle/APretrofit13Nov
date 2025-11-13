package com.example.randomdogapp.model;

/**
 * Represents the response returned by the random.dog API.
 */
public class DogResponse {

    private long fileSizeBytes;
    private String url;

    public long getFileSizeBytes() {
        return fileSizeBytes;
    }

    public void setFileSizeBytes(long fileSizeBytes) {
        this.fileSizeBytes = fileSizeBytes;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override
    public String toString() {
        return "DogResponse{" +
                "fileSizeBytes=" + fileSizeBytes +
                ", url='" + url + '\'' +
                '}';
    }
}

