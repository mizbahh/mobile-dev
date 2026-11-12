package com.example.teambuilder;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface PlayerDao {
    @Insert
    void insert(Player player);

    @Query("SELECT * FROM players WHERE teamId = :teamId ORDER BY id")
    List<Player> getForTeam(int teamId);
}
