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
public class Reguler extends Pengiriman{
    
    public Reguler(String resi, Alamat alamat, double beratPaket) throws DataTidakValidException{
        
        super(resi, alamat, beratPaket);
    }

    @Override
    public double hitungBiayaPengiriman() {
        return beratPaket*10000;
    }
    
    
}
