/*
 * Code chức năng cá nhân - KidLearn App
 * Sinh viên: Nguyễn Thanh Kiên - B22DCAT159
 * Chức năng liên quan: Hoạt động học số đếm / Kết nối lớp học và giáo viên
 * Ghi chú: File được trích từ project gốc để nộp phần code cá nhân.
 */

package com.example.kid_app.child;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.kid_app.R;
import com.example.kid_app.common.AppConstants;
import com.example.kid_app.common.BaseActivity;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Màn hình bài tập của trẻ. Class này tải bài tập được giao, kiểm tra trạng thái đã nộp và mở đúng hoạt động học tập.
 */
/**
 * Ghi chú API ngoài: Firebase Firestore được sử dụng để lưu/truy vấn dữ liệu lớp học, bài tập và kết quả học tập.
 */
public class ChildAssignmentActivity extends BaseActivity {

    private RecyclerView rvAssignments;
    private AssignmentAdapter adapter;
    private List<Map<String, Object>> assignmentList = new ArrayList<>();
    private FirebaseFirestore db;
    private String classId;
    private String childId;
    private TextView tvEmpty;
    private Set<String> submittedAssignmentIds = new HashSet<>();

    @Override
    /**
     * Khởi tạo màn hình, ánh xạ dữ liệu ban đầu, thiết lập giao diện và các sự kiện người dùng.
     */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_child_assignment);

        db = FirebaseFirestore.getInstance();
        classId = getIntent().getStringExtra("classId");
        
        SharedPreferences prefs = getSharedPreferences(AppConstants.PREF_NAME, Context.MODE_PRIVATE);
        childId = prefs.getString(AppConstants.PREF_SELECTED_CHILD_ID, null);

        rvAssignments = findViewById(R.id.rv_assignments);
        tvEmpty = findViewById(R.id.tv_empty);
        
        rvAssignments.setLayoutManager(new LinearLayoutManager(this));
        adapter = new AssignmentAdapter(assignmentList);
        rvAssignments.setAdapter(adapter);

        findViewById(R.id.btn_back).setOnClickListener(v -> finish());

        loadSubmittedAssignments();
    }

    /**
     * Tải danh sách bài tập trẻ đã nộp để xác định trạng thái hoàn thành.
     */
    private void loadSubmittedAssignments() {
        if (childId == null) {
            loadAssignments();
            return;
        }

        db.collection(AppConstants.COL_ASSIGNMENT_SUBMISSIONS)
                .whereEqualTo("childId", childId)
                .whereEqualTo("status", "submitted")
                .addSnapshotListener((value, error) -> {
                    submittedAssignmentIds.clear();
                    if (value != null) {
                        for (QueryDocumentSnapshot doc : value) {
                            submittedAssignmentIds.add(doc.getString("assignmentId"));
                        }
                    }
                    loadAssignments();
                });
    }

    /**
     * Tải danh sách bài tập theo giáo viên/lớp từ Firestore.
     */
    private void loadAssignments() {
        if (classId == null) {
            tvEmpty.setVisibility(View.VISIBLE);
            return;
        }

        db.collection("assignments")
                .whereEqualTo("classId", classId)
                .whereEqualTo("status", "active")
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .addSnapshotListener((value, error) -> {
                    if (value != null) {
                        assignmentList.clear();
                        for (QueryDocumentSnapshot doc : value) {
                            String id = doc.getId();
                            // Chỉ thêm những bài chưa nộp
                            if (!submittedAssignmentIds.contains(id)) {
                                Map<String, Object> data = doc.getData();
                                data.put("id", id);
                                assignmentList.add(data);
                            }
                        }
                        adapter.notifyDataSetChanged();
                        tvEmpty.setVisibility(assignmentList.isEmpty() ? View.VISIBLE : View.GONE);
                    }
                });
    }

    /**
     * Mở đúng màn hình hoạt động học tập tương ứng với bài tập được giáo viên giao.
     */
    private void startAssignmentGame(Map<String, Object> item) {
        String gameType = String.valueOf(item.get("gameType"));
        String assignmentId = String.valueOf(item.get("id"));
        
        Intent intent;
        switch (gameType) {
            case "Thử thách con số": intent = new Intent(this, NumberMatchGameActivity.class); break;
            case "Đếm số quả": intent = new Intent(this, CountingFruitGameActivity.class); break;
            case "Ghép hình bóng": intent = new Intent(this, ShadowMatchGameActivity.class); break;
            case "Đúng con vật": intent = new Intent(this, AnimalGameActivity.class); break;
            case "Đúng chữ cái": intent = new Intent(this, AlphabetMatchGameActivity.class); break;
            case "Đúng loại quả": intent = new Intent(this, FruitMatchGameActivity.class); break;
            case "Đúng màu sắc": intent = new Intent(this, ColorMatchGameActivity.class); break;
            case "Quy luật logic": intent = new Intent(this, PatternGameActivity.class); break;
            case "Nhanh tay tinh mắt": intent = new Intent(this, FastEyeGameActivity.class); break;
            case "Ghép tranh trí tuệ": intent = new Intent(this, PuzzleGameActivity.class); break;
            default:
                Toast.makeText(this, "Trò chơi này đang được cập nhật!", Toast.LENGTH_SHORT).show();
                return;
        }

        intent.putExtra(AppConstants.KEY_ASSIGNMENT_ID, assignmentId);
        intent.putExtra("isAssignmentMode", true); // Chế độ bài tập
        startActivity(intent);
    }

    private class AssignmentAdapter extends RecyclerView.Adapter<AssignmentAdapter.ViewHolder> {
        private List<Map<String, Object>> list;
        public AssignmentAdapter(List<Map<String, Object>> list) { this.list = list; }

        @NonNull
        @Override
        /**
         * Tạo ViewHolder cho RecyclerView, dùng để hiển thị từng dòng/thẻ dữ liệu.
         */
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_assignment_card, parent, false));
        }

        @Override
        /**
         * Gắn dữ liệu thực tế vào từng item của RecyclerView.
         */
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            Map<String, Object> item = list.get(position);
            holder.tvTitle.setText(String.valueOf(item.getOrDefault("title", "Bài tập")));
            holder.tvClass.setText(String.valueOf(item.getOrDefault("gameType", "Thực hành")));
            holder.tvDueDate.setText("Hạn: " + item.getOrDefault("dueDate", "Không có"));
            
            holder.btnDetails.setOnClickListener(v -> startAssignmentGame(item));
        }

        @Override public int getItemCount() { return list.size(); }

        class ViewHolder extends RecyclerView.ViewHolder {
            TextView tvTitle, tvClass, tvDueDate;
            View btnDetails;
            public ViewHolder(@NonNull View v) {
                super(v);
                tvTitle = v.findViewById(R.id.tv_assignment_title);
                tvClass = v.findViewById(R.id.tv_class_tag);
                tvDueDate = v.findViewById(R.id.tv_due_date);
                btnDetails = v.findViewById(R.id.btn_details);
            }
        }
    }
}
