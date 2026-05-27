/*
 * Code chức năng cá nhân - KidLearn App
 * Sinh viên: Nguyễn Thanh Kiên - B22DCAT159
 * Chức năng liên quan: Hoạt động học số đếm / Kết nối lớp học và giáo viên
 * Ghi chú: File được trích từ project gốc để nộp phần code cá nhân.
 */

package com.example.kid_app.teacher;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.kid_app.R;
import com.example.kid_app.auth.AuthService;
import com.example.kid_app.common.BaseActivity;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * Màn hình tạo lớp học dành cho giáo viên. Class này nhận thông tin lớp, sinh mã tham gia và lưu lớp mới lên Firestore.
 */
/**
 * Ghi chú API ngoài: Firebase Firestore được sử dụng để lưu/truy vấn dữ liệu lớp học, bài tập và kết quả học tập.
 */
public class CreateClassActivity extends BaseActivity {

    private EditText etClassName, etClassDesc;
    private TextView tvJoinCode;
    private String generatedCode;
    private FirebaseFirestore db;
    private AuthService authService;

    @Override
    /**
     * Khởi tạo màn hình, ánh xạ dữ liệu ban đầu, thiết lập giao diện và các sự kiện người dùng.
     */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_class);

        db = FirebaseFirestore.getInstance();
        authService = new AuthService();

        bindViews();
        generateRandomCode();
    }

    /**
     * Ánh xạ các thành phần giao diện XML vào biến Java để xử lý trong code.
     */
    private void bindViews() {
        etClassName = findViewById(R.id.et_class_name);
        etClassDesc = findViewById(R.id.et_class_desc);
        tvJoinCode = findViewById(R.id.tv_join_code);

        findViewById(R.id.btn_back).setOnClickListener(v -> finish());

        findViewById(R.id.btn_copy).setOnClickListener(v -> {
            ClipboardManager clipboard = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("Join Code", generatedCode);
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "Đã sao chép mã!", Toast.LENGTH_SHORT).show();
        });

        findViewById(R.id.btn_complete).setOnClickListener(v -> createClass());
    }

    /**
     * Sinh mã tham gia lớp ngẫu nhiên để phụ huynh/trẻ nhập khi muốn tham gia lớp.
     */
    private void generateRandomCode() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < 6; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        generatedCode = sb.toString();
        tvJoinCode.setText(generatedCode);
    }

    /**
     * Gọi Firestore API để tạo lớp học mới trong collection classes.
     */
    private void createClass() {
        String name = etClassName.getText().toString().trim();
        String desc = etClassDesc.getText().toString().trim();

        if (name.isEmpty()) {
            etClassName.setError("Vui lòng nhập tên lớp");
            return;
        }

        Map<String, Object> clazz = new HashMap<>();
        clazz.put("className", name);
        clazz.put("description", desc);
        clazz.put("joinCode", generatedCode);
        clazz.put("teacherId", authService.getCurrentUser() != null ? authService.getCurrentUser().getUid() : "unknown");
        clazz.put("studentCount", 0);
        clazz.put("status", "active");
        clazz.put("createdAt", com.google.firebase.Timestamp.now());

        db.collection("classes").add(clazz)
                .addOnSuccessListener(documentReference -> {
                    Toast.makeText(this, "Tạo lớp thành công! 🎉", Toast.LENGTH_LONG).show();
                    finish();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Lỗi: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                });
    }
}
