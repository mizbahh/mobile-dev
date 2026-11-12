package com.example.teambuilder;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private TeamAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView rv = findViewById(R.id.rvTeams);
        FloatingActionButton fab = findViewById(R.id.fabAddTeam);

        adapter = new TeamAdapter(new ArrayList<>(), team -> {
            Intent intent = new Intent(this, PlayersActivity.class);
            intent.putExtra(PlayersActivity.EXTRA_TEAM_ID, team.id);
            intent.putExtra(PlayersActivity.EXTRA_TEAM_NAME, team.name);
            startActivity(intent);
        });
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(adapter);

        fab.setOnClickListener(v -> startActivity(new Intent(this, AddTeamActivity.class)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        AppDatabase.IO.execute(() -> {
            List<Team> teams = AppDatabase.getInstance(this).teamDao().getAll();
            runOnUiThread(() -> adapter.setTeams(teams));
        });
    }
}