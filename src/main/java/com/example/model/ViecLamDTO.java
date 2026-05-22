package com.example.model;

public class ViecLamDTO {
    private String soCMND;
    private String hoTen;
    private String maNganhTN;
    private String maTruongTN;
    private String maNganhCongTy;
    private String tenCongTy;
    private int thoiGianLamViec;

    public ViecLamDTO() {}

    public ViecLamDTO(String soCMND, String hoTen, String maNganhTN, String maTruongTN, String maNganhCongTy, String tenCongTy, int thoiGianLamViec) {
        this.soCMND = soCMND;
        this.hoTen = hoTen;
        this.maNganhTN = maNganhTN;
        this.maTruongTN = maTruongTN;
        this.maNganhCongTy = maNganhCongTy;
        this.tenCongTy = tenCongTy;
        this.thoiGianLamViec = thoiGianLamViec;
    }

    // Getter và Setter
    public String getSoCMND() { return soCMND; }
    public void setSoCMND(String soCMND) { this.soCMND = soCMND; }
    public String getHoTen() { return hoTen; }
    public void setHoTen(String hoTen) { this.hoTen = hoTen; }
    public String getMaNganhTN() { return maNganhTN; }
    public void setMaNganhTN(String maNganhTN) { this.maNganhTN = maNganhTN; }
    public String getMaTruongTN() { return maTruongTN; }
    public void setMaTruongTN(String maTruongTN) { this.maTruongTN = maTruongTN; }
    public String getMaNganhCongTy() { return maNganhCongTy; }
    public void setMaNganhCongTy(String maNganhCongTy) { this.maNganhCongTy = maNganhCongTy; }
    public String getTenCongTy() { return tenCongTy; }
    public void setTenCongTy(String tenCongTy) { this.tenCongTy = tenCongTy; }
    public int getThoiGianLamViec() { return thoiGianLamViec; }
    public void setThoiGianLamViec(int thoiGianLamViec) { this.thoiGianLamViec = thoiGianLamViec; }
}