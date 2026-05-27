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
 * Model: class_members (top-level collection)
 * Firestore path: /class_members/{member_id}
 *
 * Top-level vì cần query hai chiều:
 * - "Tất cả thành viên của lớp X" → where classId == X
 * - "Bé Y đang học lớp nào" → where childId == Y
 */
public class ClassMember {

    @DocumentId
    private String memberId;

    private String classId;
    private String childId;

    /** account_id của phụ huynh đã cho bé tham gia lớp */
    private String joinedByParentId;

    /** "active" | "left" | "suspended" */
    private String memberStatus;

    @ServerTimestamp
    private Date joinedAt;

    /** Nullable — khi rời lớp */
    private Date leftAt;

    // Required by Firestore
    public ClassMember() {}

    public ClassMember(String classId, String childId, String joinedByParentId) {
        this.classId = classId;
        this.childId = childId;
        this.joinedByParentId = joinedByParentId;
        this.memberStatus = "active";
    }

    // Getters & Setters
    public String getMemberId() { return memberId; }
    /**
     * Cập nhật giá trị thuộc tính MemberId cho model dữ liệu.
     */
    public void setMemberId(String memberId) { this.memberId = memberId; }

    /**
     * Trả về giá trị thuộc tính ClassId của model dữ liệu.
     */
    public String getClassId() { return classId; }
    /**
     * Cập nhật giá trị thuộc tính ClassId cho model dữ liệu.
     */
    public void setClassId(String classId) { this.classId = classId; }

    /**
     * Trả về giá trị thuộc tính ChildId của model dữ liệu.
     */
    public String getChildId() { return childId; }
    /**
     * Cập nhật giá trị thuộc tính ChildId cho model dữ liệu.
     */
    public void setChildId(String childId) { this.childId = childId; }

    /**
     * Trả về giá trị thuộc tính JoinedByParentId của model dữ liệu.
     */
    public String getJoinedByParentId() { return joinedByParentId; }
    /**
     * Cập nhật giá trị thuộc tính JoinedByParentId cho model dữ liệu.
     */
    public void setJoinedByParentId(String joinedByParentId) { this.joinedByParentId = joinedByParentId; }

    /**
     * Trả về giá trị thuộc tính MemberStatus của model dữ liệu.
     */
    public String getMemberStatus() { return memberStatus; }
    /**
     * Cập nhật giá trị thuộc tính MemberStatus cho model dữ liệu.
     */
    public void setMemberStatus(String memberStatus) { this.memberStatus = memberStatus; }

    /**
     * Trả về giá trị thuộc tính JoinedAt của model dữ liệu.
     */
    public Date getJoinedAt() { return joinedAt; }
    /**
     * Cập nhật giá trị thuộc tính JoinedAt cho model dữ liệu.
     */
    public void setJoinedAt(Date joinedAt) { this.joinedAt = joinedAt; }

    /**
     * Trả về giá trị thuộc tính LeftAt của model dữ liệu.
     */
    public Date getLeftAt() { return leftAt; }
    /**
     * Cập nhật giá trị thuộc tính LeftAt cho model dữ liệu.
     */
    public void setLeftAt(Date leftAt) { this.leftAt = leftAt; }

    /**
     * Kiểm tra bản ghi có đang ở trạng thái active hay không.
     */
    public boolean isActive() { return "active".equals(memberStatus); }
}
