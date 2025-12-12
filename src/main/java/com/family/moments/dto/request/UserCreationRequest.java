// File: src/main/java/com/family/moments/dto/request/UserCreationRequest.java

package com.family.moments.dto.request;

import jakarta.validation.constraints.Email; // Nhớ import thư viện này
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class UserCreationRequest {

    @NotBlank(message = "Username khong duoc de trong")
    @Size(min = 5, max = 50, message = "Username phai dai tu 5 den 50 ky tu")
    // THÊM: Ngăn chặn khoảng trắng và ký tự đặc biệt
    @Pattern(regexp = "^[a-zA-Z0-9]+$",
            message = "Username chi duoc chua chu cai va chu so, khong chua khoang trang")
    private String username;

    @NotBlank(message = "Password khong duoc de trong")
    private String password;

    @NotBlank(message = "Ho ten khong duoc de trong")
    private String fullName;

    @Email(message = "Dinh dang Email khong hop le")
    private String email;
}