package com.example.teambuilder;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddTeamActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_team);

        EditText etName = findViewById(R.id.etTeamName);
        Button btnSubmit = findViewById(R.id.btnSubmitTeam);

        btnSubmit.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            if (name.isEmpty()) {
                Toast.makeText(this, "Please enter a team name", Toast.LENGTH_SHORT).show();
                return;
            }
            AppDatabase.IO.execute(() -> {
                AppDatabase.getInstance(this).teamDao().insert(new Team(name));
                runOnUiThread(this::finish);
            });
        });
    }
}