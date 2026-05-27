/*
 * Code chức năng cá nhân - KidLearn App
 * Sinh viên: Nguyễn Thanh Kiên - B22DCAT159
 * Chức năng liên quan: Hoạt động học số đếm / Kết nối lớp học và giáo viên
 * Ghi chú: File được trích từ project gốc để nộp phần code cá nhân.
 */

package com.example.kid_app.child;

import android.os.Bundle;
import android.widget.TextView;

import com.example.kid_app.R;
import com.example.kid_app.common.BaseActivity;

/**
 * CountingListActivity — Placeholder cho module Học số đếm (Bước 9).
 *
 * Bước 5: chỉ hiển thị placeholder.
 * Bước 9: sẽ thêm danh sách bài học số đếm + activity đếm vật thể.
 */
public class CountingListActivity extends BaseActivity {

    @Override
    /**
     * Khởi tạo màn hình, ánh xạ dữ liệu ban đầu, thiết lập giao diện và các sự kiện người dùng.
     */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_counting_menu);

        findViewById(R.id.btn_back).setOnClickListener(v -> finish());
        
        findViewById(R.id.card_mode_1).setOnClickListener(v -> {
            startActivity(new android.content.Intent(this, CountingGameActivity.class));
        });
        
        findViewById(R.id.card_mode_2).setOnClickListener(v -> {
            startActivity(new android.content.Intent(this, CountingFruitGameActivity.class));
        });
    }
}
