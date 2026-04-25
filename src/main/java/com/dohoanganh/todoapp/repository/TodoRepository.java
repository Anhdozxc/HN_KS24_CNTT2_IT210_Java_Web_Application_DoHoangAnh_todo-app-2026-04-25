package com.dohoanganh.todoapp.repository;

import com.dohoanganh.todoapp.entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

// Kế thừa JpaRepository<Entity, KiểuKhóaChính>
// Spring Data JPA tự tạo sẵn các hàm: findAll(), save(), deleteById(), ...
public interface TodoRepository extends JpaRepository<Todo, Long> {
}