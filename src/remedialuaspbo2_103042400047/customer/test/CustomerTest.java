/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package remedialuaspbo2_103042400047.customer.test;

import java.util.HashMap;
import remedialuaspbo2_103042400047.customer.biz.CustomerBiz;
import remedialuaspbo2_103042400047.customer.biz.ICustomerBiz;
import remedialuaspbo2_103042400047.customer.util.MissionUtil;

/**
 *
 * @author Ryan
 */
public class CustomerTest {

    public static void printMenu() {
        System.out.println("Program Manajemen Pelanggan");
        System.out.println("1. Mendapat informasi semua pelanggan");
        System.out.println("2. Tambahkan informasi pelanggan");
        System.out.println("3. Edit usia pelanggan");
        System.out.println("4. Edit nomor telepon pelanggan");
        System.out.println("5. Hapus informasi pelanggan");
        System.out.println("9. Keluar sistem");
        System.out.println("---");
    }

    public static void main(String[] args) {
        ICustomerBiz biz = new CustomerBiz();
        biz.initializeCustomer();
        int menu = 0;
        while (menu != 9) {
            printMenu();
            System.out.print("Input menu: ");
            menu = Integer.parseInt(MissionUtil.getUserInput());
            try {
                switch (menu) {
                    case 1:
                        biz.printAllCustomer();
                        break;
                    case 2:
                        System.out.println("Tambah Pelanggan");
                        System.out.print("Nama : ");
                        String nama = MissionUtil.getUserInput();
                        System.out.print("Usia : ");
                        int usia = Integer.parseInt(MissionUtil.getUserInput());
                        if (usia < 0) {
                            throw new Exception("Usia tidak boleh negatif");
                        }
                        System.out.print("Jenis Telepon (HP/Office) : ");
                        String jenis = MissionUtil.getUserInput();
                        System.out.print("Nomor Telepon : ");
                        String nomor = MissionUtil.getUserInput();
                        HashMap<String, String> phone = new HashMap<>();
                        phone.put(jenis.toUpperCase(), nomor);
                        biz.insertCustomer(nama, usia, phone);
                        System.out.println("Data pelanggan berhasil ditambahkan.");
                        break;
                    case 3:
                        System.out.println("Edit Usia Pelanggan");
                        System.out.print("Nomor pelanggan : ");
                        int nomorCustomer = Integer.parseInt(MissionUtil.getUserInput());
                        System.out.print("Usia baru : ");
                        int usiaBaru = Integer.parseInt(MissionUtil.getUserInput());
                        if (usiaBaru < 0) {
                            throw new Exception("Usia tidak boleh negatif");
                        }
                        if (nomorCustomer < 1 || nomorCustomer > biz.getCustomerNumber()) {
                            throw new Exception("Nomor pelanggan tidak ditemukan.");
                        }
                        biz.changeAge(nomorCustomer, usiaBaru);
                        System.out.println("Usia pelanggan berhasil diubah.");
                        break;
                    case 4:
                        System.out.println("Edit Nomor Telepon");
                        System.out.print("Nomor pelanggan : ");
                        nomorCustomer = Integer.parseInt(MissionUtil.getUserInput());
                        System.out.print("Jenis Telepon (HP/OFFICE) : ");
                        String jenisBaru = MissionUtil.getUserInput();
                        System.out.print("Nomor Telepon Baru : ");
                        String nomorBaru = MissionUtil.getUserInput();
                        HashMap<String, String> phoneBaru = new HashMap<>();
                        phoneBaru.put(jenisBaru.toUpperCase(), nomorBaru);
                        if (nomorCustomer < 1 || nomorCustomer > biz.getCustomerNumber()) {
                            throw new Exception("Nomor pelanggan tidak ditemukan.");
                        }
                        biz.changePhone(nomorCustomer, phoneBaru);
                        System.out.println("Nomor telepon berhasil diubah.");
                        break;
                    case 5:
                        System.out.println("Hapus Pelanggan");
                        System.out.print("Nomor pelanggan : ");
                        nomorCustomer = Integer.parseInt(MissionUtil.getUserInput());
                        if (nomorCustomer < 1
                                || nomorCustomer > biz.getCustomerNumber()) {
                            throw new Exception("Nomor pelanggan tidak ditemukan.");
                        }
                        biz.deleteCustomer(nomorCustomer);
                        System.out.println("Data pelanggan berhasil dihapus.");
                        break;
                    case 9:
                        System.out.println("Selesai");
                        break;
                    default:
                        System.out.println("Menu tidak tersedia");
                        break;
                }
            } catch (Exception e) {
                System.out.println("Error " + e.getMessage());
            }

        }
    }
}
