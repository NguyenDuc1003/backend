
# 🗂️ Work Management Application

Ứng dụng giúp quản lý công việc nhóm theo workspace, bảng, nhóm và các task chi tiết. Cho phép phân quyền, deadline, timeline và notes.

---

## 🎯 User Flow (Kịch bản sử dụng)

1. Người dùng đăng nhập
2. Truy cập vào **workspace**
3. Hiển thị danh sách **board công việc** (ví dụ: `TakaIT`)
4. Trong mỗi board có nhiều **group** (ví dụ: `To-Do`, `Feature todo`)
5. Trong mỗi group:
   - Tạo / sửa / xoá **task**
   - Chọn **trạng thái**: `Todo`, `Working on it`, `Done`, `Expired`
   - Chọn **Due date**
   - Chọn **Timeline**
   - Ghi chú (Notes)

---

## 🧩 Chức năng chính

### 1. Frontend

- **Công nghệ gợi ý**: ReactJS + Tailwind CSS + Axios

#### 📁 Workspace View
- Sidebar hiển thị danh sách Workspace và Board
- Giao diện chính dạng bảng hiển thị các Group và Task
- **Tính năng chính**:
  - ✅ Thêm / xoá / đổi tên **Group**
  - ✅ Thêm / sửa / xoá **Task**
  - ✅ Chọn trạng thái task bằng dropdown
  - ✅ Chọn Due date và Timeline bằng DatePicker
  - ✅ Ghi chú cho task

#### 🔐 Authentication
- Đăng nhập / Đăng xuất / Đăng ký

---

### 2. Backend

- **Công nghệ gợi ý**: Spring Boot hoặc Vertx
- **Database**: Tùy chọn

---

## 🧾 API Design (RESTful)
### 📂 Board
| Method | Endpoint                | Mô tả                  |
|--------|-------------------------|------------------------|
| GET    | `/api/boards`           | Lấy danh sách board    |
| GET    | `/api/boards/:id`       | Lấy chi tiết board     |
| POST   | `/api/boards`           | Tạo board mới          |
| PUT    | `/api/boards/:id`       | Cập nhật board         |
| DELETE | `/api/boards/:id`       | Xoá board              |
| GET    | `/api/boards/:id/groups`| Lấy groups trong board |

### 📑 Group
| Method | Endpoint              | Mô tả |
|--------|-----------------------|-------|
| POST   | `/api/groups`         | Tạo group mới |
| GET    | `/api/groups/:id/tasks` | Lấy task trong group |
| PUT    | `/api/groups/:id`     | Cập nhật group |
| DELETE | `/api/groups/:id`     | Xoá group |

### ✅ Task
| Method | Endpoint             | Mô tả |
|--------|----------------------|-------|
| POST   | `/api/tasks`         | Tạo task |
| PUT    | `/api/tasks/:id`     | Cập nhật task |
| DELETE | `/api/tasks/:id`     | Xoá task |
| GET    | `/api/tasks/:id`     | Lấy chi tiết task |

### 👤 User & Auth
| Method | Endpoint             | Mô tả |
|--------|----------------------|-------|
| POST   | `/api/auth/login`    | Đăng nhập |
| POST   | `/api/auth/register` | Đăng ký |
| GET    | `/api/users/:id`     | Lấy thông tin user |

---

## 🗃️ Database Schema (gợi ý)

```sql
User(id, name, email, avatar_url, password_hash)

Board(id, name, description)

Group(id, name, board_id)

Task(id, name, group_id, status, due_date, timeline_start, timeline_end, notes)
```
