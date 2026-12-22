package controlmigracion; // Paquete donde se encuentra la clase

import javax.swing.*; // Importa las clases de javax.swing para construir la interfaz gráfica
import java.awt.*; // Importa las clases de java.awt para manejar componentes gráficos
import java.awt.event.*; // Importa las clases de java.awt.event para manejar eventos
import java.sql.*; // Importa las clases de java.sql para interactuar con la base de datos

// Definición de la clase NuevoPasajero que extiende de JInternalFrame (ventana interna)
public class NuevoPasajero extends JInternalFrame {

    // Componentes de la interfaz gráfica
    private JTextField txtNombre; // Campo de texto para ingresar el nombre del pasajero
    private JTextField txtNacionalidad; // Campo de texto para ingresar la nacionalidad del pasajero
    private JTextField txtPasaporte; // Campo de texto para ingresar el número de pasaporte del pasajero
    private JButton btnGuardar; // Botón para guardar los datos del nuevo pasajero

    // Conexión a la base de datos
    private Connection conexion; // Objeto para establecer la conexión a la base de datos

    // Constructor de la clase NuevoPasajero
    public NuevoPasajero() {
        initComponents(); // Inicializa los componentes de la interfaz
        conectarBaseDatos(); // Establece la conexión a la base de datos
    }

    // Método para inicializar los componentes de la interfaz gráfica
    private void initComponents() {
        setTitle("Nuevo Pasajero"); // Establece el título de la ventana interna
        setClosable(true); // Permite cerrar la ventana interna
        setResizable(false); // No permite redimensionar la ventana

        JLabel lblNombre = new JLabel("Nombre:"); // Etiqueta para el campo de nombre
        JLabel lblNacionalidad = new JLabel("Nacionalidad:"); // Etiqueta para el campo de nacionalidad
        JLabel lblPasaporte = new JLabel("N° Pasaporte:"); // Etiqueta para el campo de pasaporte

        txtNombre = new JTextField(20); // Campo de texto para ingresar el nombre del pasajero
        txtNacionalidad = new JTextField(20); // Campo de texto para ingresar la nacionalidad del pasajero
        txtPasaporte = new JTextField(20); // Campo de texto para ingresar el número de pasaporte del pasajero
        btnGuardar = new JButton("Guardar"); // Botón para guardar los datos del nuevo pasajero

        JPanel panelCampos = new JPanel(new GridLayout(3, 2, 5, 5)); // Panel para organizar los campos en una cuadrícula
        panelCampos.add(lblNombre); // Agrega la etiqueta de nombre al panel
        panelCampos.add(txtNombre); // Agrega el campo de nombre al panel
        panelCampos.add(lblNacionalidad); // Agrega la etiqueta de nacionalidad al panel
        panelCampos.add(txtNacionalidad); // Agrega el campo de nacionalidad al panel
        panelCampos.add(lblPasaporte); // Agrega la etiqueta de pasaporte al panel
        panelCampos.add(txtPasaporte); // Agrega el campo de pasaporte al panel

        JPanel panelBoton = new JPanel(); // Panel para el botón de guardar
        panelBoton.add(btnGuardar); // Agrega el botón de guardar al panel

        JPanel panelPrincipal = new JPanel(); // Panel principal que contiene todos los componentes
        panelPrincipal.setLayout(new BorderLayout()); // Establece el diseño del panel principal como BorderLayout
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // Establece un borde vacío al panel principal
        panelPrincipal.add(panelCampos, BorderLayout.CENTER); // Agrega el panel de campos al centro del panel principal
        panelPrincipal.add(panelBoton, BorderLayout.SOUTH); // Agrega el panel de botón en la parte inferior del panel principal

        getContentPane().add(panelPrincipal); // Agrega el panel principal al contenido de la ventana

        pack(); // Ajusta automáticamente el tamaño de la ventana para que todos los componentes sean visibles

        // Agregar acción al botón Guardar
        btnGuardar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                btnGuardarActionPerformed(evt); // Método para manejar el evento de clic en el botón Guardar
            }
        });
    }

    // Método para establecer la conexión a la base de datos
    private void conectarBaseDatos() {
        conexion = Conexion.conectar(); // Establece la conexión utilizando el método estático de la clase Conexion
        if (conexion == null) {
            JOptionPane.showMessageDialog(this, "No se pudo conectar a la base de datos", "Error", JOptionPane.ERROR_MESSAGE);
            dispose(); // Cierra la ventana interna si no se puede conectar a la base de datos
        }
    }

    // Método para guardar los datos del nuevo pasajero en la base de datos
    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {
        String nombre = txtNombre.getText().trim(); // Obtiene el nombre ingresado y elimina espacios en blanco al inicio y al final
        String nacionalidad = txtNacionalidad.getText().trim(); // Obtiene la nacionalidad ingresada y elimina espacios en blanco al inicio y al final
        String pasaporte = txtPasaporte.getText().trim(); // Obtiene el número de pasaporte ingresado y elimina espacios en blanco al inicio y al final

        try {
            // Preparar la sentencia SQL para insertar el nuevo pasajero en la tabla
            String sql = "INSERT INTO tb_regis (nombre, nacionalidad, numero_pasaporte) VALUES (?, ?, ?)";
            PreparedStatement pstmt = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS); // Se prepara la sentencia SQL para poder obtener las claves generadas automáticamente
            pstmt.setString(1, nombre); // Establece el nombre del pasajero en la primera posición de la sentencia preparada
            pstmt.setString(2, nacionalidad); // Establece la nacionalidad del pasajero en la segunda posición de la sentencia preparada
            pstmt.setString(3, pasaporte); // Establece el número de pasaporte del pasajero en la tercera posición de la sentencia preparada

            // Ejecutar la sentencia SQL
            pstmt.executeUpdate(); // Ejecuta la sentencia SQL para insertar el nuevo pasajero en la base de datos

            // Obtener el ID generado automáticamente
            ResultSet generatedKeys = pstmt.getGeneratedKeys(); // Obtiene las claves generadas automáticamente al insertar el registro
            if (generatedKeys.next()) { // Verifica si hay una clave generada
                int idGenerado = generatedKeys.getInt(1); // Obtiene el valor de la clave generada
                JOptionPane.showMessageDialog(this, "Pasajero guardado correctamente con ID: " + idGenerado, "Éxito", JOptionPane.INFORMATION_MESSAGE); // Muestra un mensaje de éxito con el ID del pasajero guardado
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo obtener el ID del pasajero guardado", "Error", JOptionPane.ERROR_MESSAGE); // Muestra un mensaje de error si no se pudo obtener el ID del pasajero guardado
            }

            reiniciarCampos(); // Llama al método para reiniciar los campos después de guardar un pasajero
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al guardar el pasajero en la base de datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE); // Muestra un mensaje de error si ocurre una excepción SQL al guardar el pasajero
        }
    }

    // Método para reiniciar los campos después de guardar un pasajero
    private void reiniciarCampos() {
        txtNombre.setText(""); // Establece el texto del campo de nombre como vacío
        txtNacionalidad.setText(""); // Establece el texto del campo de nacionalidad como vacío
        txtPasaporte.setText(""); // Establece el texto del campo de pasaporte como vacío
    }
}
