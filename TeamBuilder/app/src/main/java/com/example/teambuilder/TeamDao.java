package com.example.teambuilder;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface TeamDao {
    @Insert
    void insert(Team team);

    @Query("SELECT * FROM teams ORDER BY id")
    List<Team> getAll();
}
