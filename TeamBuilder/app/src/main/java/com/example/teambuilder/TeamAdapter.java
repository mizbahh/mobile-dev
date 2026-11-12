package com.example.teambuilder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class TeamAdapter extends RecyclerView.Adapter<TeamAdapter.ViewHolder> {

    public interface OnPlayersClickListener {
        void onPlayersClick(Team team);
    }

    private List<Team> teams;
    private final OnPlayersClickListener listener;

    public TeamAdapter(List<Team> teams, OnPlayersClickListener listener) {
        this.teams = teams;
        this.listener = listener;
    }

    public void setTeams(List<Team> newTeams) {
        this.teams = newTeams;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_team, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        final Team team = teams.get(position);
        holder.tvName.setText(team.name);
        holder.btnPlayers.setOnClickListener(v -> listener.onPlayersClick(team));
    }

    @Override
    public int getItemCount() {
        return teams.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName;
        Button btnPlayers;

        ViewHolder(View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvTeamName);
            btnPlayers = itemView.findViewById(R.id.btnPlayers);
        }
    }
}
