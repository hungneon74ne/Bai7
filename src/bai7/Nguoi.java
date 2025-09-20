/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai7;
class Nguoi {
    private String hoTen;
    private String ngaySinh;
    private String queQuan;

    public Nguoi(String hoTen, String ngaySinh, String queQuan) {
        this.hoTen = hoTen;
        this.ngaySinh = ngaySinh;
        this.queQuan = queQuan;
    }

    public String getNgaySinh() {
        return ngaySinh;
    }

    public String getQueQuan() {
        return queQuan;
    }

    public void hienThi() {
        System.out.println("Ho ten: " + hoTen +
                           ", Ngay sinh: " + ngaySinh +
                           ", Que quan: " + queQuan);
    }
}
