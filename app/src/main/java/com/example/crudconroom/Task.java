package com.example.crudconroom;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "tasks")
public class Task {

    @PrimaryKey(autoGenerate = true)
    public int id;
    @ColumnInfo(name = "task_title")
    public String taskTilte;
    @ColumnInfo(name = "task_description")
    public String taskDescription;
    @ColumnInfo(name = "created_at")
    public String createdAt;
    @ColumnInfo(name = "is_completed")
    public Boolean isCompleted;


    public Task() {
    }

    public Task(String taskTitle, String taskDescription, String createdAt, Boolean isCompleted) {
        this.taskTilte = taskTitle;
        this.taskDescription = taskDescription;
        this.createdAt = createdAt;
        this.isCompleted = isCompleted;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }



}
