/*
 * Code chức năng cá nhân - KidLearn App
 * Sinh viên: Nguyễn Thanh Kiên - B22DCAT159
 * Chức năng liên quan: Hoạt động học số đếm / Kết nối lớp học và giáo viên
 * Ghi chú: File được trích từ project gốc để nộp phần code cá nhân.
 */

package com.example.kid_app.teacher;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.kid_app.R;
import com.example.kid_app.common.AppConstants;
import com.example.kid_app.common.BaseActivity;
import com.example.kid_app.data.mapper.DocumentMapper;
import com.example.kid_app.data.model.ChildProfile;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.ListenerRegistration;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * Màn hình chi tiết bài tập. Class này hiển thị danh sách trẻ đã/chưa hoàn thành và thống kê kết quả nộp bài.
 */
/**
 * Ghi chú API ngoài: Firebase Firestore được sử dụng để lưu/truy vấn dữ liệu lớp học, bài tập và kết quả học tập.
 */
public class AssignmentDetailActivity extends BaseActivity {

    private TextView tvTitleHeader, tvDueDate, tvSubmittedSummary, tvAverageScore, tvStatusTitle;
    private TextView btnFilterDone, btnFilterPending;
    private ProgressBar pbCompletion;
    private RecyclerView rvSubmissions;
    private SubmissionAdapter adapter;
    
    private List<ChildProfile> allStudents = new ArrayList<>();
    private List<ChildProfile> displayedStudents = new ArrayList<>();
    private Map<String, Integer> studentScores = new HashMap<>();
    
    private FirebaseFirestore db;
    private String assignmentId, classId;
    private boolean showingDone = true;
    private ListenerRegistration submissionsListener;

