# Phân Tích Kích Bân Lôi (Scenario Analysis)
## Hê Thông Quan Ly Bac Si

### Kích Bân 1: Sai Vôi Tri Dat File Anh Giao Diên Không Hiên Thi

**Mô tâ tình huông:**
- Phát triên viên dat file avatar cua bac si ngoài thu muc `src/main/resources/static/images/`
- Hoac dat sai duong dan trong form (ví d: `/images/doctor1.jpg` thay vì `/med-manager/images/doctor1.jpg`)
- Khi hiên thi danh sách bac si, anh không xuât hiên, chi hiên icon anh hông hoac anh mac dinh

**Nguyên nhân:**
- Spring Boot chi phuc vu các file static trong thu muc `src/main/resources/static/`
- Duong dan trong HTML phãi bao gôm context path (`/med-manager`)
- Trình duyet không tìm duoc file anh do sai duong dan tuyêt dôi

**Hâu qu:**
- Giao diên không chuyên nghiêp
- User không nhin duoc anh dai diên cua bac si
-  Gian lân trong truy câp thông tin

**Cách khâc phuc:**
1. Dat tat ca file anh trong `src/main/resources/static/images/`
2. Sû dung duong dan dúng trong form: `/images/doctor1.jpg`
3. Trong HTML, Spring Boot se tu dông thêm context path

---

### Kích Bân 2: Sai Câu Hình Port Dên Xung Dôt Ung Dung

**Mô tâ tình huông:**
- Quên câp nhât `server.port=8081` trong `application.properties`
- Hoac port 8081 dã duoc sú dung bôi ung dung khác
- Khi chay ung dung, Spring Boot báo lôi: "Port 8080 is already in use"
- Ung dung không thê khôi dôi

**Nguyên nhân:**
- Spring Boot mac dính sú dung port 8080
- Nhiêu ung dùng Spring Boot chay cùng lúc trên cùng máy
- Quên câp nhât file câu hình theo yêu câu dê bài

**Hâu qu:**
- Ung dung không thê khôi dôi
- Không thê kiêm tra chúc nang
- Thôi gian phat triên bi gian trî

**Cách khâc phuc:**
1. Kiêm tra port nào dang duoc sú dung: `netstat -ano | findstr :8080`
2. Thay dôi port trong `application.properties`: `server.port=8081`
3. Hoac dông các ung dung khác dang sú dung port 8080

---

### Kích Bân 3: Quên Thêm Dependency trong build.gradle

**Mô tâ tình huông:**
- Quên thêm `spring-boot-starter-web` trong `build.gradle`
- Hoac sai tên dependency (ví d: `spring-boot-starter-webmvc`)
- Khi chay, ung dung báo lôi không tìm duoc các annotation `@Controller`, `@RestController`
- Hoac không thê sú dung Thymeleaf template

**Nguyên nhân:**
- Gradle không tai các library câu thiet
- Spring Boot không nhãn diên các annotation MVC
- Template engine không duoc câu hình dúng

**Hâu qu:**
- Compile error khi build project
- Runtime error khi chay ung dung
- Các controller không hoat dông

**Cách khâc phuc:**
1. Kiêm tra `build.gradle` có dúng dependencies:
   ```gradle
   implementation 'org.springframework.boot:spring-boot-starter-web'
   implementation 'org.springframework.boot:spring-boot-starter-thymeleaf'
   ```
2. Chay lênh `./gradlew build` dê kiêm tra lôi
3. Refresh project trong IDE sau khi câp nhât dependencies

---

### Kích Bân 4: Sai Context Path Dên 404 Error

**Mô tâ tình huông:**
- Quên câp nhât `server.servlet.context-path=/med-manager`
- User truy câp `http://localhost:8081/med-manager/doctors` nhân 404 error
- Hoac truy câp `http://localhost:8081/doctors` không hoat dông

**Nguyên nhân:**
- Spring Boot mac dính không có context path
- URL trong HTML không dông bôi vôi câu hình
- Link không dúng khi navigate giua các trang

**Hâu qu:**
- User không truy câp duoc ung dung
- Các link trong giao diên không hoat dông
- Testing không thành công

**Cách khâc phuc:**
1. Thêm vào `application.properties`: `server.servlet.context-path=/med-manager`
2. Sû dung `@{/med-manager/doctors}` trong Thymeleaf
3. Kiêm tra tat ca URL trong HTML có context path dúng

---
