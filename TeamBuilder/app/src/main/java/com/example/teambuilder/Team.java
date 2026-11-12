package com.example.teambuilder;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "teams")
public class Team {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public String name;

    public Team(String name) {
        this.name = name;
    }
}
