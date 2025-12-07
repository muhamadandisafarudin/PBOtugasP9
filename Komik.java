/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tugasP9;

/**
 *
 * @author LENOVO
 */
public class Komik extends Produk {

    private int jumlahHalaman;
    private String genre;

    public Komik(String judul, String penulis, int jumlahHalaman, String genre) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
        this.genre = genre;
    }

    Komik(String one_Piece, String eichiro_Oda, int i) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public String getInfoProduk() {
        return "Komik: " + judul +
               " | Penulis: " + penulis +
               " | Halaman: " + jumlahHalaman +
               " | Genre: " + genre;
    }
}
