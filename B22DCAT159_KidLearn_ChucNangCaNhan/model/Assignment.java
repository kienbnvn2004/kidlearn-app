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
 * Model: assignments (top-level collection)
 * Firestore path: /assignments/{assignment_id}
 */
public class Assignment {

    @DocumentId
    private String assignmentId;

    private String classId;
    private String contentId;
    private String teacherId;
    private String title;
    private String instructions;
    private Date dueAt;

    /** 0=draft | 1=published | 2=closed */
    private int status;

    @ServerTimestamp
    private Date createdAt;

    // Required by Firestore
    public Assignment() {}

    public Assignment(String classId, String contentId, String teacherId, String title, Date dueAt) {
        this.classId = classId;
        this.contentId = contentId;
        this.teacherId = teacherId;
        this.title = title;
        this.dueAt = dueAt;
        this.status = 1;
    }

    // Getters & Setters
    public String getAssignmentId() { return assignmentId; }
    /**
     * Cập nhật giá trị thuộc tính AssignmentId cho model dữ liệu.
     */
    public void setAssignmentId(String assignmentId) { this.assignmentId = assignmentId; }
    /**
     * Trả về giá trị thuộc tính ClassId của model dữ liệu.
     */
    public String getClassId() { return classId; }
    /**
     * Cập nhật giá trị thuộc tính ClassId cho model dữ liệu.
     */
    public void setClassId(String classId) { this.classId = classId; }
    /**
     * Trả về giá trị thuộc tính ContentId của model dữ liệu.
     */
    public String getContentId() { return contentId; }
    /**
     * Cập nhật giá trị thuộc tính ContentId cho model dữ liệu.
     */
    public void setContentId(String contentId) { this.contentId = contentId; }
    /**
     * Trả về giá trị thuộc tính TeacherId của model dữ liệu.
     */
    public String getTeacherId() { return teacherId; }
    /**
     * Cập nhật giá trị thuộc tính TeacherId cho model dữ liệu.
     */
    public void setTeacherId(String teacherId) { this.teacherId = teacherId; }
    /**
     * Trả về giá trị thuộc tính Title của model dữ liệu.
     */
    public String getTitle() { return title; }
    /**
     * Cập nhật giá trị thuộc tính Title cho model dữ liệu.
     */
    public void setTitle(String title) { this.title = title; }
    /**
     * Trả về giá trị thuộc tính Instructions của model dữ liệu.
     */
    public String getInstructions() { return instructions; }
    /**
     * Cập nhật giá trị thuộc tính Instructions cho model dữ liệu.
     */
    public void setInstructions(String instructions) { this.instructions = instructions; }
    /**
     * Trả về giá trị thuộc tính DueAt của model dữ liệu.
     */
    public Date getDueAt() { return dueAt; }
    /**
     * Cập nhật giá trị thuộc tính DueAt cho model dữ liệu.
     */
    public void setDueAt(Date dueAt) { this.dueAt = dueAt; }
    /**
     * Trả về giá trị thuộc tính Status của model dữ liệu.
     */
    public int getStatus() { return status; }
    /**
     * Cập nhật giá trị thuộc tính Status cho model dữ liệu.
     */
    public void setStatus(int status) { this.status = status; }
    /**
     * Trả về giá trị thuộc tính CreatedAt của model dữ liệu.
     */
    public Date getCreatedAt() { return createdAt; }
    /**
     * Cập nhật giá trị thuộc tính CreatedAt cho model dữ liệu.
     */
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }
    /**
     * Kiểm tra bài tập có đang ở trạng thái published hay không.
     */
    public boolean isPublished() { return status == 1; }
}
