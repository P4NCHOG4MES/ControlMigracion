package controlmigracion; // Paquete donde se encuentra la clase

// Definición de la clase Usuario
public class Usuario {

    // Atributos de la clase Usuario
    private int idUsuario; // ID del usuario
    private String usuario; // Nombre de usuario
    private String password; // Contraseña del usuario

    // Constructor vacío de la clase Usuario
    public Usuario() {
        // Inicializa los atributos con valores predeterminados
        this.idUsuario = 0; // ID del usuario inicializado a 0
        this.usuario = ""; // Nombre de usuario inicializado como una cadena vacía
        this.password = ""; // Contraseña inicializada como una cadena vacía
    }

    // Métodos getter y setter para acceder y modificar los atributos de la clase Usuario

    // Método getter para obtener el ID del usuario
    public int getIdUsuario() {
        return idUsuario; // Devuelve el ID del usuario
    }

    // Método setter para establecer el ID del usuario
    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario; // Establece el ID del usuario con el valor proporcionado
    }

    // Método getter para obtener el nombre de usuario
    public String getUsuario() {
        return usuario; // Devuelve el nombre de usuario
    }

    // Método setter para establecer el nombre de usuario
    public void setUsuario(String usuario) {
        this.usuario = usuario; // Establece el nombre de usuario con el valor proporcionado
    }

    // Método getter para obtener la contraseña del usuario
    public String getPassword() {
        return password; // Devuelve la contraseña del usuario
    }

    // Método setter para establecer la contraseña del usuario
    public void setPassword(String password) {
        this.password = password; // Establece la contraseña del usuario con el valor proporcionado
    }

}
