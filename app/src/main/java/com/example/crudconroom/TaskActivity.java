package com.example.crudconroom;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class TaskActivity  extends AppCompatActivity {


        private EditText etTitle, etDescription;
        private Button btnSave, btnDelete;
        private TaskController controller;
        private int taskId = 0;
        private Task currentTask;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_add_task);


            controller = new TaskController(this);

            etTitle = findViewById(R.id.etTitle);
            etDescription = findViewById(R.id.etDescription);
            btnSave = findViewById(R.id.btnSave);
            btnDelete = findViewById(R.id.btnDelete);


            if (getIntent().hasExtra("task_id")) {
                taskId = getIntent().getIntExtra("task_id", 0);
                currentTask = controller.getTaskById(taskId);

                if (currentTask != null) {
                    etTitle.setText(currentTask.taskTilte);
                    etDescription.setText(currentTask.taskDescription);
                    btnDelete.setVisibility(View.VISIBLE);
                }
            }

            btnSave.setOnClickListener(v -> saveTask());

            btnDelete.setOnClickListener(v -> {
                if (currentTask != null) {
                    controller.deleteTask(currentTask);
                    Toast.makeText(this, "Tarea Eliminada", Toast.LENGTH_SHORT).show();
                    finish();
                }
            });
        }

        private void saveTask() {
            String title = etTitle.getText().toString().trim();
            String description = etDescription.getText().toString().trim();
            String date = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(new Date());


            if (title.isEmpty()) {
                etTitle.setError("Requerido");
                return;
            }

            boolean success;

            if (taskId == 0) {

                success = controller.addTask(title, description, date);
            } else {
                currentTask.taskTilte = title;
                currentTask.taskDescription = description;


                controller.updateTask (currentTask);
                success = true;
            }

            if (success) {
                Toast.makeText(this, "Tarea Guardada", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Error al guardar", Toast.LENGTH_SHORT).show();
            }
        }


}
