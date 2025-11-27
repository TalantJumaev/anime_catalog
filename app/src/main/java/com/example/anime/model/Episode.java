package com.example.anime.model;

import com.google.gson.annotations.SerializedName;

public class Episode {

    @SerializedName("id")
    private int id;

    @SerializedName("animeId")
    private int animeId;

    @SerializedName("episodeNumber")
    private int episodeNumber;

    @SerializedName("title")
    private String title;

    @SerializedName("duration")
    private String duration;

    @SerializedName("releaseDate")
    private String releaseDate;

    // Constructor
    public Episode(int id, int animeId, int episodeNumber, String title, String duration, String releaseDate) {
        this.id = id;
        this.animeId = animeId;
        this.episodeNumber = episodeNumber;
        this.title = title;
        this.duration = duration;
        this.releaseDate = releaseDate;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAnimeId() {
        return animeId;
    }

    public void setAnimeId(int animeId) {
        this.animeId = animeId;
    }

    public int getEpisodeNumber() {
        return episodeNumber;
    }

    public void setEpisodeNumber(int episodeNumber) {
        this.episodeNumber = episodeNumber;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDuration() {
        return duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }
}