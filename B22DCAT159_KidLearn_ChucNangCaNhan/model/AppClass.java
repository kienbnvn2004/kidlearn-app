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
 * Model: classes (top-level collection)
 * Firestore path: /classes/{class_id}
 *
 * Đặt tên AppClass thay vì Class để tránh conflict với java.lang.Class.
 */
public class AppClass {

    @DocumentId
    private String classId;

    /** account_id của giáo viên sở hữu lớp */
    private String teacherId;

    private String className;
    private String gradeLevel;

    /** Mã ngắn để học sinh tham gia (vd: "ABC123") */
    private String joinCode;

    private String description;

    /** "active" | "archived" */
    private String status;

    @ServerTimestamp
    private Date createdAt;

    @ServerTimestamp
    private Date updatedAt;

    /** Nullable — soft delete */
    private Date deletedAt;

    // Required by Firestore
    public AppClass() {}

    public AppClass(String teacherId, String className, String gradeLevel, String joinCode) {
        this.teacherId = teacherId;
        this.className = className;
        this.gradeLevel = gradeLevel;
        this.joinCode = joinCode;
        this.status = "active";
    }

    // Getters & Setters
    public String getClassId() { return classId; }
    /**
     * Cập nhật giá trị thuộc tính ClassId cho model dữ liệu.
     */
    public void setClassId(String classId) { this.classId = classId; }

    /**
     * Trả về giá trị thuộc tính TeacherId của model dữ liệu.
     */
    public String getTeacherId() { return teacherId; }
    /**
     * Cập nhật giá trị thuộc tính TeacherId cho model dữ liệu.
     */
    public void setTeacherId(String teacherId) { this.teacherId = teacherId; }

    /**
     * Trả về giá trị thuộc tính ClassName của model dữ liệu.
     */
    public String getClassName() { return className; }
    /**
     * Cập nhật giá trị thuộc tính ClassName cho model dữ liệu.
     */
    public void setClassName(String className) { this.className = className; }

    /**
     * Trả về giá trị thuộc tính GradeLevel của model dữ liệu.
     */
    public String getGradeLevel() { return gradeLevel; }
    /**
     * Cập nhật giá trị thuộc tính GradeLevel cho model dữ liệu.
     */
    public void setGradeLevel(String gradeLevel) { this.gradeLevel = gradeLevel; }

    /**
     * Trả về giá trị thuộc tính JoinCode của model dữ liệu.
     */
    public String getJoinCode() { return joinCode; }
    /**
     * Cập nhật giá trị thuộc tính JoinCode cho model dữ liệu.
     */
    public void setJoinCode(String joinCode) { this.joinCode = joinCode; }

    /**
     * Trả về giá trị thuộc tính Description của model dữ liệu.
     */
    public String getDescription() { return description; }
    /**
     * Cập nhật giá trị thuộc tính Description cho model dữ liệu.
     */
    public void setDescription(String description) { this.description = description; }

    /**
     * Trả về giá trị thuộc tính Status của model dữ liệu.
     */
    public String getStatus() { return status; }
    /**
     * Cập nhật giá trị thuộc tính Status cho model dữ liệu.
     */
    public void setStatus(String status) { this.status = status; }

    /**
     * Trả về giá trị thuộc tính CreatedAt của model dữ liệu.
     */
    public Date getCreatedAt() { return createdAt; }
    /**
     * Cập nhật giá trị thuộc tính CreatedAt cho model dữ liệu.
     */
    public void setCreatedAt(Date createdAt) { this.createdAt = createdAt; }

    /**
     * Trả về giá trị thuộc tính UpdatedAt của model dữ liệu.
     */
    public Date getUpdatedAt() { return updatedAt; }
    /**
     * Cập nhật giá trị thuộc tính UpdatedAt cho model dữ liệu.
     */
    public void setUpdatedAt(Date updatedAt) { this.updatedAt = updatedAt; }

    /**
     * Trả về giá trị thuộc tính DeletedAt của model dữ liệu.
     */
    public Date getDeletedAt() { return deletedAt; }
    /**
     * Cập nhật giá trị thuộc tính DeletedAt cho model dữ liệu.
     */
    public void setDeletedAt(Date deletedAt) { this.deletedAt = deletedAt; }

    /**
     * Kiểm tra bản ghi có đang ở trạng thái active hay không.
     */
    public boolean isActive() { return "active".equals(status); }
}
