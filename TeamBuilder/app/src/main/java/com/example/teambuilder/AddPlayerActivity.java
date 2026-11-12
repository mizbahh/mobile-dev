package com.example.teambuilder;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddPlayerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_player);

        final int teamId = getIntent().getIntExtra(PlayersActivity.EXTRA_TEAM_ID, -1);

        EditText etFirst = findViewById(R.id.etFirstName);
        EditText etLast = findViewById(R.id.etLastName);
        EditText etPosition = findViewById(R.id.etPosition);
        Button btnSubmit = findViewById(R.id.btnSubmitPlayer);

        btnSubmit.setOnClickListener(v -> {
            String first = etFirst.getText().toString().trim();
            String last = etLast.getText().toString().trim();
            String position = etPosition.getText().toString().trim();

            if (first.isEmpty() || last.isEmpty() || position.isEmpty()) {
                Toast.makeText(this, "Please fill in every field", Toast.LENGTH_SHORT).show();
                return;
            }
            AppDatabase.IO.execute(() -> {
                AppDatabase.getInstance(this).playerDao()
                        .insert(new Player(teamId, first, last, position));
                runOnUiThread(this::finish);
            });
        });
    }
}
