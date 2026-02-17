package com.example.myfirst;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    TextView showDate;
    TextView showTime;

    String selectedDate;
    String selectedTime;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Log.d("LIFECYCLE", "onCreate");

        Button btnDate = findViewById(R.id.btnDate);
        Button btnTime = findViewById(R.id.btnTime);
        Button btnConfirm = findViewById(R.id.btnConfirm);
        Button btnShare = findViewById(R.id.btnShare);

        showDate = findViewById(R.id.showDate);
        showTime = findViewById(R.id.showTime);

        btnDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Calendar calendar = Calendar.getInstance();

                DatePickerDialog dialog = new DatePickerDialog(MainActivity.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(android.widget.DatePicker view,
                                                  int year,
                                                  int month,
                                                  int dayOfMonth) {

                                month = month + 1;
                                selectedDate = dayOfMonth + "." + month + "." + year;
                                showDate.setText(selectedDate);
                            }
                        },
                        calendar.get(Calendar.YEAR),
                        calendar.get(Calendar.MONTH),
                        calendar.get(Calendar.DAY_OF_MONTH)
                );

                dialog.show();
            }
        });

        btnTime.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Calendar calendar = Calendar.getInstance();

                TimePickerDialog dialog = new TimePickerDialog(
                        MainActivity.this,
                        new TimePickerDialog.OnTimeSetListener() {
                            @Override
                            public void onTimeSet(android.widget.TimePicker view,
                                                  int hourOfDay,
                                                  int minute) {

                                selectedTime = hourOfDay + ":" + minute;
                                showTime.setText(selectedTime);
                            }
                        },
                        calendar.get(Calendar.HOUR_OF_DAY),
                        calendar.get(Calendar.MINUTE),
                        true
                );

                dialog.show();
            }
        });


        btnConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {


                if (selectedDate == null || selectedTime == null) {

                    AlertDialog.Builder errorDialog = new AlertDialog.Builder(MainActivity.this);
                    errorDialog.setTitle("Ошибка");
                    errorDialog.setMessage("Сначала выберите дату и время!");
                    errorDialog.setPositiveButton("OK", null);
                    errorDialog.show();

                } else {

                    AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
                    builder.setTitle("Подтверждение");
                    builder.setMessage("Создать встречу " + selectedDate + " в " + selectedTime + "?");

                    builder.setPositiveButton("Да", new android.content.DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(android.content.DialogInterface dialogInterface, int whichButton) {

                            Intent intent = new Intent(MainActivity.this, ResultActivity.class);
                            intent.putExtra("date", selectedDate);
                            intent.putExtra("time", selectedTime);
                            startActivity(intent);
                        }
                    });

                    builder.setNegativeButton("Нет", null);
                    builder.show();
                }
            }
        });


        btnShare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String text = "Встреча назначена на " +
                        selectedDate + " в " + selectedTime;

                Intent intent = new Intent(Intent.ACTION_SEND);
                intent.setType("text/plain");
                intent.putExtra(Intent.EXTRA_TEXT, text);

                startActivity(Intent.createChooser(intent, "Поделиться через"));
            }
        });
    }

    @Override
    protected void onStart() {
        super.onStart();
        Log.d("LIFECYCLE", "onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d("LIFECYCLE", "onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d("LIFECYCLE", "onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d("LIFECYCLE", "onStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d("LIFECYCLE", "onDestroy");
    }
}
