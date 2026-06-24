package com.example.todolist;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.List;

public class ToDoRepository {
    private ToDoDao mToDoDao;
    private LiveData<List<ToDo>> mAllTodo;

    ToDoRepository(Application application) {
        ToDoRoomDatabase db = ToDoRoomDatabase.getDatabase(application);
        mToDoDao = db.todoDao();
        mAllTodo = mToDoDao.get();
    }

    LiveData<List<ToDo>> getAllToDo() {
        return mAllTodo;
    }

    void insert(ToDo todo) {
        ToDoRoomDatabase.databaseWriteExecutor.execute(() -> {
            mToDoDao.insert(todo);
        });
    }
}
