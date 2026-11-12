package com.example.openapi;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class BreweryAdapter extends RecyclerView.Adapter<BreweryAdapter.ViewHolder> {

    public interface OnMapClickListener {
        void onMapClick(Brewery brewery);
    }

    private List<Brewery> breweries;
    private final OnMapClickListener listener;

    public BreweryAdapter(List<Brewery> breweries, OnMapClickListener listener) {
        this.breweries = breweries;
        this.listener = listener;
    }

    public void setBreweries(List<Brewery> newList) {
        this.breweries = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_brewery, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        final Brewery b = breweries.get(position);
        holder.tvName.setText(b.getName());
        holder.btnMap.setOnClickListener(v -> listener.onMapClick(b));
    }

    @Override
    public int getItemCount() {
        return breweries.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName;
        Button btnMap;

        ViewHolder(View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            btnMap = itemView.findViewById(R.id.btnMap);
        }
    }
}