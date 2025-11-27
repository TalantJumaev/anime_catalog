package com.example.anime.adapter;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.anime.R;
import com.example.anime.model.Anime;
import java.util.ArrayList;
import java.util.List;

public class AnimeAdapter extends RecyclerView.Adapter<AnimeAdapter.AnimeViewHolder> {

    private static final String TAG = "AnimeAdapter";
    private List<Anime> animeList = new ArrayList<>();
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Anime anime);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public void setAnimeList(List<Anime> animeList) {
        Log.d(TAG, "=== setAnimeList called ===");
        Log.d(TAG, "Received list: " + (animeList != null ? animeList.size() : "null") + " items");

        if (animeList != null) {
            this.animeList.clear();
            this.animeList.addAll(animeList);

            Log.d(TAG, "Internal list size: " + this.animeList.size());

            notifyDataSetChanged();

            Log.d(TAG, "notifyDataSetChanged called");
        } else {
            Log.e(TAG, "Received null anime list!");
        }
    }

    @NonNull
    @Override
    public AnimeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        Log.d(TAG, "=== onCreateViewHolder called ===");
        Log.d(TAG, "Parent: " + parent);

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_anime, parent, false);

        Log.d(TAG, "View inflated: " + view);

        return new AnimeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AnimeViewHolder holder, int position) {
        Log.d(TAG, "=== onBindViewHolder called ===");
        Log.d(TAG, "Position: " + position);
        Log.d(TAG, "List size: " + animeList.size());

        if (position < animeList.size()) {
            Anime anime = animeList.get(position);
            Log.d(TAG, "Binding anime: " + anime.getTitle());
            holder.bind(anime);
        } else {
            Log.e(TAG, "Position out of bounds!");
        }
    }

    @Override
    public int getItemCount() {
        int count = animeList.size();
        Log.d(TAG, "getItemCount: " + count);
        return count;
    }

    class AnimeViewHolder extends RecyclerView.ViewHolder {

        private ImageView ivAnimeImage;
        private TextView tvTitle;
        private TextView tvDescription;
        private TextView tvRating;
        private TextView tvEpisodes;

        public AnimeViewHolder(@NonNull View itemView) {
            super(itemView);

            Log.d(TAG, "=== AnimeViewHolder constructor ===");

            ivAnimeImage = itemView.findViewById(R.id.ivAnimeImage);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvDescription = itemView.findViewById(R.id.tvDescription);
            tvRating = itemView.findViewById(R.id.tvRating);
            tvEpisodes = itemView.findViewById(R.id.tvEpisodes);

            Log.d(TAG, "ivAnimeImage: " + (ivAnimeImage != null));
            Log.d(TAG, "tvTitle: " + (tvTitle != null));
            Log.d(TAG, "tvDescription: " + (tvDescription != null));
            Log.d(TAG, "tvRating: " + (tvRating != null));
            Log.d(TAG, "tvEpisodes: " + (tvEpisodes != null));

            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onItemClick(animeList.get(position));
                }
            });
        }

        public void bind(Anime anime) {
            Log.d(TAG, "=== bind() called ===");
            Log.d(TAG, "Anime title: " + anime.getTitle());
            Log.d(TAG, "Anime description: " + anime.getDescription());
            Log.d(TAG, "Anime rating: " + anime.getRating());
            Log.d(TAG, "Anime episodes: " + anime.getEpisodes());

            try {
                tvTitle.setText(anime.getTitle());
                Log.d(TAG, "Title set successfully");

                tvDescription.setText(anime.getDescription());
                Log.d(TAG, "Description set successfully");

                tvRating.setText("⭐ " + anime.getRating());
                Log.d(TAG, "Rating set successfully");

                tvEpisodes.setText("📺 " + anime.getEpisodes() + " episodes");
                Log.d(TAG, "Episodes set successfully");

                // Set placeholder for image (we'll add actual loading later)
                if (ivAnimeImage != null) {
                    ivAnimeImage.setBackgroundColor(0xFFBDBDBD); // Gray color
                    Log.d(TAG, "Image placeholder set");
                }

                Log.d(TAG, "Bind completed successfully");

            } catch (Exception e) {
                Log.e(TAG, "Error in bind(): " + e.getMessage(), e);
            }
        }
    }
}