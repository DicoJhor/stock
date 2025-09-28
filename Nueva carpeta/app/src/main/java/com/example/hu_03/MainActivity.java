package com.example.hu_03;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnHU03;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnHU03 = findViewById(R.id.btnHU03);

        btnHU03.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Abrir la actividad HU-03
                Intent intent = new Intent(MainActivity.this, HU03Activity.class);
                startActivity(intent);
            }
        });
    }
}
