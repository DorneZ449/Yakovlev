package com.example.screenrotation;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    // Ключ для сохранения счетчика пассажиров при повороте экрана
    private static final String KEY_COUNT = "COUNT";
    private static final String KEY_NAME = "NAME";

    int Counter = 0;
    TextView TextViewCounter;
    EditText editText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextViewCounter = findViewById(R.id.textViewCounter);
        editText = findViewById(R.id.editText);

        // Восстанавливаем данные, сохраненные до поворота экрана
        if (savedInstanceState != null) {
            Counter = savedInstanceState.getInt(KEY_COUNT, 0);
            TextViewCounter.setText("Всего вошло пассажиров: " + Counter + " чел.");
            editText.setText(savedInstanceState.getString(KEY_NAME));
        }
    }

    // Сохранение данных при повороте экрана (уничтожении Activity)
    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt(KEY_COUNT, Counter);
        outState.putString(KEY_NAME, editText.getText().toString());
    }

    // Обработка кнопки входа пассажира
    public void onPassengerClick(android.view.View view) {
        Counter++;
        TextViewCounter.setText("Всего вошло пассажиров: " + Counter + " чел.");
    }
}
