package com.example.quizgame;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class ScoreboardActivity extends AppCompatActivity {

    ListView listScores;
    Button btnBack;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scoreboard);

        dbHelper    = new DatabaseHelper(this);
        listScores  = findViewById(R.id.listScores);
        btnBack     = findViewById(R.id.btnBack);

        // Lấy top 5 điểm từ database
        ArrayList<String> scores = dbHelper.getTopScores();

        if (scores.isEmpty()) {
            scores.add("Chưa có điểm nào được lưu!");
        }

        // Hiển thị lên ListView
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                R.layout.list_item_score,
                scores);
        listScores.setAdapter(adapter);

        btnBack.setOnClickListener(v -> finish());
    }
}