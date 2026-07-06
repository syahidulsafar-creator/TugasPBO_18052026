/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasPBO18052026;

/**
 *
 * @author USER
 */
// Parent Class
public abstract class Transportasi {
    protected String jenisTransport;
    protected double tarifDasar;

    public Transportasi(String jenisTransport, double tarifDasar) {
        this.jenisTransport = jenisTransport;
        this.tarifDasar = tarifDasar;
    }

    public String getJenisTransport() {
        return jenisTransport;
    }

    public void setJenisTransport(String jenisTransport) {
        this.jenisTransport = jenisTransport;
    }

    public double getTarifDasar() {
        return tarifDasar;
    }

    public void setTarifDasar(double tarifDasar) {
        this.tarifDasar = tarifDasar;
    }

    // Method polymorphism
    public double hitungBiaya() {
        return tarifDasar;
    }

    public String getJenis() {
        return jenisTransport;
    }
    
    public abstract void proses();
}