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
public class MainProduk {
    public static void main(String[] args) {

        Komik komik = new Komik("One Piece", "Eichiro Oda", 1200);
        Games games = new Games("Mobile Legends", "Moonton", "5 jam");

        System.out.println(komik.getInfoProduk());
        System.out.println(games.getInfoProduk());
    }
}