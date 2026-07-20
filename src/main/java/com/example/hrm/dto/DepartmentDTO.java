package com.example.hrm.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO dùng làm @RequestBody cho API POST /api/v1/departments.
 *
 * - name: bắt buộc, không rỗng, chỉ toàn khoảng trắng -> @NotBlank
 *         độ dài 5-50 ký tự -> @Size(min=5, max=50)
 * - description: KHÔNG bắt buộc (không có @NotBlank/@NotNull),
 *                tối đa 100 ký tự -> @Size(max=100)
 *                (Bean Validation coi null là hợp lệ với @Size trừ khi có null,
 *                nên description có thể bỏ trống mà không vi phạm)
 */
public class DepartmentDTO {

    @NotBlank(message = "Tên phòng ban không được để trống")
    @Size(min = 5, max = 50, message = "Tên phòng ban phải từ {min} đến {max} ký tự")
    private String name;

    @Size(max = 100, message = "Mô tả không được vượt quá {max} ký tự")
    private String description;

    public DepartmentDTO() {
    }

    public DepartmentDTO(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
