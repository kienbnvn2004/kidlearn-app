/*
 * Code chức năng cá nhân - KidLearn App
 * Sinh viên: Nguyễn Thanh Kiên - B22DCAT159
 * Chức năng liên quan: Hoạt động học số đếm / Kết nối lớp học và giáo viên
 * Ghi chú: File được trích từ project gốc để nộp phần code cá nhân.
 */

package com.example.kid_app.data.model;

import com.google.firebase.firestore.DocumentId;
import com.google.firebase.firestore.ServerTimestamp;

import java.util.Date;

/**
 * Model: assignment_submissions (top-level collection)
 * Firestore path: /assignment_submissions/{submission_id}
 */
public class AssignmentSubmission {

    @DocumentId
    private String submissionId;

    private String assignmentId;
    private String childId;

    /** Nullable — ID của lần làm bài gần nhất */
    private String latestAttemptId;

    /** "not_started" | "in_progress" | "submitted" | "reviewed" */
    private String status;

    private int score;

    private Date completedAt;
    private Date reviewedAt;

    // Required by Firestore
    public AssignmentSubmission() {}

    public AssignmentSubmission(String assignmentId, String childId) {
        this.assignmentId = assignmentId;
        this.childId = childId;
        this.status = "not_started";
        this.score = 0;
    }

    // Getters & Setters
    public String getSubmissionId() { return submissionId; }
    /**
     * Cập nhật giá trị thuộc tính SubmissionId cho model dữ liệu.
     */
    public void setSubmissionId(String s) { submissionId = s; }
    /**
     * Trả về giá trị thuộc tính AssignmentId của model dữ liệu.
     */
    public String getAssignmentId() { return assignmentId; }
    /**
     * Cập nhật giá trị thuộc tính AssignmentId cho model dữ liệu.
     */
    public void setAssignmentId(String s) { assignmentId = s; }
    /**
     * Trả về giá trị thuộc tính ChildId của model dữ liệu.
     */
    public String getChildId() { return childId; }
    /**
     * Cập nhật giá trị thuộc tính ChildId cho model dữ liệu.
     */
    public void setChildId(String s) { childId = s; }
    /**
     * Trả về giá trị thuộc tính LatestAttemptId của model dữ liệu.
     */
    public String getLatestAttemptId() { return latestAttemptId; }
    /**
     * Cập nhật giá trị thuộc tính LatestAttemptId cho model dữ liệu.
     */
    public void setLatestAttemptId(String s) { latestAttemptId = s; }
    /**
     * Trả về giá trị thuộc tính Status của model dữ liệu.
     */
    public String getStatus() { return status; }
    /**
     * Cập nhật giá trị thuộc tính Status cho model dữ liệu.
     */
    public void setStatus(String s) { status = s; }
    /**
     * Trả về giá trị thuộc tính Score của model dữ liệu.
     */
    public int getScore() { return score; }
    /**
     * Cập nhật giá trị thuộc tính Score cho model dữ liệu.
     */
    public void setScore(int score) { this.score = score; }
    /**
     * Trả về giá trị thuộc tính CompletedAt của model dữ liệu.
     */
    public Date getCompletedAt() { return completedAt; }
    /**
     * Cập nhật giá trị thuộc tính CompletedAt cho model dữ liệu.
     */
    public void setCompletedAt(Date d) { completedAt = d; }
    /**
     * Trả về giá trị thuộc tính ReviewedAt của model dữ liệu.
     */
    public Date getReviewedAt() { return reviewedAt; }
    /**
     * Cập nhật giá trị thuộc tính ReviewedAt cho model dữ liệu.
     */
    public void setReviewedAt(Date d) { reviewedAt = d; }
    /**
     * Kiểm tra bài nộp có đang ở trạng thái đã hoàn thành hay chưa.
     */
    public boolean isSubmitted() { return "submitted".equals(status) || "reviewed".equals(status); }
}
