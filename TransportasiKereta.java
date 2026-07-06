/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasPBO18052026;

/**
 *
 * @author USER
 */
public class TransportasiKereta extends Transportasi{
    
    public TransportasiKereta() {
        super("Kereta", 25000);
    }
    
    @Override
    public double hitungBiaya() {
        return super.hitungBiaya() + 3000;
    }
    
    public void proses(){
        
    }
}
