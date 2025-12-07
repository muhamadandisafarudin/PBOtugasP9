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
public class Games extends Produk {

    private int ukuranGB;
    private String platform;

    public Games(String judul, String penulis, int ukuranGB, String platform) {
        super(judul, penulis);
        this.ukuranGB = ukuranGB;
        this.platform = platform;
    }

    Games(String mobile_Legends, String moonton, String _jam) {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public String getInfoProduk() {
        return "Game: " + judul +
               " | Developer: " + penulis +
               " | Ukuran: " + ukuranGB + "GB" +
               " | Platform: " + platform;
    }
}
