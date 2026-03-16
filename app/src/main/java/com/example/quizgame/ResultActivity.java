package com.example.quizgame;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    TextView tvFinalScore, tvTotal, tvMessage;
    EditText etPlayerName;
    Button btnSaveScore, btnPlayAgain, btnHome;
    DatabaseHelper dbHelper;
    int score, total;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        // Nhận điểm từ QuizActivity
        score = getIntent().getIntExtra("SCORE", 0);
        total = getIntent().getIntExtra("TOTAL", 100);

        // Kết nối giao diện
        tvFinalScore = findViewById(R.id.tvFinalScore);
        tvTotal      = findViewById(R.id.tvTotal);
        tvMessage    = findViewById(R.id.tvMessage);
        etPlayerName = findViewById(R.id.etPlayerName);
        btnSaveScore = findViewById(R.id.btnSaveScore);
        btnPlayAgain = findViewById(R.id.btnPlayAgain);
        btnHome      = findViewById(R.id.btnHome);
        dbHelper     = new DatabaseHelper(this);

        // Hiển thị điểm
        tvFinalScore.setText("⭐ Điểm của bạn: " + score);
        tvTotal.setText("Tổng điểm tối đa: " + total);

        // Thông điệp theo điểm
        if (score >= 80)      tvMessage.setText("🎉 Xuất sắc! Bạn thật tuyệt!");
        else if (score >= 50) tvMessage.setText("👍 Khá tốt! Cố gắng hơn nhé!");
        else                  tvMessage.setText("😅 Ôn lại kiến thức thôi nào!");

        // Nút Lưu điểm
        btnSaveScore.setOnClickListener(v -> {
            String name = etPlayerName.getText().toString().trim();
            if (name.isEmpty()) {
                Toast.makeText(this, "⚠️ Vui lòng nhập tên!", Toast.LENGTH_SHORT).show();
            } else {
                dbHelper.saveScore(name, score);
                Toast.makeText(this, "✅ Đã lưu điểm!", Toast.LENGTH_SHORT).show();
                btnSaveScore.setEnabled(false);
                btnSaveScore.setText("✅ ĐÃ LƯU");
            }
        });

        // Nút Chơi lại
        btnPlayAgain.setOnClickListener(v -> {
            startActivity(new Intent(this, QuizActivity.class));
            finish();
        });

        // Nút Về trang chủ
        btnHome.setOnClickListener(v -> {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        });
    }
}