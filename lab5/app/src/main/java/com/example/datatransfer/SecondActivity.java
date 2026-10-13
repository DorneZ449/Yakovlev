package com.example.datatransfer;

import android.os.Bundle;
import android.widget.TextView;

public class SecondActivity extends androidx.appcompat.app.AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        String Buffer = "";
        TextView textViewName;

        Buffer = getIntent().getStringExtra("Name");
        textViewName = findViewById(R.id.textView_SecondName);
        textViewName.setText(Buffer);

        Buffer = getIntent().getStringExtra("YearBirth");
        textViewName = findViewById(R.id.textView_SecondBirthday);
        textViewName.setText(Buffer);

        Buffer = getIntent().getStringExtra("Social");
        textViewName = findViewById(R.id.textView_SecondStatus);
        textViewName.setText(Buffer);

        // Задание: отображаем данные двух флажков (CheckBox)
        boolean stipend = getIntent().getBooleanExtra("Stipend", false);
        boolean work = getIntent().getBooleanExtra("Work", false);
        String extra = "";
        if (stipend) extra += "получает стипендию";
        if (work) {
            if (!extra.isEmpty()) extra += ", ";
            extra += "работает";
        }
        if (extra.isEmpty()) extra = "не получает стипендию, не работает";
        textViewName = findViewById(R.id.textView_SecondExtra);
        textViewName.setText(extra);
    }
}
