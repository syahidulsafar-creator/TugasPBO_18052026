/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package TugasPBO18052026;

import java.util.Scanner;

/**
 *
 * @author USER
 */
public class MainTransportasi {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

        System.out.println("=== TRANSPORTASI ===");
        System.out.print("Masukkan nama penumpang : ");
        String namaPenumpang = scanner.nextLine();
        
        System.out.print("Masukkan tujuan         : ");
        String tujuan = scanner.nextLine();

        System.out.println("\nPilih Jenis Transportasi:");
        System.out.println("1. Mobil");
        System.out.println("2. Motor");
        System.out.println("3. Bis");
        System.out.println("4. Kereta");
        System.out.print("Pilihan Anda (1-4): ");
        int pilihan = scanner.nextInt();

        Transportasi kendaraanPilihan;
        kendaraanPilihan =null;

        switch (pilihan) {
            case 1 -> kendaraanPilihan = new TransportasiMobil();
                     
            case 2 -> kendaraanPilihan = new TransportasiMotor();
                     
            case 3 -> kendaraanPilihan = new TransportasiBis();
                     
            case 4 -> kendaraanPilihan = new TransportasiKereta();
            default -> {
                System.out.println("Pilihan tidak valid, otomatis memilih Motor.");
                kendaraanPilihan = new TransportasiMotor();
            }
        }
        
        System.out.println("\n=== TIKET PERJALANAN ===");
        System.out.println("Nama Penumpang : " + namaPenumpang);
        System.out.println("Tujuan         : " + tujuan);
        System.out.println("Transportasi   : " + kendaraanPilihan.getJenis());
        System.out.println("Biaya Perjalanan: Rp " + kendaraanPilihan.hitungBiaya());

        scanner.close();
        kendaraanPilihan.proses();
    }
}
