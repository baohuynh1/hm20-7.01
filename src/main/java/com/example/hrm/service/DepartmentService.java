package com.example.hrm.service;

import com.example.hrm.dto.DepartmentDTO;
import com.example.hrm.model.Department;
import com.example.hrm.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    @Autowired
    public DepartmentService(DepartmentRepository departmentRepository) {
        this.departmentRepository = departmentRepository;
    }

    /**
     * Tạo mới Department. Dữ liệu đầu vào (req) đã được đảm bảo hợp lệ
     * TRƯỚC KHI vào tới đây, nhờ @Valid được kích hoạt ở tầng Controller.
     */
    public Department createDepartment(DepartmentDTO req) {
        Department department = new Department(req.getName(), req.getDescription());
        return departmentRepository.save(department);
    }
}
