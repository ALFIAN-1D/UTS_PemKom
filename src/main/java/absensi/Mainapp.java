/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package absensi;

/**
 *
 * @author Lenovo
 */
public class Mainapp {

    public static void main(String[] args) {
        Karyawan k = new Karyawan();
        k.setUidRfid("12345678");
        k.setIdKaryawan("321");
        k.setNamaLengkap("Deka"); 
        k.setDepartemen("Ahli Gizi"); 
        
//        String data = k.toString();
        System.err.println(k.toString());
        
              
        
    }
}
