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
public class Hewan {
    String jenis;
    String[] daftar;

    public Hewan(String jenis, String[] daftar) {
        this.jenis = jenis;
        this.daftar = daftar;
    }

    public void tampilkan() {
        System.out.println("- " + jenis + ": ");
        for (String h : daftar) {
            System.out.print(h + ", ");
        }
        System.out.println("\n");
    }
}