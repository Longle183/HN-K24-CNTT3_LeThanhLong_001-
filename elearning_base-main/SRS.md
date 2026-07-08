# SOFTWARE REQUIREMENT SPECIFICATION (SRS)

# Chức năng: Learning Path

---

# 1. Giới thiệu

## 1.1 Mục tiêu

Bổ sung chức năng Learning Path giúp học viên học theo đúng lộ trình.

Mỗi Learning Path bao gồm nhiều khóa học.

Các khóa học có thứ tự Step 1 → Step 2 → Step 3 ...

Học viên chỉ được học khóa tiếp theo khi đã hoàn thành khóa trước.

---

# 2. Entity hiện có

- User
- Course

---

# 3. Entity bổ sung

## LearningPath

| Thuộc tính | Kiểu |
|------------|------|
| id | Long |
| name | String |
| description | String |

---

## LearningPathCourse

| Thuộc tính | Kiểu |
|------------|------|
| id | Long |
| learningPath | LearningPath |
| course | Course |
| stepOrder | Integer |

---

## UserCourseProgress

| Thuộc tính | Kiểu |
|------------|------|
| id | Long |
| user | User |
| course | Course |
| completed | Boolean |
| completedAt | LocalDateTime |

---

# 4. Quan hệ

LearningPath

↓

LearningPathCourse

↓

Course

User

↓

UserCourseProgress

↓

Course

---

# 5. Functional Requirements

## FR1

Admin tạo Learning Path.

---

## FR2

Admin thêm Course vào Learning Path.

---

## FR3

Admin quy định Step cho từng Course.

---

## FR4

Học viên đánh dấu hoàn thành Course.

---

## FR5

Học viên truy cập Course.

Hệ thống kiểm tra:

Nếu Step = 1

→ Cho phép học.

Nếu Step > 1

→ Kiểm tra Step trước.

Nếu Step trước chưa hoàn thành

→ Trả về lỗi 403.

---

# 6. API

## POST

/api/admin/path/{id}/courses

Chức năng:

Thêm Course vào Learning Path.

---

## POST

/api/student/course/{id}/complete

Chức năng:

Đánh dấu hoàn thành.

---

## GET

/api/student/course/{id}

Chức năng:

Kiểm tra điều kiện trước khi học.

---

# 7. Thuật toán Check Prerequisites

Input:

- userId
- courseId

Process:

Tìm LearningPathCourse của Course.

↓

Lấy stepOrder.

↓

Nếu stepOrder == 1

Cho phép truy cập.

↓

Nếu stepOrder > 1

Tìm Course có stepOrder = currentStep - 1.

↓

Kiểm tra UserCourseProgress.

↓

Nếu completed == true

Cho phép truy cập.

↓

Nếu completed == false

Throw BusinessException.

---

# 8. Error Response

HTTP Status

403 Forbidden

```

```json
{
    "status":403,
    "message":"Bạn phải hoàn thành Step trước."
}
```