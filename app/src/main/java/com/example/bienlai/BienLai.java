package com.example.bienlai;

public class BienLai {
    private KhachHang khachHang;
    private int chiSoCu;
    private int chiSoMoi;

    public BienLai(KhachHang khachHang, int chiSoCu, int chiSoMoi) {
        this.khachHang = khachHang;
        this.chiSoCu = chiSoCu;
        this.chiSoMoi = chiSoMoi;
    }

    public int tinhTien() {
        return (chiSoMoi - chiSoCu) * 750;
    }

    @Override
    public String toString() {
        return khachHang.toString() +
                " | Chỉ số cũ: " + chiSoCu +
                " | Chỉ số mới: " + chiSoMoi +
                " | Tiền phải trả: " + tinhTien();
    }
}
