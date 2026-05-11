package ni.edu.uam.config;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    public static Connection conectar(){
        Connection con = null;
        try{
            String url="jdbc:sqlserver://localhost:1433;databaseName=tienda; encrypt=true; trustServerCertificate=true";
            String user="sa";
            String pw="123";
            con= DriverManager.getConnection(url,user,pw);
            System.out.println("Conectado a la basede datos");
        }catch (SQLException e){
            System.out.printf("SQLSATE (%s): %s\n",e.getSQLState(),e.getMessage());
        }catch (Exception e){
            System.out.println("Error al conectar: "+e.getMessage());
            
        }
        return con;
        
    }
}
