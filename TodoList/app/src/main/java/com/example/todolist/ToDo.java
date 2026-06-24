package com.example.todolist;

import androidx.annotation.NonNull;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "todo_table")
public class ToDo {
    @PrimaryKey
    @NonNull
    @ColumnInfo(name = "todo")
    private String mToDo;

    public ToDo(@NonNull String todo) {
        this.mToDo = todo;
    }

    public String getToDo() {
        return mToDo;
    }
}
