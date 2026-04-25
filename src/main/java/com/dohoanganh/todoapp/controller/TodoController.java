package com.dohoanganh.todoapp.controller;

import com.dohoanganh.todoapp.entity.Todo;
import com.dohoanganh.todoapp.repository.TodoRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

// @Controller: đánh dấu class này xử lý các HTTP request và trả về tên View (Thymeleaf)
@Controller
public class TodoController {

    // Spring tự inject (tiêm) đối tượng TodoRepository vào đây
    private final TodoRepository todoRepository;

    // Constructor injection - cách inject chuẩn nhất
    public TodoController(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }
    //  READ: Hiển thị danh sách task + form thêm mới
    // Xử lý GET request tới URL "/"
    @GetMapping("/")
    public String showList(Model model) {
        // Lấy toàn bộ danh sách task từ database
        List<Todo> todos = todoRepository.findAll();

        // Đưa danh sách vào Model để Thymeleaf render ra view
        model.addAttribute("todos", todos);

        // Tạo đối tượng Todo rỗng để binding với form thêm mới
        // Thymeleaf dùng object này qua th:object="${newTodo}"
        model.addAttribute("newTodo", new Todo());

        // Trả về tên file template: templates/index.html
        return "index";
    }

    //  CREATE: Xử lý submit form thêm task mới
    // Xử lý POST request từ form gửi lên URL "/add"
    @PostMapping("/add")
    public String addTodo(
            // @Valid: kích hoạt Bean Validation kiểm tra @NotBlank, @FutureOrPresent
            // @ModelAttribute: binding dữ liệu từ form vào đối tượng Todo
            @Valid @ModelAttribute("newTodo") Todo todo,

            // BindingResult phải đứng NGAY SAU @Valid - nếu đặt sai vị trí sẽ lỗi 400
            // Chứa thông tin lỗi validation nếu có
            BindingResult bindingResult,

            Model model) {

        // Nếu có lỗi validation (vd: content trống, ngày quá khứ)
        if (bindingResult.hasErrors()) {
            // Lấy lại danh sách để vẫn hiển thị bảng phía dưới form
            model.addAttribute("todos", todoRepository.findAll());

            // Trả về lại form (không redirect) để Thymeleaf hiển thị lỗi th:errors
            return "index";
        }

        // Gán giá trị mặc định nếu chưa chọn status và priority
        if (todo.getStatus() == null || todo.getStatus().isEmpty()) {
            todo.setStatus("PENDING"); // Mặc định: chờ xử lý
        }
        if (todo.getPriority() == null || todo.getPriority().isEmpty()) {
            todo.setPriority("MEDIUM"); // Mặc định: ưu tiên trung bình
        }

        // Lưu task mới vào database
        todoRepository.save(todo);

        // Redirect về trang danh sách (luồng PRG: Post/Redirect/Get)
        // Tránh submit lại khi người dùng nhấn F5
        return "redirect:/";
    }
}