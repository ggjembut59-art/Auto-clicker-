package com.example.autoclicker;

import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnStartClick = findViewById(R.id.btnStartClick);
        btnStartClick.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Membuka pengaturan aksesibilitas untuk mengaktifkan layanan
                Intent intent = new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS);
                startActivity(intent);
            }
        });
    }
}
