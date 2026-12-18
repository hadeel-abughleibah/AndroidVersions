package com.example.androidversions;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.androidversions.databinding.ItemAndroidVersionBinding;

import java.util.List;

public class AndroidVersionAdapter extends RecyclerView.Adapter<AndroidVersionAdapter.VersionViewHolder> {

    private final List<AndroidVersion> versions;

    public AndroidVersionAdapter(List<AndroidVersion> versions) {
        this.versions = versions;
    }

    @NonNull
    @Override
    public VersionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        ItemAndroidVersionBinding binding = ItemAndroidVersionBinding.inflate(
                LayoutInflater.from(parent.getContext()),
                parent,
                false
        );
        return new VersionViewHolder(binding);
    }

    @Override
    public void onBindViewHolder(@NonNull VersionViewHolder holder, int position) {
        AndroidVersion item = versions.get(position);

        holder.binding.ivLogo.setImageResource(item.imageResId);
        holder.binding.tvCodeName.setText(item.codeName);
        holder.binding.tvVersion.setText(item.version);
        holder.binding.tvVersion.setTextColor(Color.parseColor("#374151"));
        int bgColor = (position % 2 == 0)
                ? Color.parseColor("#FFFFFF")
                : Color.parseColor("#E5E9F0");
        holder.binding.getRoot().setCardBackgroundColor(bgColor);

        holder.itemView.setOnClickListener(v -> Toast.makeText(
                v.getContext(),
                "You selected: " + item.codeName + " (" + item.version + ")",
                Toast.LENGTH_SHORT
        ).show());
    }

    @Override
    public int getItemCount() {
        return versions.size();
    }

    public static class VersionViewHolder extends RecyclerView.ViewHolder {
        final ItemAndroidVersionBinding binding;

        public VersionViewHolder(ItemAndroidVersionBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
