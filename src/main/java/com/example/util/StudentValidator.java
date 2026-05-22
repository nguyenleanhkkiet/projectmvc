package com.example.util;

import java.text.SimpleDateFormat;

public class StudentValidator {

    // Kiểm tra tính hợp lệ dữ liệu của Form Khai Báo (Yêu cầu 2.3 và 2.4)
    public static String validateForm(String soCMND, String maTruong, String maNganh, String ngayTN) {

        // 1. Kiểm tra bắt buộc nhập (Yêu cầu 2.3)
        if (soCMND == null || soCMND.trim().isEmpty()) {
            return "Số CMND bắt buộc phải nhập, không được để trống!";
        }
        if (maTruong == null || maTruong.trim().isEmpty()) {
            return "Vui lòng chọn một Trường tốt nghiệp hợp lệ!";
        }
        if (maNganh == null || maNganh.trim().isEmpty()) {
            return "Vui lòng chọn một Ngành tốt nghiệp hợp lệ!";
        }
        if (ngayTN == null || ngayTN.trim().isEmpty()) {
            return "Ngày tốt nghiệp bắt buộc phải nhập!";
        }

        // 2. Kiểm tra định dạng ngày hợp lệ YYYY-MM-DD (Yêu cầu 2.4)
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setLenient(false); // Tắt tính chất tự động làm tròn ngày sai (ví dụ 32/01)
        try {
            sdf.parse(ngayTN.trim());
        } catch (Exception e) {
            return "Ngày tốt nghiệp không đúng định dạng ngày tháng hợp lệ (Năm-Tháng-Ngày)!";
        }

        return null; // Trả về null nếu toàn bộ form hoàn toàn hợp lệ
    }
}