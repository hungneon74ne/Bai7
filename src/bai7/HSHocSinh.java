/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai7;

class HSHocSinh {
    private Nguoi thongTin_313;
    private String lop;
    private String khoaHoc;
    private String kyHoc;

    public HSHocSinh(Nguoi thongTin_313, String lop, String khoaHoc, String kyHoc) {
        this.thongTin_313 = thongTin_313;
        this.lop = lop;
        this.khoaHoc = khoaHoc;
        this.kyHoc = kyHoc;
    }

    public String getLop() {
        return lop;
    }

    public Nguoi getThongTin() {
        return thongTin_313;
    }

    public void hienThi() {
        thongTin_313.hienThi();
        System.out.println("Lop: " + lop +
                           ", Khoa hoc: " + khoaHoc +
                           ", Ky hoc: " + kyHoc);
    }
}