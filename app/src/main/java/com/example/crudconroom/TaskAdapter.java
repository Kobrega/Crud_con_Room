package com.example.crudconroom;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.TaskViewHolder> {
    private final List<Task> taskList = new ArrayList<>();

    public void setDataList(List<Task> taskList) {
        this.taskList.clear();
        if (taskList != null){
            this.taskList.addAll(taskList);

        }
        notifyDataSetChanged();

    }

    @NotNull
    @Override
    public TaskViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_task, parent, false);
        return new TaskViewHolder(view);

    }

    @Override
    public void onBindViewHolder(@NotNull TaskViewHolder holder, int position) {
        Task task = taskList.get(position);
        holder.tvTitle.setText(task.taskTilte);
        holder.tvDate.setText(task.createdAt);
        holder.cbCompleted.setChecked(task.isCompleted);
        holder.cbCompleted.setEnabled(false);

    }

    @Override
    public int getItemCount() {
        return taskList.size();
    }

    public static class TaskViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitle;
        TextView tvDate;
        CheckBox cbCompleted;

        public TaskViewHolder(@NotNull View itemView) {
            super(itemView);
            tvTitle = itemView.findViewById(R.id.tvTitle);
            tvDate = itemView.findViewById(R.id.tvDate);
            cbCompleted = itemView.findViewById(R.id.cbCompleted);
        }


    }


}
