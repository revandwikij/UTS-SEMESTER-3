/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package uts_s3_revan;

/**
 *
 * @author LENOVO
 */
import java.util.ArrayList;

// transaksi produk
public class Transaksi {

    private String idTransaksi;
    private ArrayList<Produk> daftarProduk; // composition transaksi array produk

    public Transaksi(String idTransaksi) {
        this.idTransaksi = idTransaksi;
        this.daftarProduk = new ArrayList<>();
    }

    // add produk ke transaksi
    public void tambahProduk(Produk p) {
        daftarProduk.add(p);
    }

    // tampil semua produk
    public void tampilkanProduk() {
        if (daftarProduk.isEmpty()) {
            System.out.println("Tidak ada produk dalam transaksi.");
            return;
        }
        for (Produk p : daftarProduk) {
            p.tampilkanInfo();
            System.out.println("------------------------------------------");
        }
    }

    // search produk id
    public Produk cariProduk(String id) {
        for (Produk p : daftarProduk) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }

    // del produk
    public void hapusProduk(String id) {
        Produk target = cariProduk(id);
        if (target != null) {
            daftarProduk.remove(target);
        }
    }

    public int jumlahProduk() {
        return daftarProduk.size();
    }
}

