/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg138_kuis_pbo_e.pengiriman;

/**
 *
 * @author Lab Informatika
 */
public class Alamat {
    private String jalan;
    private String kota;
    private String kodePos;
    
    public Alamat(String jalan, String kota, String kodePos){
        this.jalan=jalan;
        this.kota=kota;
        this.kodePos=kodePos;
    }
    
    public String getInfoAlamat(){
        return this.jalan+" "+this.kota+" --- Kode Pos: "+this.kodePos;               
    }
    
}
