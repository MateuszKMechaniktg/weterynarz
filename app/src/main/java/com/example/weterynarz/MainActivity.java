package com.example.weterynarz;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        ArrayList<String> zwierzeta = new ArrayList<>();
        zwierzeta.add("Kot");
        zwierzeta.add("Pies");
        zwierzeta.add("Świnka morska");
        ListView listView = findViewById(R.id.lista);
        ArrayAdapter<String> arrayAdapter =  new ArrayAdapter<>(MainActivity.this, android.R.layout.simple_list_item_1, zwierzeta);
        listView.setAdapter(arrayAdapter);
    }
}