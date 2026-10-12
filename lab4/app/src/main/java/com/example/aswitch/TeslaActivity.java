package com.example.aswitch;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class TeslaActivity extends androidx.appcompat.app.AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.new_screen);
    }

    // Переход на третий экран
    public void onToThird(View view) {
        Intent intent = new Intent(TeslaActivity.this, ThirdActivity.class);
        startActivity(intent);
    }
}
