package com.example.anime.adapter;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.anime.R;
import com.example.anime.model.Episode;
import java.util.ArrayList;
import java.util.List;

public class EpisodeAdapter extends RecyclerView.Adapter<EpisodeAdapter.EpisodeViewHolder> {

    private static final String TAG = "EpisodeAdapter";
    private List<Episode> episodeList = new ArrayList<>();
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Episode episode);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public void setEpisodeList(List<Episode> episodeList) {
        Log.d(TAG, "setEpisodeList called with: " + (episodeList != null ? episodeList.size() : "null") + " items");

        if (episodeList != null) {
            this.episodeList.clear();
            this.episodeList.addAll(episodeList);
            notifyDataSetChanged();

            Log.d(TAG, "Adapter now has: " + this.episodeList.size() + " items");
        }
    }

    @NonNull
    @Override
    public EpisodeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        Log.d(TAG, "onCreateViewHolder called");
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_episode, parent, false);
        return new EpisodeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull EpisodeViewHolder holder, int position) {
        Log.d(TAG, "onBindViewHolder called for position: " + position);
        Episode episode = episodeList.get(position);
        holder.bind(episode);
    }

    @Override
    public int getItemCount() {
        int count = episodeList.size();
        Log.d(TAG, "getItemCount: " + count);
        return count;
    }

    class EpisodeViewHolder extends RecyclerView.ViewHolder {

        private TextView tvEpisodeNumber;
        private TextView tvEpisodeTitle;
        private TextView tvDuration;
        private TextView tvReleaseDate;

        public EpisodeViewHolder(@NonNull View itemView) {
            super(itemView);
            tvEpisodeNumber = itemView.findViewById(R.id.tvEpisodeNumber);
            tvEpisodeTitle = itemView.findViewById(R.id.tvEpisodeTitle);
            tvDuration = itemView.findViewById(R.id.tvDuration);
            tvReleaseDate = itemView.findViewById(R.id.tvReleaseDate);

            itemView.setOnClickListener(v -> {
                int position = getAdapterPosition();
                if (position != RecyclerView.NO_POSITION && listener != null) {
                    listener.onItemClick(episodeList.get(position));
                }
            });
        }

        public void bind(Episode episode) {
            Log.d(TAG, "Binding episode: " + episode.getTitle());
            tvEpisodeNumber.setText("EP " + episode.getEpisodeNumber());
            tvEpisodeTitle.setText(episode.getTitle());
            tvDuration.setText("⏱ " + episode.getDuration());
            tvReleaseDate.setText("📅 " + episode.getReleaseDate());
        }
    }
}