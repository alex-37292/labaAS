package com.example.firstlaba;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SecondActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        TextView tvMessage = findViewById(R.id.tvMessage);
        Button btnBack = findViewById(R.id.btnBack);

        // Получаем сообщение из Intent
        String message = getIntent().getStringExtra("MESSAGE");
        tvMessage.setText(message);

        // Обработка кнопки Назад
        btnBack.setOnClickListener(v -> {
            finish(); // Закрываем текущую Activity
        });
    }
}