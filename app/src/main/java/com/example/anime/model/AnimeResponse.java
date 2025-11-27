package com.example.anime.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class AnimeResponse {

    @SerializedName("success")
    private boolean success;

    @SerializedName("data")
    private List<Anime> data;

    @SerializedName("message")
    private String message;

    // Constructor
    public AnimeResponse(boolean success, List<Anime> data, String message) {
        this.success = success;
        this.data = data;
        this.message = message;
    }

    // Getters and Setters
    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public List<Anime> getData() {
        return data;
    }

    public void setData(List<Anime> data) {
        this.data = data;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}