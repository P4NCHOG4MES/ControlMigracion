package controlmigracion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    // Método para establecer una conexión con la base de datos local
    public static Connection conectar() {
        try {
            // Establece la conexión utilizando el controlador JDBC de MySQL
            Connection cn = DriverManager.getConnection("jdbc:mysql://localhost/registro_de_migracion", "root", "");
            return cn; // Retorna la conexión establecida
        } catch (SQLException e) {
            // Captura y maneja cualquier excepción que ocurra durante la conexión
            System.out.println("Error en la conexion local " + e);
        }
        return null; // Retorna null si no se pudo establecer la conexión
    }
}
