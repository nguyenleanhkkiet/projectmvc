package com.example.repository;

import com.example.model.Nganh;
import com.example.model.SinhVien;
import com.example.model.TotNghiep;
import com.example.model.Truong;
import com.example.util.DBConnectionSV;
import org.springframework.stereotype.Repository;
import com.example.util.DBConnectionSV;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository {

    // 1. Lấy danh sách toàn bộ Trường học để đổ vào ComboBox (Yêu cầu 2.2)
    public List<Truong> getAllTruong() {
        List<Truong> list = new ArrayList<>();
        String sql = "SELECT * FROM TRUONG";
        try (Connection conn = DBConnectionSV.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Truong(
                        rs.getString("MaTruong"),
                        rs.getString("TenTruong"),
                        rs.getString("DiaChi")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 2. Lấy danh sách toàn bộ Ngành học để đổ vào ComboBox (Yêu cầu 2.2)
    public List<Nganh> getAllNganh() {
        List<Nganh> list = new ArrayList<>();
        String sql = "SELECT * FROM NGHANH";
        try (Connection conn = DBConnectionSV.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Nganh(
                        rs.getString("MaNganh"),
                        rs.getString("TenNganh")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 3. Thực hiện lưu thông tin đồng thời vào 2 bảng SINHVIEN và TOT_NGHIEP (Yêu cầu 2.1)
    public boolean saveKhaiBao(SinhVien sv, TotNghiep tn) {
        Connection conn = null;
        PreparedStatement psSV = null;
        PreparedStatement psTN = null;
        try {
            conn = DBConnectionSV.getConnection();
            // Bật Transaction để đảm bảo an toàn: lỗi 1 bảng là hủy toàn bộ
            conn.setAutoCommit(false);

            // Chèn vào bảng SINHVIEN trước (Nếu trùng SoCMND thì cập nhật lại thông tin mới)
            String sqlSV = "INSERT INTO SINHVIEN (SoCMND, HoTen, Email, SoDT, DiaChi) VALUES (?, ?, ?, ?, ?) " +
                    "ON DUPLICATE KEY UPDATE HoTen=?, Email=?, SoDT=?, DiaChi=?";
            psSV = conn.prepareStatement(sqlSV);
            psSV.setString(1, sv.getSoCMND());
            psSV.setString(2, sv.getHoTen());
            psSV.setString(3, sv.getEmail());
            psSV.setString(4, sv.getSoDT());
            psSV.setString(5, sv.getDiaChi());
            psSV.setString(6, sv.getHoTen());
            psSV.setString(7, sv.getEmail());
            psSV.setString(8, sv.getSoDT());
            psSV.setString(9, sv.getDiaChi());
            psSV.executeUpdate();

            // Chèn vào bảng con TOT_NGHIEP
            String sqlTN = "INSERT INTO TOT_NGHIEP (SoCMND, MaTruong, MaNganh, NgayTN, XepLoai) VALUES (?, ?, ?, ?, ?)";
            psTN = conn.prepareStatement(sqlTN);
            psTN.setString(1, tn.getSoCMND());
            psTN.setString(2, tn.getMaTruong());
            psTN.setString(3, tn.getMaNganh());
            psTN.setString(4, tn.getNgayTN()); // Định dạng chuỗi YYYY-MM-DD
            psTN.setString(5, tn.getXepLoai());
            psTN.executeUpdate();

            conn.commit(); // Hoàn tất giao dịch thành công
            return true;
        } catch (Exception e) {
            if (conn != null) {
                try { conn.rollback(); } catch (Exception ex) { ex.printStackTrace(); }
            }
            e.printStackTrace();
            return false;
        } finally {
            try {
                if (psSV != null) psSV.close();
                if (psTN != null) psTN.close();
                if (conn != null) conn.close();
            } catch (Exception e) { e.printStackTrace(); }
        }
    }
    // 4. Tìm kiếm thông tin cơ bản của sinh viên theo Tên hoặc số CMND (Form 1)
    public List<SinhVien> searchBasic(String keyword) {
        List<SinhVien> list = new ArrayList<>();
        String sql = "SELECT * FROM SINHVIEN WHERE HoTen LIKE ? OR SoCMND LIKE ?";
        try (Connection conn = DBConnectionSV.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    SinhVien sv = new SinhVien();
                    sv.setSoCMND(rs.getString("SoCMND"));
                    sv.setHoTen(rs.getString("HoTen"));
                    sv.setEmail(rs.getString("Email"));
                    sv.setSoDT(rs.getString("SoDT"));
                    sv.setDiaChi(rs.getString("DiaChi"));
                    list.add(sv);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // 5. Tìm kiếm thông tin tốt nghiệp và việc làm kết hợp (Form 2)
    public List<com.example.model.ViecLamDTO> searchViecLam(String keyword) {
        List<com.example.model.ViecLamDTO> list = new ArrayList<>();
        String sql = "SELECT sv.SoCMND, sv.HoTen, tn.MaNganh, tn.MaTruong, vl.MaNganhCongTy, vl.TenCongTy, vl.ThoiGianLamViec " +
                "FROM SINHVIEN sv " +
                "JOIN TOT_NGHIEP tn ON sv.SoCMND = tn.SoCMND " +
                "LEFT JOIN VIEC_LAM vl ON sv.SoCMND = vl.SoCMND " +
                "WHERE sv.HoTen LIKE ? OR vl.TenCongTy LIKE ?";
        try (Connection conn = DBConnectionSV.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(new com.example.model.ViecLamDTO(
                            rs.getString("SoCMND"),
                            rs.getString("HoTen"),
                            rs.getString("MaNganh"),
                            rs.getString("MaTruong"),
                            rs.getString("MaNganhCongTy"),
                            rs.getString("TenCongTy") != null ? rs.getString("TenCongTy") : "Chưa có việc làm",
                            rs.getInt("ThoiGianLamViec")
                    ));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}