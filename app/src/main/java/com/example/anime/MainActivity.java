package com.example.anime;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.anime.adapter.AnimeAdapter;
import com.example.anime.model.Anime;
import com.example.anime.model.AnimeResponse;
import com.example.anime.model.Episode;
import com.example.anime.network.RetrofitClient;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";
    private RecyclerView recyclerView;
    private AnimeAdapter adapter;
    private Button btnLoadAnime;
    private Button btnLoadEpisodes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Log.d(TAG, "onCreate started");

        initViews();
        setupRecyclerView();
        setupClickListeners();

        Log.d(TAG, "onCreate finished");
    }

    private void initViews() {
        recyclerView = findViewById(R.id.recyclerView);
        btnLoadAnime = findViewById(R.id.btnLoadAnime);
        btnLoadEpisodes = findViewById(R.id.btnLoadEpisodes);

        Log.d(TAG, "Views initialized - RecyclerView: " + (recyclerView != null));
    }

    private void setupRecyclerView() {
        adapter = new AnimeAdapter();
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(layoutManager);
        recyclerView.setAdapter(adapter);

        Log.d(TAG, "RecyclerView setup complete");
        Log.d(TAG, "LayoutManager: " + recyclerView.getLayoutManager());
        Log.d(TAG, "Adapter: " + recyclerView.getAdapter());

        adapter.setOnItemClickListener(anime -> {
            Toast.makeText(MainActivity.this,
                    "Clicked: " + anime.getTitle(),
                    Toast.LENGTH_SHORT).show();
            loadEpisodesForAnime();
        });
    }

    private void setupClickListeners() {
        btnLoadAnime.setOnClickListener(v -> {
            Log.d(TAG, "Load Anime button clicked");
            loadAnimeList();
        });

        btnLoadEpisodes.setOnClickListener(v -> {
            Log.d(TAG, "Load Episodes button clicked");
            loadEpisodesForAnime();
        });
    }

    private void loadAnimeList() {
        Log.d(TAG, "=== Starting to load anime list ===");

        Call<AnimeResponse> call = RetrofitClient.getInstance()
                .getApiService()
                .getAnimeList();

        Log.d(TAG, "API call created: " + call.request().url());

        call.enqueue(new Callback<AnimeResponse>() {
            @Override
            public void onResponse(Call<AnimeResponse> call, Response<AnimeResponse> response) {
                Log.d(TAG, "=== Response received ===");
                Log.d(TAG, "Response Code: " + response.code());
                Log.d(TAG, "Response Message: " + response.message());
                Log.d(TAG, "Response Success: " + response.isSuccessful());
                Log.d(TAG, "Response Body: " + response.body());

                if (response.isSuccessful() && response.body() != null) {
                    AnimeResponse animeResponse = response.body();
                    Log.d(TAG, "AnimeResponse success: " + animeResponse.isSuccess());
                    Log.d(TAG, "AnimeResponse message: " + animeResponse.getMessage());
                    Log.d(TAG, "AnimeResponse data: " + animeResponse.getData());

                    if (animeResponse.getData() != null) {
                        List<Anime> animeList = animeResponse.getData();
                        Log.d(TAG, "Anime list size: " + animeList.size());

                        // Log each anime in detail
                        for (int i = 0; i < animeList.size(); i++) {
                            Anime anime = animeList.get(i);
                            Log.d(TAG, "Anime[" + i + "]: " + anime.getTitle() +
                                    ", Rating: " + anime.getRating() +
                                    ", Episodes: " + anime.getEpisodes() +
                                    ", Image: " + anime.getImageUrl());
                        }

                        // Set data to adapter
                        adapter.setAnimeList(animeList);

                        // Verify adapter state
                        Log.d(TAG, "Adapter item count after setting: " + adapter.getItemCount());
                        Log.d(TAG, "RecyclerView child count: " + recyclerView.getChildCount());

                        // Force layout refresh
                        recyclerView.post(() -> {
                            adapter.notifyDataSetChanged();
                            Log.d(TAG, "notifyDataSetChanged called");
                            Log.d(TAG, "RecyclerView child count after notify: " + recyclerView.getChildCount());
                        });

                        Toast.makeText(MainActivity.this,
                                "Loaded " + animeList.size() + " anime",
                                Toast.LENGTH_SHORT).show();
                    } else {
                        Log.e(TAG, "Data is null in response");
                        Toast.makeText(MainActivity.this,
                                "No data received",
                                Toast.LENGTH_SHORT).show();
                    }
                } else {
                    Log.e(TAG, "Response not successful");
                    Log.e(TAG, "Error body: " + response.errorBody());
                    Toast.makeText(MainActivity.this,
                            "Failed to load anime. Code: " + response.code(),
                            Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<AnimeResponse> call, Throwable t) {
                Log.e(TAG, "=== Network failure ===");
                Log.e(TAG, "Error message: " + t.getMessage(), t);
                Log.e(TAG, "Error class: " + t.getClass().getName());
                t.printStackTrace();

                Toast.makeText(MainActivity.this,
                        "Error: " + t.getMessage(),
                        Toast.LENGTH_LONG).show();
            }
        });
    }

    private void loadEpisodesForAnime() {
        Log.d(TAG, "=== Starting to load episodes ===");

        Call<List<Episode>> call = RetrofitClient.getInstance()
                .getApiService()
                .getEpisodes();

        call.enqueue(new Callback<List<Episode>>() {
            @Override
            public void onResponse(Call<List<Episode>> call, Response<List<Episode>> response) {
                Log.d(TAG, "Episodes Response Code: " + response.code());

                if (response.isSuccessful() && response.body() != null) {
                    List<Episode> episodes = response.body();
                    Log.d(TAG, "Episodes loaded: " + episodes.size());

                    Toast.makeText(MainActivity.this,
                            "Loaded " + episodes.size() + " episodes",
                            Toast.LENGTH_SHORT).show();

                    // Display episodes in log
                    for (Episode episode : episodes) {
                        Log.d(TAG, "Episode " + episode.getEpisodeNumber() +
                                ": " + episode.getTitle());
                    }
                } else {
                    Log.e(TAG, "Episodes response not successful: " + response.code());
                    Toast.makeText(MainActivity.this,
                            "Failed to load episodes",
                            Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<List<Episode>> call, Throwable t) {
                Log.e(TAG, "Episodes network error: " + t.getMessage(), t);
                Toast.makeText(MainActivity.this,
                        "Error: " + t.getMessage(),
                        Toast.LENGTH_LONG).show();
            }
        });
    }
}