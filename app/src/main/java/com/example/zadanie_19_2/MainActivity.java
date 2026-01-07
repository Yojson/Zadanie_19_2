package com.example.zadanie_19_2;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import java.time.LocalTime;

public class MainActivity extends AppCompatActivity {

    private TimePicker timePicker;
    private Button sprawdz;
    private TextView result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(com.example.zadanie_19_2.R.layout.activity_main);

        timePicker = findViewById(R.id.timePicker);
        sprawdz = findViewById(R.id.sprawdz);
        result = findViewById(R.id.result);

        sprawdz.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sprawdzGodzine();
            }
        });
    }

    private void sprawdzGodzine() {

        int hour = timePicker.getHour();
        int minute = timePicker.getMinute();

        LocalTime wybranyCzas = LocalTime.of(hour, minute);
        LocalTime otwarcie = LocalTime.of(8, 0);
        LocalTime zamkniecie = LocalTime.of(16, 0);

        if (!wybranyCzas.isBefore(otwarcie) && wybranyCzas.isBefore(zamkniecie)) {
            Toast.makeText(this, "Otwarte, zapraszamy!", Toast.LENGTH_SHORT).show();
            result.setText("Otwarte");
        } else {
            Toast.makeText(this, "Zamknięte", Toast.LENGTH_SHORT).show();
            result.setText("Zamknięte");
        }
    }
}
