package com.example.flaga_gr1;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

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
    }

    public void b2(View view) {
        view.setVisibility(View.INVISIBLE);
    }
    public void b3(View view) {
        view.setVisibility(View.INVISIBLE);
    }
    public void b5(View view) {
        view.setVisibility(View.INVISIBLE);
    }
    public void b6(View view) {
        view.setVisibility(View.INVISIBLE);
    }
    public void b1(View view) {
        Toast.makeText(this,
                        "to jest kolor z flagi polski",
                        Toast.LENGTH_SHORT)
                .show();
    }
    public void b4(View view) {
        Toast.makeText(this,
                        "to jest kolor z flagi polski",
                        Toast.LENGTH_SHORT)
                .show();
    }
}