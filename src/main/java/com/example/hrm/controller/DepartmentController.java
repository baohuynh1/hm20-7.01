package com.example.hrm.controller;

import com.example.hrm.dto.DepartmentDTO;
import com.example.hrm.model.Department;
import com.example.hrm.service.DepartmentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/departments")
public class DepartmentController {

    private final DepartmentService departmentService;

    @Autowired
    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    /**
     * POST /api/v1/departments
     *
     * @RequestBody: nhận dữ liệu JSON từ Body (Content-Type: application/json)
     * @Valid: kích hoạt @NotBlank + @Size đã khai báo trên DepartmentDTO.
     *
     * Không khai báo BindingResult -> nếu validate thất bại, Spring tự ném
     * MethodArgumentNotValidException. Vì project này chưa có GlobalExceptionHandler
     * riêng, Spring sẽ trả về response lỗi 400 theo định dạng mặc định.
     */
    @PostMapping
    public ResponseEntity<Department> createDepartment(@Valid @RequestBody DepartmentDTO req) {
        Department created = departmentService.createDepartment(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }
}
