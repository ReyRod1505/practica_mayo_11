package ni.edu.uam.config;

import java.net.ConnectException;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLOutput;

public class Conexion {
    public static Connection conecar(){
        Connection con = null;
        try {
            String url = "jdbc:sqlserver://localhost:1433;databaseName=tienda; encrypt=true; trustServerCertificate=true";
            String user = "R_Rod15";
            String pw = "123456";

            con = DriverManager.getConnection(url, user, pw);
            System.out.println("Conectado a la base de datos");
        }catch (java.sql.SQLException e){
            System.out.println("SQLSTATE (%S): $S\n", e.getSQLState(),e.getMessage());
        }catch (Exception e){
            System.out.println("Error al conectar: " + e.getMessage());
        }

    }
}
