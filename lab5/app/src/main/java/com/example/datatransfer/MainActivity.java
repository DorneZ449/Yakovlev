package com.example.datatransfer;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;

public class MainActivity extends AppCompatActivity {

    public String SocialStatus = "Студент";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    // Обработка нажатия кнопки OK
    public void onClick(View view) {
        EditText editTextName = findViewById(R.id.editTextName);
        EditText editTextYearBirth = findViewById(R.id.editTextYearBirth);
        CheckBox checkBoxStipend = findViewById(R.id.checkStipend);
        CheckBox checkBoxWork = findViewById(R.id.checkWork);

        Intent intent = new Intent(MainActivity.this, SecondActivity.class);

        // Помещаем в объект intent данные, введенные пользователем на первом экране
        intent.putExtra("Name", editTextName.getText().toString());
        intent.putExtra("YearBirth", editTextYearBirth.getText().toString());
        intent.putExtra("Social", SocialStatus);
        // Задание: передаем состояния двух флажков (CheckBox)
        intent.putExtra("Stipend", checkBoxStipend.isChecked());
        intent.putExtra("Work", checkBoxWork.isChecked());

        startActivity(intent);
    }

    // Единый обработчик для всех радиокнопок
    public void onRadioClick(View view) {
        switch (view.getId()) {
            case (R.id.radioSchoolboy):
                SocialStatus = "Школьник";
                break;
            case (R.id.radioStudent):
                SocialStatus = "Студент";
                break;
            case (R.id.radioEngineer):
                SocialStatus = "Инженер";
                break;
        }
    }
}
