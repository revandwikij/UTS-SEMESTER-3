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
// subclass/inhertitance
public class ProdukElektronik extends Produk{
    
    private static int counter = 1; // untuk  generate id
    private int garansi;

    public ProdukElektronik(String nama, double harga, int garansi) {
        super(generateId(), nama, harga); 
        this.garansi = garansi;
    }
    
    //generate id
    private static String generateId() {
        return String.format("ELE%03d", counter++);
    }

    public int getGaransi() { return garansi; }
    public void setGaransi(int garansi) { this.garansi = garansi; }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Garansi: " + garansi + " bulan");
    }
}
