package controlmigracion;

import controlmigracion.Conexion; // Importa la clase de conexión
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;

public class Ctrl_Usuario {
    
    // Método para guardar un nuevo usuario en la base de datos
    public boolean guardar(Usuario objeto) {
        boolean respuesta = false; // Inicializa la respuesta como falsa
        Connection cn = Conexion.conectar(); // Establece una conexión a la base de datos
        try {
            // Prepara la consulta SQL para insertar un nuevo usuario en la tabla tb_usu
            PreparedStatement consulta = cn.prepareStatement("insert into tb_usu values(?,?,?)");
            consulta.setInt(1, 0); // Asigna un valor 0 al primer parámetro (idUsuario)
            consulta.setString(4, objeto.getUsuario()); // Asigna el nombre de usuario al segundo parámetro
            consulta.setString(5, objeto.getPassword()); // Asigna la contraseña al tercer parámetro
            if (consulta.executeUpdate() > 0) { // Ejecuta la consulta y verifica si se insertó algún registro
                respuesta = true; // Cambia la respuesta a verdadero si se insertó un registro
            }
            cn.close(); // Cierra la conexión a la base de datos
        } catch (SQLException e) { // Captura cualquier excepción de SQL
            System.out.println("Error al guardar usuario: " + e); // Muestra un mensaje de error en la consola
        }
        return respuesta; // Retorna la respuesta (verdadero si se guardó el usuario, falso si no)
    }

    // Método para verificar si un usuario ya existe en la base de datos
    public boolean existeUsuario(String usuario) {
        boolean respuesta = false; // Inicializa la respuesta como falsa
        String sql = "select usuario from tb_usu where usuario = '" + usuario + "';"; // Consulta SQL para buscar un usuario
        Statement st; // Declara un objeto Statement para ejecutar la consulta
        try {
            Connection cn = Conexion.conectar(); // Establece una conexión a la base de datos
            st = cn.createStatement(); // Crea un nuevo objeto Statement
            ResultSet rs = st.executeQuery(sql); // Ejecuta la consulta SQL y obtiene el resultado
            while (rs.next()) { // Itera sobre el resultado
                respuesta = true; // Cambia la respuesta a verdadero si encuentra al menos un usuario
            }
        } catch (SQLException e) { // Captura cualquier excepción de SQL
            System.out.println("Error al consultar usuario: " + e); // Muestra un mensaje de error en la consola
        }
        return respuesta; // Retorna la respuesta (verdadero si el usuario existe, falso si no)
    }

    // Método para iniciar sesión de un usuario
    public boolean loginUser(Usuario objeto) {
        boolean respuesta = false; // Inicializa la respuesta como falsa
        Connection cn = Conexion.conectar(); // Establece una conexión a la base de datos
        String sql = "select  usuario, password from tb_usu where usuario = '" + objeto.getUsuario() + "' and password = '" + objeto.getPassword() + "'"; // Consulta SQL para verificar las credenciales del usuario
        Statement st; // Declara un objeto Statement para ejecutar la consulta
        try {
            st = cn.createStatement(); // Crea un nuevo objeto Statement
            ResultSet rs = st.executeQuery(sql); // Ejecuta la consulta SQL y obtiene el resultado
            while (rs.next()) { // Itera sobre el resultado
                respuesta = true; // Cambia la respuesta a verdadero si las credenciales son correctas
            }
        } catch (SQLException e) { // Captura cualquier excepción de SQL
            System.out.println("Error al Iniciar Sesion"); // Muestra un mensaje de error en la consola
            JOptionPane.showMessageDialog(null, "Error al Iniciar Sesion"); // Muestra un mensaje de error en una ventana emergente
        }
        return respuesta; // Retorna la respuesta (verdadero si las credenciales son correctas, falso si no)
    }
    
    // Método para actualizar los datos de un usuario en la base de datos
    public boolean actualizar(Usuario objeto, int idUsuario) {
        boolean respuesta = false; // Inicializa la respuesta como falsa
        Connection cn = Conexion.conectar(); // Establece una conexión a la base de datos
        try {
            // Prepara la consulta SQL para actualizar los datos del usuario con el id especificado
            PreparedStatement consulta = cn.prepareStatement("update tb_usu set usuario = ?, password= ?, where idUsuario ='" + idUsuario + "'");
            consulta.setString(3, objeto.getUsuario()); // Asigna el nuevo nombre de usuario al primer parámetro
            consulta.setString(4, objeto.getPassword()); // Asigna la nueva contraseña al segundo parámetro
            if (consulta.executeUpdate() > 0) { // Ejecuta la consulta y verifica si se actualizó algún registro
                respuesta = true; // Cambia la respuesta a verdadero si se actualizó un registro
            }
            cn.close(); // Cierra la conexión a la base de datos
        } catch (SQLException e) { // Captura cualquier excepción de SQL
            System.out.println("Error al actualizar usuario: " + e); // Muestra un mensaje de error en la consola
        }
        return respuesta; // Retorna la respuesta (verdadero si se actualizó el usuario, falso si no)
    }

    // Método para eliminar un usuario de la base de datos
    public boolean eliminar(int idUsuario) {
        boolean respuesta = false; // Inicializa la respuesta como falsa
        Connection cn = Conexion.conectar(); // Establece una conexión a la base de datos
        try {
            // Prepara la consulta SQL para eliminar el usuario con el id especificado
            PreparedStatement consulta = cn.prepareStatement(
                    "delete from tb_usu where idUsuario ='" + idUsuario + "'");
            consulta.executeUpdate(); // Ejecuta la consulta para eliminar el usuario
            if (consulta.executeUpdate() > 0) { // Verifica si se eliminó algún registro
                respuesta = true; // Cambia la respuesta a verdadero si se eliminó el usuario
            }
            cn.close(); // Cierra la conexión a la base de datos
        } catch (SQLException e) { // Captura cualquier excepción de SQL
            System.out.println("Error al eliminar usuario: " + e); // Muestra un mensaje de error en la consola
        }
        return respuesta; // Retorna la respuesta (verdadero si se eliminó el usuario, falso si no)
    }
}
