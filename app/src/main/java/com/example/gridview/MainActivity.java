package com.example.gridview;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.widget.ArrayAdapter;
import android.widget.GridView;

public class MainActivity extends AppCompatActivity {

GridView gridView;
String[] number = new String[30];

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        for(int i = 0; i<number.length; i++){
            number[i] = "number " + i;
        }

        gridView = findViewById(R.id.Grid);

        ArrayAdapter<String> subjectArray = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,number);

        gridView.setAdapter(subjectArray);
    }
}