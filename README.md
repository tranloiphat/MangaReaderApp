# 📖 MangaReaderApp

> Ứng dụng đọc truyện tranh trực tuyến theo thời gian thực, viết bằng **Java** trên nền tảng **Android SDK**.  
> Dữ liệu được quản lý và lưu trữ linh hoạt bằng dịch vụ đám mây **Firebase** (Auth, Realtime Database, Storage). Hỗ trợ cơ chế phân quyền tài khoản (User & Admin) cùng hệ thống Admin Dashboard quản lý nội dung chuyên nghiệp.

![Android](https://img.shields.io/badge/Platform-Android-3DDC84?logo=android)
![Java](https://img.shields.io/badge/Language-Java_8-007396?logo=java)
![Firebase](https://img.shields.io/badge/Database-Firebase-FFCA28?logo=firebase)
![License](https://img.shields.io/badge/License-MIT-green)

---

## 📋 Mục lục

1. [Giới thiệu](#1-giới-thiệu)
2. [Tính năng thực tế của ứng dụng](#2-tính-năng-thực-tế-của-ứng-dụng)
3. [Công nghệ sử dụng](#3-công-nghệ-sử-dụng)
4. [Cấu trúc thư mục](#4-cấu-trúc-thư-mục)
5. [Quy trình hoạt động cốt lõi](#5-quy-trình-hoạt-động-cốt-lõi)
6. [Hướng dẫn cài đặt và chạy](#6-hướng-dẫn-cài-đặt-và-chạy)
7. [Tài liệu tham khảo](#7-tài-liệu-tham-khảo)

---

## 1. Giới thiệu

**MangaReaderApp** là ứng dụng Android dành riêng cho cộng đồng yêu thích truyện tranh (Manga). Ứng dụng tích hợp công nghệ lưu trữ đám mây hiện đại của Firebase nhằm giúp cập nhật nhanh chóng các đầu truyện và chương truyện mới mà không cần cài đặt lại app.

**Vấn đề app giải quyết:**
- Trải nghiệm đọc truyện trực tuyến mượt mà, hỗ trợ thao tác lật trang giống như đọc sách thật và thu phóng hình ảnh sắc nét.
- Phân quyền tài khoản rõ rệt: Người dùng bình thường chỉ xem và tương tác, trong khi Quản trị viên (Admin) được cung cấp công cụ thêm/sửa/xoá nội dung truyện trực tiếp từ giao diện của app.
- Tăng tính tương tác xã hội bằng cách cho phép người đọc yêu thích truyện, bình luận và đánh giá số sao thời gian thực.

---

## 2. Tính năng thực tế của ứng dụng

Dựa trên mã nguồn đã triển khai, ứng dụng có các chức năng hoạt động hoàn chỉnh sau:

- ✅ **Đăng nhập & Đăng ký**: Hỗ trợ đăng nhập bằng tài khoản Email/Password cá nhân và đăng nhập nhanh bằng tài khoản Google.
- ✅ **Tìm kiếm & Lọc**: Tìm kiếm truyện nhanh theo tên truyện và lọc truyện tranh trực quan theo các danh mục/thể loại.
- ✅ **Đọc truyện tương tác**:
  - Tải ảnh trang truyện tốc độ cao bằng thư viện Glide.
  - Hỗ trợ cử chỉ thu phóng đa điểm (Zoom/Pan) bằng PhotoView.
  - Hiệu ứng lật trang 3D sinh động bằng EasyFlipView.
- ✅ **Đánh giá & Bình luận**: Cho phép người đọc đánh giá số sao (Rating) và gửi bình luận (Comment) thảo luận dưới mỗi truyện tranh. Dữ liệu được đồng bộ hóa ngay lập tức.
- ✅ **Yêu thích truyện**: Lưu giữ các bộ truyện yêu thích của từng tài khoản vào cơ sở dữ liệu để dễ dàng theo dõi lại.
- ✅ **Trang Quản trị Admin Dashboard**:
  - Quản lý Thể loại: CRUD (Thêm, sửa, xoá) các danh mục truyện tranh.
  - Quản lý Truyện: Thêm truyện mới, tải lên ảnh bìa (Cover Image) trực tiếp lên Firebase Storage, chỉnh sửa mô tả và xoá truyện.
  - Quản lý Chương: Đăng tải thêm chương mới (Chapter) và đẩy tệp ảnh các trang truyện lên lưu trữ đám mây.

---

## 3. Công nghệ sử dụng

| Công nghệ / Thư viện | Phiên bản | Vai trò |
|-----------------------|-----------|---------|
| **Java 8** | built-in | Ngôn ngữ lập trình chính xử lý logic nghiệp vụ của ứng dụng Android. |
| **Firebase Auth** | 28.4.2 (BOM) | Xác thực tài khoản người dùng, hỗ trợ login bằng Email và Google Play Services. |
| **Firebase Realtime DB** | 28.4.2 (BOM) | Cơ sở dữ liệu NoSQL đám mây lưu trữ thông tin truyện, thể loại, lượt bình luận, đánh giá. |
| **Firebase Storage** | 28.4.2 (BOM) | Kho lưu trữ đám mây chứa các tệp hình ảnh bìa truyện và các trang truyện tranh dạng quét. |
| **Glide** | 4.12.0 | Tối ưu hóa hiệu năng hiển thị ảnh, tự động nén bộ nhớ đệm tránh tràn RAM khi tải ảnh dung lượng lớn. |
| **EasyFlipView** | 3.0.3 | Tạo hiệu ứng lật trang sách (flip animation) 3D chân thực khi đọc truyện. |
| **PhotoView** | 2.1.3 | Cung cấp cử chỉ thu phóng (Pinch-to-zoom) mượt mà cho các trang truyện. |
| **SpotsDialog & SpinKit**| — | Giao diện hiển thị trạng thái chờ (loading) sinh động trong lúc gọi dữ liệu từ Firebase. |

---

## 4. Cấu trúc thư mục

```
app/src/main/
├── java/com/tranloiphat/mangareaderapp/
│   ├── adapters/     # Bộ điều hợp hiển thị dữ liệu danh sách truyện, chương và bình luận (RecyclerView)
│   ├── models/       # Các lớp thực thể dữ liệu (User, Manga, Category, Chapter, Comment)
│   ├── views/        # Các Activity và Fragment xử lý hiển thị màn hình giao diện
│   └── utils/        # Lớp tiện ích định dạng ngày tháng, kiểm tra định dạng và cấu hình chung
└── res/
    ├── layout/       # Tệp thiết kế giao diện bằng XML (UI layouts)
    └── drawable/     # Vector icons, hình ảnh tĩnh và tài nguyên thiết kế đồ hoạ
```

---

## 5. Quy trình hoạt động cốt lõi

### Xác thực và Phân quyền người dùng
1. Khi người dùng đăng nhập thành công qua Firebase Auth, ứng dụng sẽ truy vấn cơ sở dữ liệu `Firebase Realtime Database` tại nhánh `Users/{userId}` để đọc thông tin tài khoản.
2. Kiểm tra trường `userType`:
   - Nếu `userType` là `admin`: Chuyển hướng người dùng sang giao diện Dashboard quản lý (có nút CRUD truyện/thể loại).
   - Nếu `userType` là `user`: Chuyển hướng sang màn hình trang chủ chính của người đọc truyện thông thường.

### Luồng xử lý hình ảnh và dữ liệu đọc truyện
- Do truyện tranh bao gồm rất nhiều trang ảnh chất lượng cao dễ gây chậm máy, ứng dụng không lưu ảnh trực tiếp trong máy.
- Các URL ảnh được lưu trong Realtime Database và liên kết với file ảnh gốc trên Firebase Storage.
- Khi người dùng lật sang một trang mới, thư viện **Glide** sẽ tải không đồng bộ (asynchronous loading) bức ảnh đó về và hiển thị trên **PhotoView** đặt trong **EasyFlipView**. Cơ chế này giúp thiết bị giữ mức sử dụng RAM thấp và tăng độ mượt mà khi đọc.

---

## 6. Hướng dẫn cài đặt và chạy

### 6.1. Yêu cầu thiết bị
- Android Studio bản Electric Eel hoặc mới hơn.
- Thiết bị Android thật (đã bật tùy chọn Gỡ lỗi USB) hoặc máy ảo Emulator chạy Android API 21 (Lollipop 5.0) trở lên.

### 6.2. Cấu hình Firebase
Vì tệp cấu hình chứa API Key bảo mật cá nhân nên không được tải lên Git:
1. Đăng nhập vào [Firebase Console](https://console.firebase.google.com/).
2. Tạo dự án mới tên là `MangaReaderApp`.
3. Đăng ký ứng dụng Android với package name: `com.tranloiphat.mangareaderapp`.
4. Tải tệp cấu hình `google-services.json` xuống.
5. Sao chép tệp đó vào thư mục `app/` của ứng dụng:
   ```
   MangaReaderApp/
   └── app/
       └── google-services.json
   ```
6. Bật các dịch vụ: **Authentication** (bật Email/Password và Google provider), **Realtime Database** (ở chế độ kiểm thử hoặc phân quyền hợp lệ), và **Storage**.

### 6.3. Tải về và khởi động dự án
Chạy các dòng lệnh sau ở Terminal của bạn:

```bash
git clone https://github.com/tranloiphat/MangaReaderApp.git
cd MangaReaderApp
```

Mở thư mục dự án này bằng Android Studio, chờ ứng dụng đồng bộ hoá Gradle thành công, cắm thiết bị Android và nhấn nút **Run** (phím tắt `Shift + F10`) để chạy dự án.

---

## 7. Tài liệu tham khảo

| Tài liệu tham khảo | Đường dẫn liên kết |
|--------------------|-------------------|
| Tài liệu hướng dẫn Firebase | [Firebase Documentation](https://firebase.google.com/docs) |
| Trang tài liệu lập trình Android | [Android Developers](https://developer.android.com/) |
| Thư viện EasyFlipView | [EasyFlipView GitHub](https://github.com/wajahatkarim3/EasyFlipView) |

---
*Phát triển bởi [Trần Lợi Phát](https://github.com/tranloiphat)*
