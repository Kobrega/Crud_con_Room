package com.example.crudconroom;

import android.content.Context;
import android.util.Log;

import java.util.List;

class TaskController {
    private final DaoTask daoTask;

    public TaskController(Context context) {
        TaskDatabase db = TaskDatabase.getInstance(context);
        this.daoTask = db.daoTask();
    }

    public boolean addTask(String title, String description, String date) {
        try {
            if(title == null  || title.isEmpty()) {
                return false;
            }

            Task task = new Task();
            task.taskTilte = title;
            task.taskDescription = description;
            task.createdAt = date;
            task.isCompleted = false;

            this.daoTask.insert(task);
            Log.i("TASK_SAVE", "La tarea se almacenó correctamente");
            return true;

        } catch (Exception e) {
            Log.e("TASK_SAVE", "Error al guardar la tarea: " + e.getMessage());
            return false;

        }
    }
    //obtenertodo
    public List<Task> getAllTasks() {
        return daoTask.getAllTasks();
    }
    //id para editar
    public Task getTaskById(int id) {
        return daoTask.getTaskById(id);
    }
    //Actualizar
    public void updateTask(Task task) {
        try {
            daoTask.update(task);
        } catch (Exception e) {
            Log.e("TASK_UPDATE_ERROR", e.getMessage());
        }
    }

    //eliminar
    public void deleteTask(Task task) {
        try {
            daoTask.delete(task);
        } catch (Exception e) {
            Log.e("TASK_DELETE_ERROR", e.getMessage());
        }
    }

}



