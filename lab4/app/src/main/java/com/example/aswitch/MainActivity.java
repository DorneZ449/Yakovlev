package com.example.aswitch;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    // Обработка нажатия кнопки - переход на второй экран
    public void onClick(View view) {
        Intent intent = new Intent(MainActivity.this, TeslaActivity.class);
        // Запуск второго экрана
        startActivity(intent);
    }
}
