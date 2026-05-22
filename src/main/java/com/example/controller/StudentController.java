package com.example.controller;

import com.example.model.SinhVien;
import com.example.model.TotNghiep;
import com.example.repository.StudentRepository;
import com.example.util.StudentValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    // 1. Hiển thị trang Form khai báo thông tin sinh viên tốt nghiệp (Yêu cầu 2)
    @GetMapping("/student/add")
    public String showAddForm(Model model) {
        // Lấy danh sách Trường và Ngành truyền ra giao diện nạp vào ComboBox (Yêu cầu 2.2)
        model.addAttribute("listTruong", studentRepository.getAllTruong());
        model.addAttribute("listNganh", studentRepository.getAllNganh());
        return "add-student";
    }

    // 2. Xử lý lưu thông tin từ Form gửi lên
    @PostMapping("/student/save")
    public String saveStudent(@RequestParam("soCMND") String soCMND,
                              @RequestParam("hoTen") String hoTen,
                              @RequestParam("email") String email,
                              @RequestParam("soDT") String soDT,
                              @RequestParam("diaChi") String diaChi,
                              @RequestParam("maTruong") String maTruong,
                              @RequestParam("maNganh") String maNganh,
                              @RequestParam("ngayTN") String ngayTN,
                              @RequestParam("xepLoai") String xepLoai,
                              Model model) {

        // Thực hiện kiểm tra dữ liệu hợp lệ (Yêu cầu 2.3 và 2.4)
        String errorMsg = StudentValidator.validateForm(soCMND, maTruong, maNganh, ngayTN);

        if (errorMsg != null) {
            // Nếu có lỗi, giữ lại dữ liệu cũ và trả về giao diện hiển thị thông báo lỗi
            model.addAttribute("error", errorMsg);
            model.addAttribute("listTruong", studentRepository.getAllTruong());
            model.addAttribute("listNganh", studentRepository.getAllNganh());
            return "add-student";
        }

        // Đóng gói dữ liệu vào các đối tượng Model
        SinhVien sv = new SinhVien();
        sv.setSoCMND(soCMND.trim());
        sv.setHoTen(hoTen.trim());
        sv.setEmail(email.trim());
        sv.setSoDT(soDT.trim());
        sv.setDiaChi(diaChi.trim());

        TotNghiep tn = new TotNghiep();
        tn.setSoCMND(soCMND.trim());
        tn.setMaTruong(maTruong);
        tn.setMaNganh(maNganh);
        tn.setNgayTN(ngayTN.trim());
        tn.setXepLoai(xepLoai);

        // Gọi Repository để lưu vào Database (Yêu cầu 2.1)
        boolean success = studentRepository.saveKhaiBao(sv, tn);

        if (success) {
            model.addAttribute("message", "Khai báo thông tin tốt nghiệp cho sinh viên thành công!");
        } else {
            model.addAttribute("error", "Lỗi hệ thống: Có thể sinh viên đã khai báo thông tin tốt nghiệp cho Ngành và Trường này rồi!");
        }

        // Load lại danh sách ComboBox cho lần nhập tiếp theo
        model.addAttribute("listTruong", studentRepository.getAllTruong());
        model.addAttribute("listNganh", studentRepository.getAllNganh());
        return "add-student";
    }
    // 3. Hiển thị và xử lý Form Tìm kiếm 1 (Thông tin cơ bản)
    @GetMapping("/student/search-basic")
    public String searchBasicForm(@RequestParam(value = "keyword", required = false, defaultValue = "") String keyword, Model model) {
        if (!keyword.isEmpty()) {
            model.addAttribute("results", studentRepository.searchBasic(keyword));
        }
        model.addAttribute("keyword", keyword);
        return "search-basic";
    }

    // 4. Hiển thị và xử lý Form Tìm kiếm 2 (Tốt nghiệp & Việc làm)
    @GetMapping("/student/search-job")
    public String searchJobForm(@RequestParam(value = "keyword", required = false, defaultValue = "") String keyword, Model model) {
        if (!keyword.isEmpty()) {
            model.addAttribute("results", studentRepository.searchViecLam(keyword));
        }
        model.addAttribute("keyword", keyword);
        return "search-job";
    }
}