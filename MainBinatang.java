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
public class MainBinatang {
    public static void main(String[] args) {

        KucingRumahan k = new KucingRumahan("Oyen");

        k.makan(); // method dari superclass Binatang

        System.out.println(k.display()); // method dari subclass
    }
}