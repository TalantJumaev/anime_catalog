package com.example.anime.network;

import com.example.anime.model.Anime;
import com.example.anime.model.AnimeResponse;
import com.example.anime.model.Episode;
import java.util.List;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface ApiService {

    // Get anime list - expecting wrapped response
    @GET("anime")
    Call<AnimeResponse> getAnimeList();

    // Get episodes for specific anime - using query parameter
    @GET("episodes")
    Call<List<Episode>> getEpisodes() ;
}