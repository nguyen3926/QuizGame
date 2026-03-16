package com.example.quizgame;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class QuizActivity extends AppCompatActivity {

    // Khai báo giao diện
    TextView tvQuestion, tvScore, tvQuestionNumber;
    Button btnA, btnB, btnC, btnD;
    ProgressBar progressBar;

    // Biến đếm
    int currentQuestion = 0;
    int score = 0;

    // =============================================
    // DỮ LIỆU CÂU HỎI - Bạn có thể thêm/sửa tại đây!
    // =============================================
    String[] questions = {
            "Thủ đô của Việt Nam là gì?",
            "1 + 1 = ?",
            "Con gì kêu 'gâu gâu'?",
            "Màu của bầu trời là màu gì?",
            "Việt Nam có bao nhiêu tỉnh thành?",
            "Android Studio dùng ngôn ngữ lập trình nào?",
            "Google được thành lập năm nào?",
            "CPU là viết tắt của từ gì?",
            "1 KB bằng bao nhiêu Byte?",
            "Ứng dụng Android có đuôi file là gì?"
    };

    String[] optionsA = {"Hà Nội",  "3",    "Con mèo",  "Xanh",   "62 tỉnh", "Python", "1996", "Central Processing Unit", "512",  ".exe"};
    String[] optionsB = {"Đà Nẵng", "2",    "Con chó",  "Đỏ",     "63 tỉnh", "Java",   "1998", "Computer Power Unit",     "1024", ".apk"};
    String[] optionsC = {"TP.HCM",  "1",    "Con trâu", "Vàng",   "64 tỉnh", "C++",    "2000", "Core Processing Unit",    "2048", ".ipa"};
    String[] optionsD = {"Huế",     "4",    "Con bò",   "Trắng",  "65 tỉnh", "Kotlin", "2004", "Central Program Unit",    "4096", ".zip"};

    // Đáp án đúng: 0=A, 1=B, 2=C, 3=D
    int[] correctAnswers = {0, 1, 1, 0, 1, 1, 1, 0, 1, 1};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        // Kết nối giao diện
        tvQuestion       = findViewById(R.id.tvQuestion);
        tvScore          = findViewById(R.id.tvScore);
        tvQuestionNumber = findViewById(R.id.tvQuestion_number);
        progressBar      = findViewById(R.id.progressBar);
        btnA = findViewById(R.id.btnA);
        btnB = findViewById(R.id.btnB);
        btnC = findViewById(R.id.btnC);
        btnD = findViewById(R.id.btnD);

        // Hiển thị câu hỏi đầu tiên
        loadQuestion();

        // Xử lý khi bấm đáp án
        btnA.setOnClickListener(v -> checkAnswer(0));
        btnB.setOnClickListener(v -> checkAnswer(1));
        btnC.setOnClickListener(v -> checkAnswer(2));
        btnD.setOnClickListener(v -> checkAnswer(3));
    }

    void loadQuestion() {
        // Hiển thị câu hỏi và đáp án
        tvQuestion.setText(questions[currentQuestion]);
        btnA.setText("A.  " + optionsA[currentQuestion]);
        btnB.setText("B.  " + optionsB[currentQuestion]);
        btnC.setText("C.  " + optionsC[currentQuestion]);
        btnD.setText("D.  " + optionsD[currentQuestion]);

        // Cập nhật tiến độ
        tvQuestionNumber.setText("Câu " + (currentQuestion + 1) + "/" + questions.length);
        progressBar.setProgress(currentQuestion + 1);

        // Reset màu nút
        resetButtonColors();
    }

    void checkAnswer(int selected) {
        // Tắt các nút để tránh bấm nhiều lần
        setButtonsEnabled(false);

        // Kiểm tra đúng/sai
        if (selected == correctAnswers[currentQuestion]) {
            score += 10;
            tvScore.setText("⭐ Điểm: " + score);
            getButtonByIndex(selected).setBackgroundColor(Color.parseColor("#4CAF50")); // Xanh lá = đúng
        } else {
            getButtonByIndex(selected).setBackgroundColor(Color.parseColor("#F44336"));  // Đỏ = sai
            getButtonByIndex(correctAnswers[currentQuestion]).setBackgroundColor(Color.parseColor("#4CAF50")); // Hiện đáp án đúng
        }

        // Chờ 1 giây rồi qua câu tiếp theo
        new Handler().postDelayed(() -> {
            currentQuestion++;
            if (currentQuestion < questions.length) {
                loadQuestion();
                setButtonsEnabled(true);
            } else {
                // Hết câu hỏi → sang màn hình kết quả
                Intent intent = new Intent(QuizActivity.this, ResultActivity.class);
                intent.putExtra("SCORE", score);
                intent.putExtra("TOTAL", questions.length * 10);
                startActivity(intent);
                finish();
            }
        }, 1000);
    }

    Button getButtonByIndex(int index) {
        switch (index) {
            case 0: return btnA;
            case 1: return btnB;
            case 2: return btnC;
            default: return btnD;
        }
    }

    void resetButtonColors() {
        int color = Color.parseColor("#0F3460");
        btnA.setBackgroundColor(color);
        btnB.setBackgroundColor(color);
        btnC.setBackgroundColor(color);
        btnD.setBackgroundColor(color);
    }

    void setButtonsEnabled(boolean enabled) {
        btnA.setEnabled(enabled);
        btnB.setEnabled(enabled);
        btnC.setEnabled(enabled);
        btnD.setEnabled(enabled);
    }
}