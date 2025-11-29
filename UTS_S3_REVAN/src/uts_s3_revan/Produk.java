/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package uts_s3_revan;

import java.text.NumberFormat;
import java.util.Locale;

/**
 *
 * @author LENOVO
 */

//superclass
public class Produk {
    private String id;
    private String nama;
    private double harga;
    
    //constructor parameter
    public Produk(String id, String nama, double harga){
        this.id = id;
        this.nama = nama;
        this.harga = harga;
}
    
    //get set
    public String getId(){return id;}
    public void setId(String id) { this.id = id; }

    public String getNama(){ return nama; }
    public void setNama(String nama) { this.nama = nama; }

    public double getHarga(){ return harga; }
    public void setHarga(double harga) { this.harga = harga; }

     // Method tambahan
    public void tampilkanInfo() {
    System.out.println("ID: " + id + " | Nama: " + nama + " | Harga: Rp" + formatRupiah(harga));
    }

    public String getInfoSingkat() {
        return id + " - " + nama;
    }
    
    public String formatRupiah(double harga) {
        NumberFormat nf = NumberFormat.getInstance(new Locale("id", "ID"));
        return nf.format(harga);
    }
}
