package com.example.util;

import java.util.ArrayList;
import java.util.List;

public class CandidateValidator {

    public static List<String> validateRow(String[] fields, int lineNum) {
        List<String> errors = new ArrayList<>();

        if (fields == null || fields.length < 17) {
            errors.add("Dòng " + lineNum + ": Dữ liệu không đủ 17 trường quy định.");
            return errors;
        }

        String type = fields[0].trim();
        String birthDate = fields[2].trim();
        String phone = fields[5].trim();
        String email = fields[6].trim();

        // 1. Kiểm tra ngày sinh YYYY/MM/DD
        if (!birthDate.matches("\\d{4}/\\d{2}/\\d{2}")) {
            errors.add("Dòng " + lineNum + ": Ngày sinh " + birthDate + " không đúng định dạng YYYY/MM/DD.");
        }

        // 2. Kiểm tra số điện thoại (Tối thiểu 7 chữ số)
        if (!phone.replaceAll("\\D", "").matches("\\d{7,}")) {
            errors.add("Dòng " + lineNum + ": Số điện thoại " + phone + " phải có tối thiểu 7 chữ số tự nhiên.");
        }

        // 3. Kiểm tra Email (1 ký tự @ và ít nhất 1 dấu chấm)
        if (!email.contains("@") || email.indexOf("@") != email.lastIndexOf("@") || !email.contains(".")) {
            errors.add("Dòng " + lineNum + ": Email " + email + " không hợp lệ (phải chứa duy nhất 1 ký tự @ và có dấu chấm).");
        }

        // 4. Kiểm tra logic loại trừ dữ liệu thừa
        if ("1".equals(type)) {
            String expYearStr = fields[7].trim();
            try {
                double exp = Double.parseDouble(expYearStr);
                if (exp <= 0 || exp >= 100) {
                    errors.add("Dòng " + lineNum + ": Số năm kinh nghiệm phải > 0 và < 100.");
                }
            } catch (NumberFormatException e) {
                errors.add("Dòng " + lineNum + ": Số năm kinh nghiệm không phải là số thập phân hợp lệ.");
            }
            // Thừa thông tin Fresher & Intern
            for (int i = 10; i < 17; i++) {
                if (!"None".equalsIgnoreCase(fields[i].trim())) {
                    errors.add("Dòng " + lineNum + ": Ứng viên kinh nghiệm không được chứa dữ liệu thừa của Fresher/Intern.");
                    break;
                }
            }
        }
        else if ("2".equals(type)) {
            // Thừa thông tin Experience
            if (!"None".equalsIgnoreCase(fields[7]) || !"None".equalsIgnoreCase(fields[8]) || !"None".equalsIgnoreCase(fields[9])) {
                errors.add("Dòng " + lineNum + ": Ứng viên Fresher không được chứa dữ liệu thừa của Experience.");
            }
            // Thừa thông tin Intern
            for (int i = 13; i < 17; i++) {
                if (!"None".equalsIgnoreCase(fields[i].trim())) {
                    errors.add("Dòng " + lineNum + ": Ứng viên Fresher không được chứa dữ liệu thừa của Intern.");
                    break;
                }
            }
        }
        else if ("3".equals(type)) {
            // Thừa thông tin Experience & Fresher
            for (int i = 7; i <= 12; i++) {
                if (!"None".equalsIgnoreCase(fields[i].trim())) {
                    errors.add("Dòng " + lineNum + ": Sinh viên thực tập không được chứa dữ liệu thừa của Experience/Fresher.");
                    break;
                }
            }
        } else {
            errors.add("Dòng " + lineNum + ": Loại ứng viên '" + type + "' không hợp lệ (Chỉ chấp nhận 1, 2, 3).");
        }

        return errors;
    }
}