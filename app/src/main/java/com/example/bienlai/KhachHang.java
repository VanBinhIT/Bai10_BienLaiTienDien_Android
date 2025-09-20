package com.example.bienlai;

public class KhachHang {
    private String hoTenChuHo;
    private String soNha;
    private String maCongTo;

    public KhachHang(String hoTenChuHo, String soNha, String maCongTo) {
        this.hoTenChuHo = hoTenChuHo;
        this.soNha = soNha;
        this.maCongTo = maCongTo;
    }

    @Override
    public String toString() {
        return "Chủ hộ: " + hoTenChuHo + " | Số nhà: " + soNha + " | Mã công tơ: " + maCongTo;
    }
}
