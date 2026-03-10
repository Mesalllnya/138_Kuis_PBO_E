/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg138_kuis_pbo_e.pengiriman;
import pkg138_kuis_pbo_e.exception.DataTidakValidException;
/**
 *
 * @author Lab Informatika
 */
public abstract class Pengiriman {
    protected String resi;
    protected double beratPaket;
    protected Alamat alamat;
    
        public Pengiriman(String resi, Alamat alamat, double beratPaket)throws DataTidakValidException{
            if (beratPaket <= 0) {
                throw new DataTidakValidException("Berat paket harus lebih dari 0");
            }
            if (!resi.startsWith("EXP")) {
                throw new DataTidakValidException("awal Nomor resi harus diawali 'EXP' ");
            }
            
            this.alamat = alamat;
            this.beratPaket=beratPaket;
            this.resi=resi;
        }
        
    public abstract double hitungBiayaPengiriman();
    public String getResi(){
        return this.resi;
    }
    public Alamat getAlamat(){
        return this.alamat;
    }
    public double getBeratPaket(){
        return this.beratPaket;
    }
}
