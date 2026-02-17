package com.example.myfirst;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        TextView showResult = findViewById(R.id.showResult);

        String date = getIntent().getStringExtra("date");
        String time = getIntent().getStringExtra("time");

        showResult.setText("Встреча создана:\n" + date + " в " + time);
    }
}
