package com.family.moments.service;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Service
public class JwtService {

    // 1. KHÓA BÍ MẬT (SECRET KEY)
    // Đây là "con dấu" riêng của server. Chỉ server mới có cái này để ký tên lên Token.
    // Nếu kẻ xấu biết chuỗi này, họ có thể giả mạo Token.
    // (Trong dự án thật, chuỗi này nên để trong application.properties)
    public static final String SECRET = "5367566B59703373367639792F423F4528482B4D6251655468576D5A71347437";

    // ========================================================================
    // PHẦN 1: TẠO TOKEN (GENERATE)
    // ========================================================================

    // Hàm gọi nhanh: Chỉ cần đưa username, tự động tạo token mặc định
    public String generateToken(String username) {
        return generateToken(new HashMap<>(), username);
    }

    // Hàm gọi nâng cao: Cho phép nhét thêm dữ liệu (claims) như role, email...
    public String generateToken(Map<String, Object> extraClaims, String username) {
        return Jwts.builder()
                .setClaims(extraClaims) // Nhét dữ liệu phụ (Map)
                .setSubject(username)   // Nhét username vào (quan trọng nhất)

                .setIssuedAt(new Date(System.currentTimeMillis())) // Ngày cấp: Ngay bây giờ
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 24)) // Hết hạn sau: 24 giờ (tính bằng mili giây)

                .signWith(getSignKey(), SignatureAlgorithm.HS256) // Ký tên bằng thuật toán HS256 và Khóa bí mật
                .compact(); // Nén lại thành chuỗi String
    }

    // ========================================================================
    // PHẦN 2: XÁC THỰC TOKEN (VALIDATE)
    // ========================================================================

    // Kiểm tra xem Token có hợp lệ với User này không?
    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username = extractUsername(token); // Lấy tên trong token ra

        // Token hợp lệ khi:
        // 1. Tên trong token trùng với tên của User trong Database
        // 2. Token chưa hết hạn
        return (username.equals(userDetails.getUsername())) && !isTokenExpired(token);
    }

    // Kiểm tra token đã hết hạn chưa
    private boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    // ========================================================================
    // PHẦN 3: TRÍCH XUẤT DỮ LIỆU (EXTRACT)
    // ========================================================================

    // Lấy Username từ trong Token
    public String extractUsername(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    // Lấy ngày hết hạn từ trong Token
    private Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    // Hàm tổng quát để lấy bất kỳ thông tin nào (Generic)
    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    // Hàm cốt lõi: Giải mã toàn bộ Token để lấy nội dung (Claims)
    private Claims extractAllClaims(String token) {
        return Jwts.parserBuilder()
                .setSigningKey(getSignKey()) // Đưa khóa bí mật vào để giải mã
                .build()
                .parseClaimsJws(token) // Nếu token bị giả mạo hoặc hết hạn, dòng này sẽ ném lỗi ngay
                .getBody();
    }

    // ========================================================================
    // PHẦN 4: TIỆN ÍCH (UTILS)
    // ========================================================================

    // Chuyển đổi chuỗi SECRET (String) thành đối tượng Key chuẩn mã hóa
    // Sửa hàm này:
    private Key getSignKey() {
        // CÁCH CŨ (Gây lỗi):
        // byte[] keyBytes = Decoders.BASE64.decode(SECRET);

        // CÁCH MỚI (Fix lỗi): Lấy trực tiếp byte từ chuỗi String
        byte[] keyBytes = SECRET.getBytes();

        return Keys.hmacShaKeyFor(keyBytes);
    }
}