# Code chức năng cá nhân - KidLearn App

## 1. Thông tin sinh viên

- Họ và tên: Nguyễn Thanh Kiên
- Mã sinh viên: B22DCAT159
- Đề tài: Ứng dụng học tập cho trẻ em KidLearn

## 2. Chức năng cá nhân thực hiện

Repository này chỉ chứa các file code liên quan đến nội dung cá nhân thực hiện, gồm 2 nhóm chức năng:

### Chức năng 4: Hoạt động học số đếm

Chức năng này hỗ trợ trẻ học số đếm bằng hình ảnh trực quan và âm thanh phát âm số cơ bản. Nội dung bao gồm cả phần học tập và phần thực hành.

Các nội dung chính:

- Hiển thị danh sách/menu hoạt động học số đếm.
- Hiển thị số cơ bản bằng giao diện trực quan.
- Phát âm số bằng Android TextToSpeech API.
- Thực hành đếm số lượng đối tượng qua hình ảnh.
- Trò chơi ghép số, giúp trẻ nhận biết và ghi nhớ số.

### Chức năng 7: Kết nối lớp học và giáo viên

Chức năng này hỗ trợ giáo viên tạo lớp học, cấp mã tham gia, liên kết trẻ vào lớp và giao bài tập liên quan đến hoạt động học số đếm.

Các nội dung chính:

- Giáo viên tạo lớp học.
- Hệ thống sinh mã tham gia lớp.
- Phụ huynh/trẻ nhập mã để tham gia lớp.
- Giáo viên quản lý lớp và danh sách học sinh.
- Giáo viên tạo và giao bài tập.
- Trẻ xem bài tập được giao và thực hiện bài tập.
- Hệ thống lưu thông tin lớp học, bài tập và kết quả làm bài trên Firestore.

## 3. Cấu trúc thư mục

```text
B22DCAT159_KidLearn_ChucNangCaNhan/
├── README.md
├── .gitignore
├── counting/
├── class_connection/
├── model/
├── repository/
├── layouts/
└── drawable/
```

## 4. Danh sách file liên quan

### 4.1. Nhóm chức năng học số đếm

| File | Vai trò |
|---|---|
| `counting/CountingListActivity.java` | Hiển thị menu/danh sách hoạt động học số đếm |
| `counting/CountingGameActivity.java` | Xử lý bài học số đếm, hiển thị số và phát âm số |
| `counting/CountingFruitGameActivity.java` | Xử lý phần thực hành đếm số bằng hình ảnh |
| `counting/NumberMatchGameActivity.java` | Trò chơi ghép số, hỗ trợ trẻ nhận biết số |
| `model/CountingActivity.java` | Model dữ liệu cho hoạt động học số đếm |
| `layouts/activity_counting_menu.xml` | Giao diện menu hoạt động học số đếm |
| `layouts/activity_counting_game.xml` | Giao diện màn hình học số đếm |
| `layouts/activity_counting_fruit_game.xml` | Giao diện màn hình thực hành đếm số |
| `drawable/bg_module_counting.xml` | Tài nguyên giao diện liên quan đến module đếm số |

### 4.2. Nhóm chức năng kết nối lớp học và giáo viên

| File | Vai trò |
|---|---|
| `class_connection/CreateClassActivity.java` | Giáo viên tạo lớp học và sinh mã tham gia |
| `class_connection/ClassManagementActivity.java` | Giáo viên quản lý danh sách lớp học |
| `class_connection/ClassDetailActivity.java` | Hiển thị chi tiết lớp học và danh sách học sinh |
| `class_connection/JoinClassActivity.java` | Phụ huynh/trẻ nhập mã để tham gia lớp |
| `class_connection/AddStudentActivity.java` | Hỗ trợ thêm hoặc quản lý học sinh trong lớp |
| `class_connection/CreateAssignmentActivity.java` | Giáo viên tạo và giao bài tập cho lớp |
| `class_connection/AssignmentManagementActivity.java` | Giáo viên quản lý danh sách bài tập đã giao |
| `class_connection/AssignmentDetailActivity.java` | Xem chi tiết bài tập và kết quả thực hiện |
| `class_connection/ChildAssignmentActivity.java` | Trẻ xem danh sách bài tập được giao |
| `repository/ClassRepository.java` | Xử lý thao tác lớp học với Firestore |
| `repository/AssignmentRepository.java` | Xử lý thao tác bài tập và bài nộp với Firestore |

### 4.3. Nhóm model dữ liệu

| File | Vai trò |
|---|---|
| `model/AppClass.java` | Model lưu thông tin lớp học |
| `model/ClassMember.java` | Model lưu thông tin thành viên lớp học |
| `model/Assignment.java` | Model lưu thông tin bài tập giáo viên giao |
| `model/AssignmentSubmission.java` | Model lưu kết quả/bài nộp của trẻ |

### 4.4. Nhóm giao diện XML

| File | Vai trò |
|---|---|
| `layouts/activity_create_class.xml` | Giao diện tạo lớp học |
| `layouts/activity_class_management.xml` | Giao diện quản lý lớp học |
| `layouts/activity_class_detail.xml` | Giao diện chi tiết lớp học |
| `layouts/activity_join_class.xml` | Giao diện nhập mã tham gia lớp |
| `layouts/activity_add_student.xml` | Giao diện thêm/quản lý học sinh |
| `layouts/activity_create_assignment.xml` | Giao diện tạo bài tập |
| `layouts/activity_assignment_management.xml` | Giao diện quản lý bài tập |
| `layouts/activity_assignment_detail.xml` | Giao diện chi tiết bài tập |
| `layouts/activity_child_assignment.xml` | Giao diện danh sách bài tập của trẻ |
| `layouts/item_assignment_card.xml` | Giao diện một thẻ bài tập |
| `layouts/item_class_card.xml` | Giao diện một thẻ lớp học |
| `layouts/item_student_in_class.xml` | Giao diện một học sinh trong lớp |
| `layouts/item_student_submission.xml` | Giao diện kết quả/bài nộp của học sinh |

## 5. Công nghệ/API sử dụng trong chức năng

- Java
- Android Studio
- XML Layout
- Firebase Authentication
- Firebase Firestore
- Android TextToSpeech API

## 6. Ghi chú nộp bài

Repository này là phần code cá nhân được trích từ project gốc, không phải một Android project độc lập để chạy trực tiếp. Để chạy ứng dụng hoàn chỉnh, cần tích hợp các file này với project KidLearn đầy đủ, bao gồm cấu hình Gradle, AndroidManifest, Firebase và các file dùng chung của hệ thống.

Các file đã được bổ sung chú thích đầu file để làm rõ đây là phần code liên quan đến chức năng cá nhân thực hiện.


## 6. Ghi chú tối ưu trước khi upload

- Thư mục đã được rút gọn, chỉ giữ các file liên quan trực tiếp đến chức năng cá nhân.
- Đã loại bỏ các file hướng dẫn/danh sách phụ không cần thiết, nội dung mô tả được tập trung trong `README.md`.
- Các file Java đã được bổ sung comment tại cấp class, hàm xử lý chính và các vị trí gọi API ngoài như Firebase Firestore, Android TextToSpeech.
- Các file XML giao diện/tài nguyên liên quan cũng được thêm comment mô tả mục đích sử dụng.
