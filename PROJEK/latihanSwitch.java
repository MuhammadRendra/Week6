package PROJEK;

import java.util.Scanner;

// import javax.swing.LayoutStyle;

public class latihanSwitch {
    public static void main(String[] args) {
        Scanner ns = new Scanner(System.in);

        System.out.println("Apakah Anda Manusia?");
        String confirm = ns.nextLine();

        if (confirm.toLowerCase().equals("ya")) {
            System.out.println("MENU");
            System.out.println("1.Persegi");
            System.out.println("2.Persegi Panjang");
            System.out.println("3.Exit");
            System.out.println("Masukkan Pilihan Anda");
            int pilihan = ns.nextInt();

            switch (pilihan) {
                case 1:
                    System.out.println("Menghitung Nilai Luas Persegi");
                    int sisi, luasPersegi;
                    System.out.println("Masukkan Nilai Sisi: ");
                    sisi = ns.nextInt();

                    luasPersegi = sisi * sisi;

                    if (luasPersegi > 1000 && luasPersegi < 2000) {
                        System.out.println("Luas Persegi: " + luasPersegi + " BESAR");
                    } else if (luasPersegi >= 500 && luasPersegi <= 1000) {
                        System.out.println("Luas Persegi: " + luasPersegi + " SEDANG");
                    } else if (luasPersegi < 500 && luasPersegi > 0) {
                        System.out.println("Luas Persegi: " + luasPersegi + " KECIL");
                    } else if (luasPersegi < 0) {
                        System.out.println("Ukuran Tidak Valid");
                    } else {
                        System.out.println("Luas Persegi Sangat Besar");
                    }

                    break;

                case 2:
                    System.out.println("Menghitung Nilai Luas Persegi Panjang");
                    int panjang, lebar, luasPersegiP;
                    System.out.println("Masukkan Panjang: ");
                    panjang = ns.nextInt();
                    System.out.println("Masukkan Lebar: ");
                    lebar = ns.nextInt();

                    luasPersegiP = panjang * lebar;

                    if (luasPersegiP > 1000 && luasPersegiP < 2000) {
                        System.out.println("Luas Persegi Panjang: " + luasPersegiP + " BESAR");
                    } else if (luasPersegiP >= 500 && luasPersegiP <= 1000) {
                        System.out.println("Luas Persegi Panjang: " + luasPersegiP + " SEDANG");
                    } else if (luasPersegiP < 500 && luasPersegiP > 0) {
                        System.out.println("Luas Persegi Panjang: " + luasPersegiP + " KECIL");
                    } else if (luasPersegiP < 0) {
                        System.out.println("Ukuran Tidak Valid");
                    } else {
                        System.out.println("Luas Persegi Panjang Sangat Besar");
                    }
                    break;

                case 3:

                    break;

                default:
                    System.out.println("Inputan Salah");
                    break;
            }

        } else {
            System.out.println("Tidak Ada Akses");
        }
        ns.close();
    }
}
