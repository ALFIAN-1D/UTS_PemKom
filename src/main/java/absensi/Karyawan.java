/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package absensi;

/**
 *
 * @author Lenovo
 */
public class Karyawan {

    private String uidRfid;
    private String idKaryawan;
    private String namaLengkap;
    private String jabatan;
    private String no_hp;

    public Karyawan(){
        
    }
    
    public Karyawan(String uidRfid, String idKaryawan, String namaLengkap, String jabatan) {
        this.uidRfid = uidRfid;
        this.idKaryawan = idKaryawan;
        this.namaLengkap = namaLengkap;
        this.jabatan = jabatan;
        this.no_hp = no_hp;
    }

    public String getJabatan() {
        return jabatan;
    }

    public void setJabatan(String departemen) {
        this.jabatan = jabatan;
    }

    public String getUidRfid() {
        return uidRfid;
    }

    public void setUidRfid(String uidRfid) {
        this.uidRfid = uidRfid;
    }

    public String getIdKaryawan() {
        return idKaryawan;
    }

    public void setIdKaryawan(String idKaryawan) {
        this.idKaryawan = idKaryawan;
    }

    public String getNamaLengkap() {
        return namaLengkap;
    }

    public void setNamaLengkap(String namaLengkap) {
        this.namaLengkap = namaLengkap;
    }
    
    public String getNo_Hp(String no_hp) {
        return no_hp;
    }
    
    public void setNo_Hp(String no_hp) {
        this.setNo_Hp(no_hp);
    }

    @Override
    public String toString() {
        return "Karyawan{" + 
                "uidRfid=" + uidRfid + 
                ", idKaryawan=" + idKaryawan + 
                ", namaLengkap=" + namaLengkap + 
                ", jabatan=" + jabatan + 
                ", no_hp=" + no_hp + '}';
    }
    
    
}
