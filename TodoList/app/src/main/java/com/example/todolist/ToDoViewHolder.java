package com.example.todolist;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class ToDoViewHolder extends RecyclerView.ViewHolder {
    private final TextView todoItemView;

    private ToDoViewHolder(@NonNull View itemView) {
        super(itemView);
        todoItemView = itemView.findViewById(R.id.textView);
    }

    public void bind(String text) {
        todoItemView.setText(text);
    }

    static ToDoViewHolder create(ViewGroup parent) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.recyclerview_item, parent, false);

        return new ToDoViewHolder(view);
    }
}
