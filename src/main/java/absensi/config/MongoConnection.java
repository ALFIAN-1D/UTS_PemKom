/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package absensi.config;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

/**
 *
 * @author Lenovo
 */

public class MongoConnection {

    private static MongoDatabase database;

    public static MongoDatabase connect() {

        try {

            MongoClient client =
                MongoClients.create(
                    "mongodb://localhost:27017"
                );

            database =
                client.getDatabase("db_absensi");

            System.out.println(
              "Koneksi MongoDB berhasil"
            );

        }

        catch(Exception e){

            System.out.println(
             "Koneksi gagal: " +
             e.getMessage()
            );

        }

        return database;

    }

}

