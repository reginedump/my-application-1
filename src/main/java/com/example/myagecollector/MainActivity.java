package com.example.myagecollector;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    TextView selectedDate, resultAge;
    Button pickDateBtn, calculateBtn;

    int day, month, year;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        selectedDate = findViewById(R.id.selectedDate);
        resultAge = findViewById(R.id.resultAge);
        pickDateBtn = findViewById(R.id.pickDateBtn);
        calculateBtn = findViewById(R.id.calculateBtn);

        pickDateBtn.setOnClickListener(v -> showDatePicker());

        calculateBtn.setOnClickListener(v -> calculateAge());
    }

    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();

        int currentYear = calendar.get(Calendar.YEAR);
        int currentMonth = calendar.get(Calendar.MONTH);
        int currentDay = calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(this,
                (view, y, m, d) -> {
                    year = y;
                    month = m;
                    day = d;
                    selectedDate.setText(day + "/" + (month + 1) + "/" + year);
                },
                currentYear, currentMonth, currentDay);

        datePickerDialog.show();
    }

    private void calculateAge() {
        if (year == 0) {
            resultAge.setText("Please select birthdate");
            return;
        }

        Calendar today = Calendar.getInstance();

        int age = today.get(Calendar.YEAR) - year;

        if (today.get(Calendar.MONTH) < month ||
                (today.get(Calendar.MONTH) == month &&
                        today.get(Calendar.DAY_OF_MONTH) < day)) {
            age--;
        }

        resultAge.setText("Your Age: " + age + " years");
    }
}