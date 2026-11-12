package com.example.teambuilder;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {Team.class, Player.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    public static final ExecutorService IO = Executors.newSingleThreadExecutor();

    private static AppDatabase instance;

    public abstract TeamDao teamDao();

    public abstract PlayerDao playerDao();

    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(
                    context.getApplicationContext(),
                    AppDatabase.class,
                    "teams.db").build();
        }
        return instance;
    }
}
