package com.family.moments.dto.response;

import lombok.*;

// 1. @Data: Đây là "Combo 5 trong 1".
// Khi dùng nó, Lombok tự động sinh ra:
// - @Getter (Hàm lấy dữ liệu: getToken, getUsername...)
// - @Setter (Hàm gán dữ liệu: setToken, setUsername...)
// - @ToString (Hàm in ra nội dung object thay vì địa chỉ bộ nhớ)
// - @EqualsAndHashCode (So sánh 2 object dựa trên nội dung)
// - @RequiredArgsConstructor (Constructor cho các biến final - ít dùng nếu đã dùng 2 cái dưới)
@Data

// 2. @NoArgsConstructor: Tự tạo Constructor RỖNG (Không tham số).
// Ví dụ: new LoginResponse();
// => BẮT BUỘC PHẢI CÓ khi làm việc với JPA (Database) hoặc Jackson (JSON),
// vì các thư viện này cần khởi tạo object rỗng trước khi đổ dữ liệu vào.
@NoArgsConstructor

// 3. @AllArgsConstructor: Tự tạo Constructor ĐẦY ĐỦ tham số.
// Ví dụ: new LoginResponse("token123", "admin", "MEMBER");
// => Dùng khi bạn muốn tạo nhanh object với đầy đủ dữ liệu ngay lập tức.
@AllArgsConstructor

// 4. @Builder: Cung cấp Design Pattern "Builder".
// Giúp bạn tạo object theo cách dây chuyền, dễ đọc hơn rất nhiều so với dùng Constructor.
// Thay vì: new LoginResponse("token", "user", "role") (Dễ nhầm thứ tự các chuỗi)
// Dùng: LoginResponse.builder().accessToken("token").username("user").build(); (Rõ ràng từng trường)
@Builder
public class LoginResponse {
    private String accessToken;
    private String username;
    private String role;
}