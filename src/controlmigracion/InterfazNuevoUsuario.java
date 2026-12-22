package controlmigracion;

// Importaciones necesarias
import javax.swing.*; // Importar clases de Swing para la interfaz gráfica
import java.awt.*; // Importar AWT para configurar el aspecto de la ventana
import java.awt.event.*; // Importar clases de eventos
import java.sql.*; // Importar clases para interactuar con la base de datos

// Clase InterfazNuevoUsuario que extiende JInternalFrame para crear un marco interno en la interfaz
public class InterfazNuevoUsuario extends JInternalFrame {

    // Componentes de la interfaz gráfica
    private JTextField txtUsuario; // Campo de texto para ingresar el nombre de usuario
    private JPasswordField txtContrasena; // Campo de texto para ingresar la contraseña
    private JButton btnGuardar; // Botón para guardar los datos del nuevo usuario

    // Conexión a la base de datos
    private Connection conexion;

    // Constructor de la clase
    public InterfazNuevoUsuario() {
        initComponents(); // Inicializa los componentes de la interfaz
        conectarBaseDatos(); // Establece la conexión a la base de datos
    }

    // Método para inicializar los componentes de la interfaz gráfica
    private void initComponents() {
        setTitle("Nuevo Usuario"); // Establece el título del marco interno
        setClosable(true); // Permite cerrar el marco interno
        setResizable(false); // No permite cambiar el tamaño del marco interno

        // Etiquetas y campos de texto para ingresar usuario y contraseña
        JLabel lblUsuario = new JLabel("Usuario:");
        JLabel lblContrasena = new JLabel("Contraseña:");
        txtUsuario = new JTextField(20); // Campo de texto para el usuario
        txtContrasena = new JPasswordField(20); // Campo de texto para la contraseña
        btnGuardar = new JButton("Guardar"); // Botón para guardar el nuevo usuario

        // Panel para organizar los campos de texto y etiquetas
        JPanel panelCampos = new JPanel(new GridLayout(2, 2, 5, 5));
        panelCampos.add(lblUsuario);
        panelCampos.add(txtUsuario);
        panelCampos.add(lblContrasena);
        panelCampos.add(txtContrasena);

        // Panel para organizar el botón de guardar
        JPanel panelBoton = new JPanel();
        panelBoton.add(btnGuardar);

        // Panel principal que contiene todos los componentes
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BorderLayout());
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // Borde vacío para espacio
        panelPrincipal.add(panelCampos, BorderLayout.CENTER); // Agregar panel de campos
        panelPrincipal.add(panelBoton, BorderLayout.SOUTH); // Agregar panel de botón

        getContentPane().add(panelPrincipal); // Agregar panel principal al contenido del marco interno

        pack(); // Ajusta el tamaño del marco interno automáticamente

        // Agregar acción al botón Guardar
        btnGuardar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                btnGuardarActionPerformed(evt); // Método para manejar el evento de clic en el botón Guardar
            }
        });
    }

    // Método para establecer la conexión a la base de datos
    private void conectarBaseDatos() {
        conexion = Conexion.conectar(); // Establece la conexión utilizando el método de la clase Conexion
        if (conexion == null) { // Verifica si la conexión es nula
            JOptionPane.showMessageDialog(this, "No se pudo conectar a la base de datos", "Error", JOptionPane.ERROR_MESSAGE);
            dispose(); // Cerrar el JInternalFrame si no se puede conectar a la base de datos
        }
    }

    // Método para guardar los datos del nuevo usuario en la base de datos
    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {
        String usuario = txtUsuario.getText().trim(); // Obtener el texto del campo de usuario y eliminar espacios en blanco al inicio y al final
        String contrasena = new String(txtContrasena.getPassword()); // Obtener la contraseña como una cadena de caracteres

        if (usuario.isEmpty() || contrasena.isEmpty()) { // Verificar si el usuario o la contraseña están vacíos
            JOptionPane.showMessageDialog(this, "Por favor, complete todos los campos", "Error", JOptionPane.ERROR_MESSAGE);
            return; // Salir del método si algún campo está vacío
        }

        try {
            // Preparar la sentencia SQL para insertar el nuevo usuario en la tabla
            String sql = "INSERT INTO tb_usu (usuario, password) VALUES (?, ?)";
            PreparedStatement pstmt = conexion.prepareStatement(sql);
            pstmt.setString(1, usuario);
            pstmt.setString(2, contrasena);

            // Ejecutar la sentencia SQL
            pstmt.executeUpdate();

            JOptionPane.showMessageDialog(this, "Usuario creado exitosamente", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            reiniciarCampos(); // Reiniciar los campos después de guardar un usuario
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al crear el usuario en la base de datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Método para reiniciar los campos después de guardar un usuario
    private void reiniciarCampos() {
        txtUsuario.setText(""); // Establecer el campo de usuario en blanco
        txtContrasena.setText(""); // Establecer el campo de contraseña en blanco
    }
}
