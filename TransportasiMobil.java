/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasPBO18052026;

/**
 *
 * @author USER
 */
public class TransportasiMobil extends Transportasi{
    
    public TransportasiMobil(){
        super("Mobil", 20000);
    }
    
    @Override
    public double hitungBiaya() {
        return super.hitungBiaya() + 5000;
    }
    
    public void proses(){
        
    }
}
