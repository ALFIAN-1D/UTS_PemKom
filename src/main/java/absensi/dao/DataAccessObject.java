/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package absensi.dao;
import java.util.List;

/**
 *
 * @author Lenovo
 */

public interface DataAccessObject<T> {

    void insert(T data);

    void update(String id, T data);

    void delete(String id);

    List<T> getAll();

}



