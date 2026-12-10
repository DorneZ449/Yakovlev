package com.example.directory;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    // Создание меню
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    // Обработка нажатий пунктов меню
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Находим объект TextView по его идентификатору
        TextView textView = findViewById(R.id.textView2);

        // Обработка выбранного пользователем пункта меню (задание: 10 команд)
        int id = item.getItemId();

        switch (id) {
            case R.id.menuIdentifier:
                textView.setText(R.string.strIdentifier);
                break;
            case R.id.menuComment:
                textView.setText(R.string.strComment);
                break;
            case R.id.menuVariable:
                textView.setText(R.string.strVariable);
                break;
            case R.id.menuArgument:
                textView.setText(R.string.strArgument);
                break;
            case R.id.menuParameter:
                textView.setText(R.string.strParameter);
                break;
            case R.id.menuArray:
                textView.setText(R.string.strArray);
                break;
            case R.id.menuLoop:
                textView.setText(R.string.strLoop);
                break;
            case R.id.menuFunction:
                textView.setText(R.string.strFunction);
                break;
            case R.id.menuClass:
                textView.setText(R.string.strClass);
                break;
            case R.id.menuObject:
                textView.setText(R.string.strObject);
                break;
        }

        return super.onOptionsItemSelected(item);
    }
}
