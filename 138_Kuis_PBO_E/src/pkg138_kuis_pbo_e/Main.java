
package pkg138_kuis_pbo_e;
import pkg138_kuis_pbo_e.exception.DataTidakValidException;
import  pkg138_kuis_pbo_e.pengiriman.*;
import java.util.Scanner;
import  java.util.InputMismatchException;

public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        Pengiriman[] antrian= new Pengiriman[100];
        int jumlahSukses=0;
        boolean loop = true;
        System.out.println("PENGIRIMAN PAKET");
        
        while (loop && jumlahSukses<100) {
            try {
            System.out.println("Pengiriman ke-"+(jumlahSukses+1));
            System.out.print("Nomor Resi(diawali 'EXP'): ");String noRes= input.next();
            System.out.println("Jalan: ");String jalan= input.next();
            System.out.print("Kota: ");String kota= input.nextLine();
            System.out.print("Berat Paket: ");double beratPaket= input.nextDouble();
            System.out.print("kode Pos: ");String koPos= input.nextLine();
            System.out.print("pilih layanan(1=reg, 2=vip, 3=instan): ");
            int kelas= input.nextInt();
            
            Alamat alamat;
            alamat = new Alamat(jalan, kota, koPos);
            if (kelas==1) {
               antrian[jumlahSukses]=new Reguler(noRes, alamat, beratPaket);
            }else if (kelas == 2) {
               antrian[jumlahSukses]=new Vip(noRes, alamat, beratPaket);
            }else if (kelas==3) {
               antrian[jumlahSukses]=new Instan(noRes, alamat, beratPaket);
            }else{
            throw new DataTidakValidException("Pilihan layanan tidak tersedia");
            }
            
            jumlahSukses++;
                System.out.println("Data berhasil di input");
            
            }catch (DataTidakValidException e) {
                System.out.println("[DITOLAK] "+ e.getMessage());
            }catch (InputMismatchException e){
                System.out.println("[DITOLAK] "+ e.getMessage());
            }catch(Exception e){
                System.out.println("[ERROR]");
            }
            input.nextLine();
            
            System.out.print("Masukkan Data lagi(y/n)? ");
            if (input.nextLine().equalsIgnoreCase("n")) {
                loop=false;
            }
        }
        
        System.out.println("\n Rekapitulasi Data");
        if (jumlahSukses==0) {
            System.out.println("Belum ada data");
        }else{
            for (int i = 0; i < jumlahSukses; i++) {
                Pengiriman a;
                a = antrian[i];
//                System.out.println("");
                System.out.println("Nomor Resi: "+a.getResi());
                System.out.println("Alamat: "+a.getAlamat().getInfoAlamat());
                System.out.println("Berat Paket(Kg): "+a.getBeratPaket());
                System.out.println("Harga: "+a.hitungBiayaPengiriman());
                if (a instanceof LayananPrioritas) {
                    LayananPrioritas fasilitas = (LayananPrioritas) a;
                    System.out.println("Fasilitas: "+ fasilitas.layananPremium());
                }
            }
        }
        System.out.println("Program selesai");
    }
    
}
