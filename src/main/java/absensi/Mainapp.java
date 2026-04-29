/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package absensi;

import absensi.dao.KaryawanDAO;
import absensi.config.MongoConnection;

/**
 *
 * @author Lenovo
 */
public class Mainapp {

    public static void main(String[] args) {
        
        // test koneksi database
        MongoConnection.connect();

        Karyawan k = new Karyawan();

        k.setUidRfid("12345678");
        k.setIdKaryawan("321");
        k.setNamaLengkap("Deka");
        k.setJabatan("Ahli Gizi");
        k.setNo_Hp("081340904818");


        KaryawanDAO dao = new KaryawanDAO();

        dao.insert(k);


        for(Karyawan data : dao.getAll()){
            System.out.println(data);
        }

    }
}

