# Hướng Dẫn Cấu Trúc Template & View

## 📁 Cấu Trúc Thư Mục Templates

```
src/main/resources/
├── templates/
│   ├── index.html                      # Trang chính
│   ├── layout.html                     # Layout chung (không dùng trực tiếp)
│   ├── fragments/                      # Các phần component được tái sử dụng
│   │   ├── header.html                 # Thanh header
│   │   ├── tab-bar.html                # Thanh tab desktop
│   │   └── mobile-nav.html             # Navigation mobile
│   ├── movies/                         # Các view liên quan phim
│   │   ├── now-showing.html            # Phim đang chiếu
│   │   ├── coming-soon.html            # Phim sắp chiếu
│   │   └── early-screening.html        # Phim chiếu sớm
│   ├── booking/                        # Các view đặt vé
│   │   ├── booking-page.html           # Trang đặt vé chính
│   │   ├── showtime.html               # Chọn suất chiếu
│   │   ├── seat-selection.html         # Chọn ghế
│   │   └── booking-summary.html        # Tóm tắt đơn hàng
│   ├── cart/
│   │   └── cart-page.html              # Giỏ vé
│   ├── promo/
│   │   └── promo-page.html             # Khuyến mãi & Đánh giá
│   └── modals/                         # Các modal popup
│       ├── login.html                  # Đăng nhập/Đăng ký
│       ├── confirm-booking.html        # Xác nhận đặt vé
│       ├── cart.html                   # Giỏ vé (desktop)
│       ├── forgot-password.html        # Quên mật khẩu
│       └── trailer.html                # Xem trailer
└── static/
    ├── css/
    │   └── style.css                   # CSS chính (tất cả style)
    └── js/
        ├── app.js                      # JavaScript logic chính
        └── modals.js                   # JavaScript cho modals
```

## 🎯 Cách Hoạt Động

### 1. **index.html** - Trang chính
- Là file HTML chính mà người dùng truy cập
- Kéo lại các fragment (header, nav) và các module view (phim, booking, etc.)
- Chứa khai báo dữ liệu từ backend (inline JavaScript)

### 2. **Fragments** - Các phần tái sử dụng
```html
<div th:replace="fragments/header"></div>  <!-- Thay thế với header.html -->
```
- `header.html`: Logo, menu, nút đăng nhập
- `tab-bar.html`: Thanh tab (desktop)
- `mobile-nav.html`: Bottom navigation (mobile)

### 3. **Movies Module** - Quản lý view phim
- `now-showing.html`: Hero banner + Lưới phim đang chiếu
- `coming-soon.html`: Bảng phim sắp chiếu
- `early-screening.html`: Lưới phim chiếu sớm

### 4. **Booking Module** - Quy trình đặt vé
```
booking/
├── booking-page.html       (Container chính)
├── showtime.html          (Chọn ngày/suất)
├── seat-selection.html    (Chọn ghế)
└── booking-summary.html   (Tóm tắt)
```

### 5. **Cart Module** - Quản lý vé
- `cart-page.html`: Hiển thị vé trong tab mobile

### 6. **Promo Module** - Khuyến mãi
- `promo-page.html`: Banner khuyến mãi + form đánh giá

### 7. **Modals** - Popup dialog
- `login.html`: Form đăng nhập/đăng ký (tab)
- `confirm-booking.html`: Xác nhận thanh toán
- `cart.html`: Giỏ vé (desktop modal)
- `forgot-password.html`: Quên mật khẩu
- `trailer.html`: Xem trailer

## 📝 Cách Tạo Controller

### Example Controller
```java
package com.thuan.cinema.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String index(Model model) {
        // Dữ liệu phim đang chiếu
        model.addAttribute("moviesNow", MOVIES_NOW);
        
        // Dữ liệu phim sắp chiếu
        model.addAttribute("moviesSoon", MOVIES_SOON);
        
        // Dữ liệu phim chiếu sớm
        model.addAttribute("moviesEarly", MOVIES_EARLY);
        
        // Dữ liệu rạp chiếu
        model.addAttribute("cinemas", CINEMAS);
        
        // Layout ghế
        model.addAttribute("seatLayout", SEAT_LAYOUT);
        
        // Khuyến mãi
        model.addAttribute("promos", PROMOS);
        
        // Mã khuyến mãi hợp lệ
        model.addAttribute("validPromos", VALID_PROMOS);
        
        return "index";
    }
}
```

## 🔄 Luồng Dữ liệu

```
Backend (Controller)
         ↓
  Model Object
         ↓
  Thymeleaf Template
  (index.html + fragments)
         ↓
HTML Page
         ↓
JavaScript (app.js, modals.js)
         ↓
User Interaction
```

## 💾 Dữ Liệu Cần Từ Backend

```javascript
// Đoạn code trong index.html
<script th:inline="javascript">
    const MOVIES_NOW = /*[[${moviesNow}]]*/ [];
    const MOVIES_SOON = /*[[${moviesSoon}]]*/ [];
    const MOVIES_EARLY = /*[[${moviesEarly}]]*/ [];
    const CINEMAS = /*[[${cinemas}]]*/ [];
    const SEAT_LAYOUT = /*[[${seatLayout}]]*/ [];
    const PROMOS = /*[[${promos}]]*/ [];
    const VALID_PROMOS = /*[[${validPromos}]]*/ {};
</script>
```

Backend cần cung cấp các object này qua Model.

## 🎨 CSS & JavaScript

### CSS (style.css)
- Tất cả CSS được đặt trong 1 file
- Sử dụng CSS variables (:root) cho màu sắc
- Responsive design với media queries

### JavaScript (app.js + modals.js)
- `app.js`: Logic chính (render, navigation, search)
- `modals.js`: Quản lý modal, login, booking

## 📱 Responsive Design

- **Desktop** (768px+): Hiện nav, tab-bar
- **Tablet** (481-767px): Mix layout
- **Mobile** (≤480px): Bottom nav, full-width, sheet modal

## 🔗 Cách Liên Kết Fragments

```html
<!-- Thay thế toàn bộ fragment -->
<div th:replace="fragments/header"></div>

<!-- Chỉ lấy nội dung (không div wrapper) -->
<div th:replace="fragments/header :: .header-inner"></div>
```

## ✏️ Sửa Đổi Template

### Thêm màn mới:
1. Tạo file HTML mới trong thư mục thích hợp
2. Thêm tab/nút navigation
3. Thêm JavaScript logic
4. Pass dữ liệu từ controller

### Thêm modal mới:
1. Tạo file trong `modals/`
2. Thêm vào `index.html`
3. Viết JavaScript để mở/đóng

## 🚀 Deployment

1. Biên dịch: `mvn clean package`
2. JAR file chứa templates + static
3. Spring Boot tự serve Thymeleaf templates

---

**Ưu điểm cấu trúc này:**
- ✅ Dễ bảo trì (tách nhỏ template)
- ✅ Tái sử dụng (fragments)
- ✅ Dễ mở rộng (thêm view mới)
- ✅ Separation of concerns (HTML/CSS/JS riêng)
- ✅ Dễ debug (module rõ ràng)
