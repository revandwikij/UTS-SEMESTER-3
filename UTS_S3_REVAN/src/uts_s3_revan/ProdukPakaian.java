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
// subclass pakaian
public class ProdukPakaian extends Produk {

    private static int counter = 1; //untuk generate id
    private String ukuran;

    public ProdukPakaian(String nama, double harga, String ukuran) {
        super(generateId(), nama, harga);
        this.ukuran = ukuran;
    }

    //generate id
    private static String generateId() {
        return String.format("PKN%03d", counter++);
    }

    public String getUkuran() { return ukuran; }
    public void setUkuran(String ukuran) { this.ukuran = ukuran; }

    @Override
    public void tampilkanInfo() {
        super.tampilkanInfo();
        System.out.println("Ukuran: " + ukuran);
    }
}

