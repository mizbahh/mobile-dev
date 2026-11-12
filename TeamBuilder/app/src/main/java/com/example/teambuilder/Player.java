package com.example.teambuilder;

import androidx.room.Entity;
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

@Entity(
        tableName = "players",
        foreignKeys = @ForeignKey(
                entity = Team.class,
                parentColumns = "id",
                childColumns = "teamId",
                onDelete = ForeignKey.CASCADE),
        indices = {@Index("teamId")})
public class Player {
    @PrimaryKey(autoGenerate = true)
    public int id;
    public int teamId;
    public String firstName;
    public String lastName;
    public String position;

    public Player(int teamId, String firstName, String lastName, String position) {
        this.teamId = teamId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.position = position;
    }
}
