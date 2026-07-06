        /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasPBO18052026;

/**
 *
 * @author USER
 */
public class TransportasiBis extends Transportasi{
    
    public TransportasiBis() {
        super("Bis", 15000);
    }
    
    @Override
    public double hitungBiaya() {
        return super.hitungBiaya() - 2000;
    }
    
    public void proses(){
        
    }
}
