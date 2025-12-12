package com.family.moments.config;

import com.family.moments.service.JwtService;
import com.family.moments.service.UserDetailsServiceImpl;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;
    private final UserDetailsServiceImpl userDetailsService;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        // 1. Lấy token từ header "Authorization"
        final String authHeader = request.getHeader("Authorization");
        final String jwt;
        final String username;

        // Kiểm tra xem header có hợp lệ không (phải bắt đầu bằng "Bearer ")
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response); // Không có token -> Cho đi tiếp (để Security chặn sau)
            return;
        }

        // 2. Cắt bỏ chữ "Bearer " để lấy token trần
        jwt = authHeader.substring(7);

        System.out.println("3. Token cắt ra được: " + jwt);
        // 3. Trích xuất username từ token
        username = jwtService.extractUsername(jwt);

        // 4. Nếu lấy được username VÀ người này chưa được xác thực (SecurityContext rỗng)
        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {

            // Lấy thông tin user từ DB lên
            UserDetails userDetails = this.userDetailsService.loadUserByUsername(username);

            // Kiểm tra token có khớp với user này không
            if (jwtService.isTokenValid(jwt, userDetails)) {

                // --- QUAN TRỌNG: TẠO THẺ THÔNG HÀNH (Authentication) ---
                UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                        userDetails,
                        null,
                        userDetails.getAuthorities()
                );

                authToken.setDetails(
                        new WebAuthenticationDetailsSource().buildDetails(request)
                );

                // Đóng dấu vào hệ thống: "Người này đã đăng nhập hợp lệ!"
                SecurityContextHolder.getContext().setAuthentication(authToken);
            }
        }

        // Cho phép request đi tiếp đến các filter sau
        filterChain.doFilter(request, response);
    }
}