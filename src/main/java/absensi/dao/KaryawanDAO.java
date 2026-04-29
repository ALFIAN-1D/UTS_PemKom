/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package absensi.dao;
import absensi.Karyawan;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Lenovo
 */




public class KaryawanDAO implements DataAccessObject<Karyawan>{

    private List<Karyawan> daftarKaryawan =
            new ArrayList<>();


    @Override
    public void insert(Karyawan karyawan){

        daftarKaryawan.add(karyawan);

        System.out.println("Data karyawan berhasil disimpan");
    }


    @Override
    public void update(String id, Karyawan data){

        for(int i=0; i<daftarKaryawan.size(); i++){

            if(daftarKaryawan.get(i)
               .getIdKaryawan().equals(id)){

                daftarKaryawan.set(i,data);

                System.out.println("Data berhasil diupdate");
            }
        }

    }


    @Override
    public void delete(String id){

        daftarKaryawan.removeIf(
            k -> k.getIdKaryawan().equals(id)
        );

        System.out.println("Data dihapus");
    }


    @Override
    public List<Karyawan> getAll(){

        return daftarKaryawan;
    }

}

