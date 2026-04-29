/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package absensi.dao;
import absensi.LogAbsensi;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Lenovo
 */


public class LogAbsensiDAO
implements DataAccessObject<LogAbsensi>{

    private List<LogAbsensi> daftarLog =
            new ArrayList<>();


    @Override
    public void insert(LogAbsensi log){
        daftarLog.add(log);
    }


    @Override
    public void update(String id, LogAbsensi data){

        for(int i=0;i<daftarLog.size();i++){

            if(daftarLog.get(i)
              .getIdLog().equals(id)){

                daftarLog.set(i,data);
            }

        }

    }


    @Override
    public void delete(String id){

        daftarLog.removeIf(
          l->l.getIdLog().equals(id)
        );

    }


    @Override
    public List<LogAbsensi> getAll(){
        return daftarLog;
    }

}

