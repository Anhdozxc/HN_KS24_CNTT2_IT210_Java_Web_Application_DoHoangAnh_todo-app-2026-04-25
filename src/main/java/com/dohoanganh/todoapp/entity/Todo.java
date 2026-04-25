package com.dohoanganh.todoapp.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

// @Entity: đánh dấu class này là một bảng trong database
@Entity
public class Todo {

    // @Id: khóa chính
    // @GeneratedValue: tự động tăng id (1, 2, 3, ...)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Nội dung task - bắt buộc không được để trống
    @NotBlank(message = "Nội dung task không được để trống")
    private String content;

    // Ngày hết hạn - phải là hôm nay hoặc tương lai
    @FutureOrPresent(message = "Ngày hết hạn phải là hôm nay hoặc ngày trong tương lai")
    private LocalDate dueDate;

    // Trạng thái task: PENDING (chờ xử lý) hoặc DONE (hoàn thành)
    private String status;

    // Độ ưu tiên: LOW, MEDIUM, HIGH
    private String priority;

    // Constructor mặc định - Spring JPA yêu cầu bắt buộc
    public Todo() {}

    // ===== Getter và Setter =====

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }
}