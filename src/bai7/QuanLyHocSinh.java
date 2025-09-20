/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package bai7;

import java.util.ArrayList;
import java.util.Scanner;

class QuanLyHocSinh {
    private ArrayList<HSHocSinh> dsHocSinh_313 = new ArrayList<>();

    // Nhap danh sach
    public void nhapDS_313(Scanner sc) {
        System.out.print("Nhap so hoc sinh: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("\nNhap thong tin hoc sinh thu " + (i + 1) + ":");
            System.out.print("Ho ten: ");
            String hoTen = sc.nextLine();
            System.out.print("Ngay sinh (dd/MM/yyyy): ");
            String ngaySinh = sc.nextLine();
            System.out.print("Que quan: ");
            String que = sc.nextLine();
            Nguoi n_313 = new Nguoi(hoTen, ngaySinh, que);

            System.out.print("Lop: ");
            String lop = sc.nextLine();
            System.out.print("Khoa hoc: ");
            String khoa = sc.nextLine();
            System.out.print("Ky hoc: ");
            String ky = sc.nextLine();

            HSHocSinh hs_313 = new HSHocSinh(n_313, lop, khoa, ky);
            dsHocSinh_313.add(hs_313);
        }
    }

    // Hien thi tat ca
    public void hienThiTatCa_313() {
        System.out.println("\nDanh sach hoc sinh:");
        for (HSHocSinh hs : dsHocSinh_313) {
            hs.hienThi();
            System.out.println("-----------------");
        }
    }

    // Hien thi hoc sinh sinh nam 1985 va que Thai Nguyen
    public void hienThi1985ThaiNguyen_313() {
        System.out.println("\nHoc sinh sinh nam 1985 va que Thai Nguyen:");
        boolean found = false;
        for (HSHocSinh hs : dsHocSinh_313) {
            String ns = hs.getThongTin().getNgaySinh();
            String que = hs.getThongTin().getQueQuan();
            if (ns.endsWith("1985") && que.equalsIgnoreCase("Thai Nguyen")) {
                hs.hienThi();
                System.out.println("-----------------");
                found = true;
            }
        }
        if (!found) {
            System.out.println("Khong co hoc sinh phu hop.");
        }
    }

    // Hien thi hoc sinh lop 10A1
    public void hienThi10A1_313() {
        System.out.println("\nHoc sinh lop 10A1:");
        boolean found = false;
        for (HSHocSinh hs : dsHocSinh_313) {
            if (hs.getLop().equalsIgnoreCase("10A1")) {
                hs.hienThi();
                System.out.println("-----------------");
                found = true;
            }
        }
        if (!found) {
            System.out.println("Khong co hoc sinh lop 10A1.");
        }
    }
}

