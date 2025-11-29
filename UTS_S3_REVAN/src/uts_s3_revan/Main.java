package uts_s3_revan;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Transaksi transaksi = new Transaksi("TRX001");

        int pilihan;

        System.out.println("==========================================");
        System.out.println("NAMA   : REVAN DWIKI JUNIARTA");
        System.out.println("NIM    : 24552011206");
        System.out.println("KELAS  : TIF RP 24D");
        System.out.println("GITHUB : https://github.com/revandwikij/UTS-SEMESTER-3.git");
        System.out.println("==========================================\n");
        
        do {
            System.out.println();
            System.out.println("==============================================");
            System.out.println("                  MENU UTAMA");
            System.out.println("==============================================");
            System.out.println("1. Tambah Produk");
            System.out.println("2. Tampilkan Semua Produk");
            System.out.println("3. Cari Produk");
            System.out.println("4. Ubah Data Produk");
            System.out.println("5. Cek Status Produk");
            System.out.println("6. Keluar");
            System.out.println("==============================================");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();
            sc.nextLine();

            System.out.println();

            switch (pilihan) {

                case 1:
                    System.out.println("==============================================");
                    System.out.println("                TAMBAH PRODUK");
                    System.out.println("==============================================");
                    System.out.println("1. Produk Elektronik");
                    System.out.println("2. Produk Pakaian");
                    System.out.println("----------------------------------------------");
                    System.out.print("Pilih jenis produk: ");
                    int jenis = sc.nextInt();
                    sc.nextLine();

                    System.out.println();

                    System.out.print("Nama Produk    : ");
                    String nama = sc.nextLine();

                    System.out.print("Harga          : ");
                    double harga = sc.nextDouble();
                    sc.nextLine();

                    if (jenis == 1) {
                        System.out.print("Garansi (bulan): ");
                        int garansi = sc.nextInt();
                        sc.nextLine();

                        transaksi.tambahProduk(new ProdukElektronik(nama, harga, garansi));

                    } else if (jenis == 2) {
                        System.out.print("Ukuran         : ");
                        String ukuran = sc.nextLine();

                        transaksi.tambahProduk(new ProdukPakaian(nama, harga, ukuran));

                    } else {
                        System.out.println();
                        System.out.println("Jenis produk tidak valid!");
                        break;
                    }   

                    System.out.println();
                    System.out.println("----------------------------------------------");
                    System.out.println("Produk berhasil ditambahkan!");
                    System.out.println("----------------------------------------------");
                    break;

                case 2:
                    System.out.println("==============================================");
                    System.out.println("                DAFTAR PRODUK");
                    System.out.println("==============================================");
                    System.out.println();
                    transaksi.tampilkanProduk();
                    break;

                case 3:
                    System.out.println("==============================================");
                    System.out.println("                   CARI PRODUK");
                    System.out.println("==============================================");
                    System.out.println();
                    System.out.print("Masukkan ID Produk: ");
                    String idCari = sc.nextLine();

                    System.out.println();
                    Produk ditemukan = transaksi.cariProduk(idCari);

                    System.out.println("----------------------------------------------");
                    if (ditemukan != null) {
                        System.out.println("Produk ditemukan:");
                        System.out.println("----------------------------------------------");
                        ditemukan.tampilkanInfo();
                    } else {
                        System.out.println("Produk tidak ditemukan!");
                    }
                    System.out.println("----------------------------------------------");
                    break;

                case 4:
                    System.out.println("==============================================");
                    System.out.println("                 UBAH DATA PRODUK");
                    System.out.println("==============================================");
                    System.out.println();
                    System.out.print("Masukkan ID Produk yang akan diubah: ");
                    String idUbah = sc.nextLine();

                    Produk ubah = transaksi.cariProduk(idUbah);

                    if (ubah != null) {
                        System.out.println();
                        System.out.print("Nama baru       : ");
                        ubah.setNama(sc.nextLine());

                        System.out.print("Harga baru      : ");
                        ubah.setHarga(sc.nextDouble());
                        sc.nextLine();

                        System.out.println();
                        System.out.println("----------------------------------------------");
                        System.out.println("Data produk berhasil diubah!");
                        System.out.println("----------------------------------------------");
                    } else {
                        System.out.println();
                        System.out.println("Produk tidak ditemukan!");
                    }
                    break;

                case 5:
                    System.out.println("==============================================");
                    System.out.println("                 STATUS PRODUK");
                    System.out.println("==============================================");
                    System.out.println();
                    System.out.println("Total produk dalam transaksi: " + transaksi.jumlahProduk());
                    System.out.println("----------------------------------------------");
                    break;

                case 6:
                    System.out.println();
                    System.out.println("Keluar dari program...");
                    break;

                default:
                    System.out.println();
                    System.out.println("Pilihan tidak valid!");
                    break;
            }

            System.out.println();

        } while (pilihan != 6);

        sc.close();
    }
}
