package project;

import java.io.Serializable;

public class SanPham implements Serializable {

    private String maSP;
    private String tenSP;
    private String nhaCungCap;
    private String ngayNhapKho;
    private String ngayXuatKho;
    private String phanLoai;
    private String donViTinh;


    public SanPham(String maSP, String tenSP, String nhaCungCap, String ngayNhapKho, String ngayXuatKho, String phanLoai, String donViTinh) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.nhaCungCap = nhaCungCap;
        this.ngayNhapKho = ngayNhapKho;
        this.ngayXuatKho = ngayXuatKho;
        this.phanLoai = phanLoai;
        this.donViTinh = donViTinh;
    }


    public String getMaSP() {
        return maSP;
    }

    public void setMaSP(String maSP) {
        this.maSP = maSP;
    }

    public String getTenSP() {
        return tenSP;
    }

    public void setTenSP(String tenSP) {
        this.tenSP = tenSP;
    }

    public String getNhaCungCap() {
        return nhaCungCap;
    }

    public void setNhaCungCap(String nhaCungCap) {
        this.nhaCungCap = nhaCungCap;
    }

    public String getNgayNhapKho() {
        return ngayNhapKho;
    }

    public void setNgayNhapKho(String ngayNhapKho) {
        this.ngayNhapKho = ngayNhapKho;
    }

    public String getNgayXuatKho() {
        return ngayXuatKho;
    }

    public void setNgayXuatKho(String ngayXuatKho) {
        this.ngayXuatKho = ngayXuatKho;
    }

    public String getPhanLoai() {
        return phanLoai;
    }

    public void setPhanLoai(String phanLoai) {
        this.phanLoai = phanLoai;
    }

    public String getDonViTinh() {
        return donViTinh;
    }

    public void setDonViTinh(String donViTinh) {
        this.donViTinh = donViTinh;
    }


    public Object[] toObjectArray() {
        return new Object[]{maSP, tenSP, nhaCungCap, ngayNhapKho, ngayXuatKho, phanLoai, donViTinh};
    }
}
