# BƯỚC 1: Chọn nền móng (Cần Java để chạy code Java)
# "openjdk:17-jdk-slim" là một cái Image có sẵn Java 17, rất nhẹ.
FROM eclipse-temurin:17-jdk

# BƯỚC 2: Tạo một thư mục làm việc bên trong cái thùng Container
# Giống như việc bạn tạo folder "MyGame" trong ổ C
WORKDIR /app

# BƯỚC 3: Copy file .jar từ máy thật vào trong thùng
# COPY [nguồn_ở_máy_thật] [đích_trong_container]
# target/*.jar nghĩa là lấy file jar trong thư mục target (sau khi mvn package)
# app.jar là tên mới của nó khi vào trong thùng
COPY target/*.jar app.jar

# BƯỚC 4: Ấn nút Start
# Khi thùng được mở, chạy ngay lệnh này
ENTRYPOINT ["java", "-jar", "app.jar"]