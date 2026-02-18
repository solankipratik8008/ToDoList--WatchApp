package com.example.midtermpractice_2_todoapp;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.midtermpractice_2_todoapp.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ActivityMainBinding binding;

    // Creating The Array
    private final List<String> tasks = new ArrayList<>();



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Connects the UI [cite: 64]
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        binding.btnAdd.setOnClickListener(v -> {

            //get the string from the edit text
            String task = binding.etTaskInput.getText().toString();

            if (!task.isEmpty()) {
                //Add the Task
                tasks.add(task);

                //Clear the edit text
                binding.etTaskInput.setText("");

                //Update the UI
                StringBuilder stringBuilder = new StringBuilder();
                for (String s : tasks) {
                    stringBuilder.append(s).append("\n");
                }
                binding.tvTaskDisplay.setText(stringBuilder.toString());


            }
        });

        binding.btnClear.setOnClickListener(v -> {
            tasks.clear();
            binding.tvTaskDisplay.setText("");
        });

    }
}



