package com.example.androidversions;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AndroidVersionAdapter extends RecyclerView.Adapter<AndroidVersionAdapter.ViewHolder> {

    private final List<AndroidVersion> versions;

    public AndroidVersionAdapter(List<AndroidVersion> versions) {
        this.versions = versions;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_android_version, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        AndroidVersion version = versions.get(position);

        holder.versionImage.setImageResource(version.imageResId);
        holder.codeNameText.setText(version.codeName);
        holder.versionText.setText(version.version);

        if (position % 2 == 0) {
            holder.cardView.setCardBackgroundColor(Color.parseColor("#E8F5E9"));
        } else {
            holder.cardView.setCardBackgroundColor(Color.parseColor("#FFF3E0"));
        }

        holder.itemView.setOnClickListener(v ->
                Toast.makeText(v.getContext(),
                        "You selected: " + version.codeName + " (" + version.version + ")",
                        Toast.LENGTH_SHORT).show());
    }

    @Override
    public int getItemCount() {
        return versions.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        CardView cardView;
        ImageView versionImage;
        TextView codeNameText;
        TextView versionText;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.cardView);
            versionImage = itemView.findViewById(R.id.versionImage);
            codeNameText = itemView.findViewById(R.id.codeNameText);
            versionText = itemView.findViewById(R.id.versionText);
        }
    }
}