package com.example.hrm.model;

import jakarta.persistence.*;

/**
 * Entity ánh xạ tới bảng "departments" trong PostgreSQL.
 */
@Entity
@Table(name = "departments")
public class Department {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String name;

    @Column(length = 100)
    private String description;

    public Department() {
        // Constructor rỗng bắt buộc cho JPA
    }

    public Department(String name, String description) {
        this.name = name;
        this.description = description;
    }

    // ===== Getter & Setter =====

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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
