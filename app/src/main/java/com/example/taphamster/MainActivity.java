package com.example.taphamster;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    long counter = 0;
    TextView textView;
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
        textView = findViewById(R.id.kolTap);
    }

    public void tapHam(View view) {
        counter += 1;
        String s;
        if ((counter % 10 == 2 || counter % 10 == 3 || counter % 10 == 4) &&
                (counter % 100 != 12 && counter % 100 != 13 && counter % 100 != 14)) {
            s = "Потрогано " + counter + " раза";
        } else {
            s = "Потрогано " + counter + " раз";
        }
        textView.setText(s);
    }
    public void tapClean(View view) {
        counter = 0;
        textView.setText("Жмякай");
    }
}

