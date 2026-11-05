package com.example.switchingfragments;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity
{
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        BottomNavigationView nav = findViewById(R.id.bottom_nav);

        nav.setOnItemSelectedListener(item -> {
            if (item.getItemId() == R.id.nav_home)
                show(new InstructionsFragment());
            else if (item.getItemId() == R.id.nav_game)
                show(new GameFragment());
            else if (item.getItemId() == R.id.nav_history)
                show(new HistoryFragment());
            return true;
        });

        nav.setOnItemReselectedListener(item -> {
            if (item.getItemId() == R.id.nav_game)
                show(new GameFragment());
            else if (item.getItemId() == R.id.nav_history)
                show(new HistoryFragment());
        });

        if (savedInstanceState == null)
            show(new InstructionsFragment());
    }

    private void show(Fragment fragment)
    {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragment_container, fragment)
                .commit();
    }

    public void showResults(String message)
    {
        show(ResultFragment.newInstance(message));
    }
}