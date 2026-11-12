package com.example.teambuilder;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class PlayersActivity extends AppCompatActivity {

    public static final String EXTRA_TEAM_ID = "team_id";
    public static final String EXTRA_TEAM_NAME = "team_name";

    private PlayerAdapter adapter;
    private int teamId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_players);

        teamId = getIntent().getIntExtra(EXTRA_TEAM_ID, -1);
        String teamName = getIntent().getStringExtra(EXTRA_TEAM_NAME);

        TextView tvTitle = findViewById(R.id.tvTitle);
        tvTitle.setText(teamName);

        RecyclerView rv = findViewById(R.id.rvPlayers);
        FloatingActionButton fab = findViewById(R.id.fabAddPlayer);

        adapter = new PlayerAdapter(new ArrayList<>());
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(adapter);

        fab.setOnClickListener(v -> {
            Intent intent = new Intent(this, AddPlayerActivity.class);
            intent.putExtra(EXTRA_TEAM_ID, teamId);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        AppDatabase.IO.execute(() -> {
            List<Player> players = AppDatabase.getInstance(this).playerDao().getForTeam(teamId);
            runOnUiThread(() -> adapter.setPlayers(players));
        });
    }
}
