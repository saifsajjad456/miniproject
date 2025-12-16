package com.example.ass3;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "notes")
public class Note {

    @PrimaryKey(autoGenerate = true)
    public int id;

    public String content;

    // Constructor
    public Note(String content) {
        this.content = content;
    }

    // Empty constructor for Room
    public Note() {}
}
