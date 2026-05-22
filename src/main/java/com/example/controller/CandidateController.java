package com.example.controller;

import com.example.model.*;
import com.example.repository.CandidateRepository;
import com.example.util.CandidateValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Controller
public class CandidateController {

    @Autowired
    private CandidateRepository candidateRepository;

    // Đường dẫn hiển thị giao diện nạp file (Yêu cầu 1)
    @GetMapping("/candidate/upload")
    public String showUploadPage() {
        return "upload-candidate";
    }

    // Đường dẫn xử lý khi người dùng ấn nút "Xử lý hệ thống"
    @PostMapping("/candidate/process")
    public String processUploadFile(@RequestParam("file") MultipartFile file, Model model) {
        if (file.isEmpty()) {
            model.addAttribute("message", "Vui lòng chọn file dữ liệu đầu vào (input.txt)!");
            return "upload-candidate";
        }

        List<String> allErrors = new ArrayList<>();
        int successCount = 0;
        int lineNum = 0;

        try (BufferedReader br = new BufferedReader(new InputStreamReader(file.getInputStream(), StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                lineNum++;
                if (line.trim().isEmpty()) continue; // Bỏ qua dòng trống

                // Cặp dấu phẩy và space (, ) phân cách các trường theo đề bài
                String[] fields = line.split(", ");

                // 1. Kiểm tra tính hợp lệ của dòng (Yêu cầu 3)
                List<String> rowErrors = CandidateValidator.validateRow(fields, lineNum);

                if (!rowErrors.isEmpty()) {
                    // Nếu dòng có lỗi, gom lỗi lại để hiển thị (Yêu cầu 4)
                    allErrors.addAll(rowErrors);
                } else {
                    // 2. Dòng hợp lệ -> Tiến hành phân loại để nạp vào DB tương ứng (Yêu cầu 3)
                    String type = fields[0].trim();

                    // Tạo đối tượng cơ sở (Thông tin chung)
                    Candidate base = new Candidate();
                    base.setFullName(fields[1].trim());
                    base.setBirthDate(fields[2].trim());
                    base.setAddress(fields[3].trim());
                    base.setHomeTown(fields[4].trim());
                    base.setPhone(fields[5].trim());
                    base.setEmail(fields[6].trim());

                    boolean isSaved = false;
                    if ("1".equals(type)) {
                        ExperienceCandidate exp = new ExperienceCandidate();
                        exp.setBaseCandidate(base);
                        exp.setExpInYear(Double.parseDouble(fields[7].trim()));
                        exp.setProSkill(fields[8].trim());
                        exp.setLastHighestVocation(fields[9].trim());
                        isSaved = candidateRepository.saveExperience(exp);
                    }
                    else if ("2".equals(type)) {
                        FresherCandidate fresher = new FresherCandidate();
                        fresher.setBaseCandidate(base);
                        fresher.setGraduationDate(fields[10].trim());
                        fresher.setGraduationRank(fields[11].trim());
                        fresher.setEducation(fields[12].trim());
                        isSaved = candidateRepository.saveFresher(fresher);
                    }
                    else if ("3".equals(type)) {
                        InternCandidate intern = new InternCandidate();
                        intern.setBaseCandidate(base);
                        intern.setMajor(fields[13].trim());
                        intern.setSemester(Integer.parseInt(fields[14].trim()));
                        intern.setUniversityName(fields[15].trim());
                        intern.setExpectedGraduationDate(fields[16].trim());
                        isSaved = candidateRepository.saveIntern(intern);
                    }

                    if (isSaved) {
                        successCount++;
                    } else {
                        allErrors.add("Dòng " + lineNum + ": Lỗi hệ thống không thể chèn dữ liệu vào cơ sở dữ liệu.");
                    }
                }
            }

            // Gửi dữ liệu thống kê ra màn hình kết quả
            model.addAttribute("successCount", successCount);
            model.addAttribute("totalLines", lineNum);
            model.addAttribute("errors", allErrors);

        } catch (Exception e) {
            allErrors.add("Đã xảy ra lỗi hệ thống khi đọc dữ liệu file: " + e.getMessage());
            model.addAttribute("errors", allErrors);
        }

        return "result-candidate";
    }
}