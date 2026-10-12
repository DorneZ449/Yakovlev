package com.example.aswitch;

import android.os.Bundle;
import android.view.View;

public class ThirdActivity extends androidx.appcompat.app.AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.screen_third);
    }

    // Кнопка "Назад" - возвращаемся на второй экран
    public void onBack(View view) {
        finish();
    }
}
