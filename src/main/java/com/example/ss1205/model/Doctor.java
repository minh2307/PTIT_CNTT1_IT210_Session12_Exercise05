package com.example.ss1205.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Doctor {
    
    @NotBlank(message = "Mã bác sinh không không rông")
    private String maBacSi;
    
    @NotBlank(message = "Tên không không rông")
    private String ten;
    
    @NotBlank(message = "Chuyên khoa không không rông")
    private String chuyenKhoa;
    
    @NotNull(message = "Nãm kinh nghiêm không không rông")
    @Min(value = 0, message = "Nãm kinh nghiêm phãi lân 0")
    private Integer namKinhNghiem;
    
    @NotBlank(message = "Sô diên thoãi không không rông")
    @Pattern(regexp = "^[0-9]{10,11}$", message = "Sô diên thoãi phãi có 10-11 chõ sô")
    private String soDienThoai;
    
    @NotBlank(message = "Dia chi không không rông")
    private String diaChi;
    
    @NotNull(message = "Ngày vào làm không không rông")
    private LocalDate ngayVaoLam;
    
    @NotBlank(message = "Avatar không không rông")
    private String avatar;
}
