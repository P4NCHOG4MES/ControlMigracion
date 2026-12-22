package controlmigracion;

// Importaciones necesarias
import javax.swing.*; // Importar clases de Swing para la interfaz gráfica
import javax.swing.table.DefaultTableModel; // Importar DefaultTableModel para manejar tablas
import java.awt.*; // Importar AWT para configurar el aspecto de la ventana
import java.awt.event.*; // Importar clases de eventos
import java.sql.*; // Importar clases para interactuar con la base de datos

// Clase InterfazAdminUsuarios que extiende JInternalFrame para crear un marco interno en la interfaz
public class InterfazAdminUsuarios extends JInternalFrame {

    // Declaración de componentes de la interfaz
    private JTable tableUsuarios; // Tabla para mostrar la lista de usuarios
    private JScrollPane scrollPane; // Panel de desplazamiento para la tabla
    private JButton btnModificar; // Botón para modificar usuarios
    private JButton btnEliminar; // Botón para eliminar usuarios

    // Constructor de la interfaz de administración de usuarios
    public InterfazAdminUsuarios() {
        initComponents(); // Inicializa los componentes de la interfaz
        cargarUsuariosDesdeBaseDeDatos(); // Carga la lista de usuarios desde la base de datos
    }

    // Método para inicializar los componentes de la interfaz
    private void initComponents() {
        setTitle("Administrar Usuarios"); // Establece el título del marco interno
        setClosable(true); // Permite cerrar el marco interno
        setResizable(true); // Permite cambiar el tamaño del marco interno
        setMaximizable(true); // Permite maximizar el marco interno
        setIconifiable(true); // Permite iconificar el marco interno
        setPreferredSize(new Dimension(600, 400)); // Establece el tamaño preferido del marco interno

        // Inicialización de la tabla y el panel de desplazamiento
        tableUsuarios = new JTable(); // Crea una nueva tabla
        scrollPane = new JScrollPane(tableUsuarios); // Crea un panel de desplazamiento para la tabla

        // Inicialización de los botones Modificar y Eliminar
        btnModificar = new JButton("Modificar"); // Crea un nuevo botón con etiqueta "Modificar"
        btnModificar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                btnModificarActionPerformed(evt); // Método para manejar el evento de clic en el botón Modificar
            }
        });

        btnEliminar = new JButton("Eliminar"); // Crea un nuevo botón con etiqueta "Eliminar"
        btnEliminar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                btnEliminarActionPerformed(evt); // Método para manejar el evento de clic en el botón Eliminar
            }
        });

        // Configuración del diseño de la interfaz usando GroupLayout
        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addComponent(scrollPane, GroupLayout.DEFAULT_SIZE, 576, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnModificar)
                        .addGap(18, 18, 18)
                        .addComponent(btnEliminar)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(scrollPane, GroupLayout.PREFERRED_SIZE, 300, GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(btnModificar)
                    .addComponent(btnEliminar))
                .addContainerGap(29, Short.MAX_VALUE))
        );

        pack(); // Empaqueta todos los componentes para mostrarlos correctamente
    }

    // Método para manejar el evento de clic en el botón Modificar
    private void btnModificarActionPerformed(ActionEvent evt) {
        int filaSeleccionada = tableUsuarios.getSelectedRow(); // Obtiene la fila seleccionada en la tabla
        if (filaSeleccionada >= 0) {
            // Obtiene los datos del usuario seleccionado
            String idUsuario = tableUsuarios.getValueAt(filaSeleccionada, 0).toString();
            String usuario = tableUsuarios.getValueAt(filaSeleccionada, 1).toString();
            String contrasena = tableUsuarios.getValueAt(filaSeleccionada, 2).toString();

            // Muestra ventanas de diálogo para ingresar los nuevos datos de usuario
            String nuevoUsuario = JOptionPane.showInputDialog(this, "Ingrese el nuevo usuario:", usuario);
            String nuevaContrasena = JOptionPane.showInputDialog(this, "Ingrese la nueva contraseña:", contrasena);

            // Verifica que se ingresaron nuevos datos y los actualiza en la base de datos
            if (nuevoUsuario != null && nuevaContrasena != null) {
                actualizarUsuarioEnBaseDeDatos(idUsuario, nuevoUsuario, nuevaContrasena); // Actualiza el usuario en la base de datos
                cargarUsuariosDesdeBaseDeDatos(); // Recarga la lista de usuarios para reflejar los cambios
            }
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione un usuario para modificar.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Método para manejar el evento de clic en el botón Eliminar
    private void btnEliminarActionPerformed(ActionEvent evt) {
        int filaSeleccionada = tableUsuarios.getSelectedRow(); // Obtiene la fila seleccionada en la tabla
        if (filaSeleccionada >= 0) {
            int confirmacion = JOptionPane.showConfirmDialog(this, "¿Estás seguro de que quieres eliminar este usuario?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
            if (confirmacion == JOptionPane.YES_OPTION) {
                String idUsuario = tableUsuarios.getValueAt(filaSeleccionada, 0).toString();
                eliminarUsuarioEnBaseDeDatos(idUsuario); // Elimina el usuario de la base de datos
                cargarUsuariosDesdeBaseDeDatos(); // Recarga la lista de usuarios después de la eliminación
                JOptionPane.showMessageDialog(this, "Usuario eliminado exitosamente.", "Usuario Eliminado", JOptionPane.INFORMATION_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione un usuario para eliminar.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Método para cargar la lista de usuarios desde la base de datos y mostrarla en la tabla
    private void cargarUsuariosDesdeBaseDeDatos() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID Usuario");
        model.addColumn("Usuario");
        model.addColumn("Contraseña");

        try (Connection conexion = Conexion.conectar()) {
            PreparedStatement statement = conexion.prepareStatement("SELECT * FROM tb_usu");
            ResultSet rs = statement.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{rs.getInt("idUsuario"), rs.getString("usuario"), rs.getString("password")});
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar los usuarios desde la base de datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

        tableUsuarios.setModel(model);
    }

    // Método para actualizar un usuario en la base de datos
    private void actualizarUsuarioEnBaseDeDatos(String idUsuario, String nuevoUsuario, String nuevaContrasena) {
        try (Connection conexion = Conexion.conectar()) {
            PreparedStatement statement = conexion.prepareStatement("UPDATE tb_usu SET usuario = ?, password = ? WHERE idUsuario = ?");
            statement.setString(1, nuevoUsuario);
            statement.setString(2, nuevaContrasena);
            statement.setInt(3, Integer.parseInt(idUsuario));
            statement.executeUpdate(); // Ejecuta la actualización en la base de datos
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al actualizar el usuario en la base de datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Método para eliminar un usuario de la base de datos
    private void eliminarUsuarioEnBaseDeDatos(String idUsuario) {
        try (Connection conexion = Conexion.conectar()) {
            PreparedStatement statement = conexion.prepareStatement("DELETE FROM tb_usu WHERE idUsuario = ?");
            statement.setInt(1, Integer.parseInt(idUsuario));
            statement.executeUpdate(); // Ejecuta la eliminación en la base de datos
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al eliminar el usuario de la base de datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Método main para ejecutar la interfaz de administración de usuarios
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                InterfazAdminUsuarios interfaz = new InterfazAdminUsuarios();
                interfaz.setVisible(true); // Hace visible la interfaz
            }
        });
    }
}