    @Override
    /**
     * Khởi tạo màn hình, ánh xạ dữ liệu ban đầu, thiết lập giao diện và các sự kiện người dùng.
     */
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_assignment_detail);

        db = FirebaseFirestore.getInstance();
        assignmentId = getIntent().getStringExtra("assignment_id");

        bindViews();
        loadAssignmentData();
    }

    /**
     * Ánh xạ các thành phần giao diện XML vào biến Java để xử lý trong code.
     */
    private void bindViews() {
        tvTitleHeader = findViewById(R.id.tv_assignment_title_header);
        tvDueDate = findViewById(R.id.tv_due_date_info);
        tvSubmittedSummary = findViewById(R.id.tv_submitted_summary);
        tvAverageScore = findViewById(R.id.tv_average_score);
        tvStatusTitle = findViewById(R.id.tv_status_title);
        pbCompletion = findViewById(R.id.pb_completion_percent);
        
        btnFilterDone = findViewById(R.id.btn_filter_done);
        btnFilterPending = findViewById(R.id.btn_filter_pending);

        rvSubmissions = findViewById(R.id.rv_submissions);
        rvSubmissions.setLayoutManager(new LinearLayoutManager(this));
        adapter = new SubmissionAdapter(displayedStudents);
        rvSubmissions.setAdapter(adapter);

        findViewById(R.id.btn_back).setOnClickListener(v -> finish());

        btnFilterDone.setOnClickListener(v -> {
            showingDone = true;
            updateTabUI();
            filterList();
        });

        btnFilterPending.setOnClickListener(v -> {
            showingDone = false;
            updateTabUI();
            filterList();
        });
    }

    /**
     * Tải thông tin bài tập từ Firestore để hiển thị chi tiết cho giáo viên.
     */
    private void loadAssignmentData() {
        if (assignmentId == null) return;

        db.collection("assignments").document(assignmentId).get()
                .addOnSuccessListener(doc -> {
                    if (doc.exists()) {
                        if (tvTitleHeader != null) tvTitleHeader.setText(doc.getString("title"));
                        if (tvDueDate != null) tvDueDate.setText("📅 Hạn nộp: " + doc.getString("dueDate"));
                        classId = doc.getString("classId");
                        loadClassStudents();
                    }
                });
    }

    /**
     * Tải danh sách trẻ trong lớp để đối chiếu với danh sách bài nộp.
     */
    private void loadClassStudents() {
        if (classId == null) return;

        db.collection("class_members")
                .whereEqualTo("classId", classId)
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {
                    allStudents.clear();
                    final int total = queryDocumentSnapshots.size();
                    if (total == 0) {
                        updateStatsUI(0, 0);
                        return;
                    }

                    final int[] loadedCount = {0};
                    for (DocumentSnapshot doc : queryDocumentSnapshots) {
                        String childId = doc.getString("childId");
                        db.collection("child_profiles").document(childId).get()
                                .addOnSuccessListener(childDoc -> {
                                    ChildProfile profile = DocumentMapper.toChildProfile(childDoc);
                                    if (profile != null) allStudents.add(profile);
                                    
                                    loadedCount[0]++;
                                    if (loadedCount[0] == total) {
                                        listenToSubmissions();
                                    }
                                });
                    }
                });
    }

    /**
     * Lắng nghe thay đổi dữ liệu bài nộp trên Firestore theo thời gian thực.
     */
    private void listenToSubmissions() {
        if (submissionsListener != null) submissionsListener.remove();

        submissionsListener = db.collection("assignment_submissions")
                .whereEqualTo("assignmentId", assignmentId)
                .addSnapshotListener((value, error) -> {
                    if (value != null) {
                        studentScores.clear();
                        for (QueryDocumentSnapshot doc : value) {
                            String cId = doc.getString("childId");
                            Long score = doc.getLong("score");
                            if (cId != null) {
                                studentScores.put(cId, score != null ? score.intValue() : 0);
                            }
                        }
                        updateStatsUI(allStudents.size(), studentScores.size());
                        filterList();
                    }
                });
    }

    /**
     * Cập nhật các số liệu thống kê bài tập như số trẻ đã hoàn thành/chưa hoàn thành.
     */
    private void updateStatsUI(int total, int submitted) {
        if (tvSubmittedSummary != null) tvSubmittedSummary.setText("Đã làm bài: " + submitted + "/" + total + " học sinh");
        
        if (pbCompletion != null) {
            pbCompletion.setMax(total > 0 ? total : 100);
            pbCompletion.setProgress(submitted);
        }
        
        if (btnFilterDone != null) btnFilterDone.setText("Đã làm (" + submitted + ")");
        if (btnFilterPending != null) btnFilterPending.setText("Chưa làm (" + (total - submitted) + ")");
        
        double avg = 0;
        if (!studentScores.isEmpty()) {
            int sum = 0;
            for (int s : studentScores.values()) sum += s;
            avg = (double) sum / studentScores.size();
        }
        if (tvAverageScore != null) tvAverageScore.setText(String.format(Locale.getDefault(), "⭐ Điểm trung bình: %.1f", avg));
    }

    /**
     * Lọc danh sách hiển thị theo tab hoặc trạng thái hoàn thành.
     */
    private void filterList() {
        displayedStudents.clear();
        for (ChildProfile student : allStudents) {
            boolean isSubmitted = studentScores.containsKey(student.getChildId());
            if (showingDone && isSubmitted) {
                displayedStudents.add(student);
            } else if (!showingDone && !isSubmitted) {
                displayedStudents.add(student);
            }
        }
        adapter.notifyDataSetChanged();
    }

    /**
     * Cập nhật giao diện tab lọc danh sách bài nộp.
     */
    private void updateTabUI() {
        btnFilterDone.setAlpha(showingDone ? 1.0f : 0.6f);
        btnFilterPending.setAlpha(showingDone ? 0.6f : 1.0f);
        if (tvStatusTitle != null) tvStatusTitle.setText(showingDone ? "Danh sách đã hoàn thành" : "Danh sách chưa hoàn thành");
    }

    @Override
    /**
     * Giải phóng tài nguyên đang sử dụng để tránh rò rỉ bộ nhớ.
     */
    protected void onDestroy() {
        if (submissionsListener != null) submissionsListener.remove();
        super.onDestroy();
    }

    private class SubmissionAdapter extends RecyclerView.Adapter<SubmissionAdapter.ViewHolder> {
        private List<ChildProfile> list;
        public SubmissionAdapter(List<ChildProfile> list) { this.list = list; }

        @NonNull
        @Override
        /**
         * Tạo ViewHolder cho RecyclerView, dùng để hiển thị từng dòng/thẻ dữ liệu.
         */
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_student_in_class, parent, false);
            return new ViewHolder(view);
        }

        @Override
        /**
         * Gắn dữ liệu thực tế vào từng item của RecyclerView.
         */
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            ChildProfile item = list.get(position);
            holder.tvName.setText(item.getFullName());
            holder.tvId.setText("Mã bé: " + (item.getChildId() != null ? item.getChildId().substring(0,6).toUpperCase() : "N/A"));
            
            // ĐỔI AVATAR TẠI ĐÂY: Dựa trên giới tính của bé
            if (holder.ivAvatar != null) {
                String gender = item.getGender();
                if ("female".equals(gender)) {
                    holder.ivAvatar.setImageResource(R.drawable.hoc_sinh_nu);
                } else {
                    holder.ivAvatar.setImageResource(R.drawable.hoc_sinh_nam);
                }
            }

            if (studentScores.containsKey(item.getChildId())) {
                int score = studentScores.get(item.getChildId());
                holder.tvStatus.setVisibility(View.VISIBLE);
                holder.tvStatus.setText("✅ Điểm đạt được: " + score + "/10");
                holder.tvStatus.setTextColor(getResources().getColor(R.color.primary_green_dark));
            } else {
                holder.tvStatus.setVisibility(View.VISIBLE);
                holder.tvStatus.setText("⚠️ Chưa nộp bài");
                holder.tvStatus.setTextColor(getResources().getColor(R.color.secondary_orange));
            }
            if (holder.btnAction != null) holder.btnAction.setVisibility(View.GONE);
        }

        @Override
        /**
         * Trả về giá trị thuộc tính ItemCount của model dữ liệu.
         */
        public int getItemCount() { return list.size(); }

        class ViewHolder extends RecyclerView.ViewHolder {
            TextView tvName, tvId, tvStatus;
            ImageView ivAvatar;
            View btnAction;
            public ViewHolder(@NonNull View itemView) {
                super(itemView);
                tvName = itemView.findViewById(R.id.tv_student_name);
                tvId = itemView.findViewById(R.id.tv_parent_info);
                tvStatus = itemView.findViewById(R.id.tv_status_text);
                ivAvatar = itemView.findViewById(R.id.iv_student_avatar);
                btnAction = itemView.findViewById(R.id.btn_student_action);
            }
        }
    }
}
