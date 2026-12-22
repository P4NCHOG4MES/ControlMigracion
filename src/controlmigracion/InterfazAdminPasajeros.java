package controlmigracion;

// Importaciones necesarias
import javax.swing.*; // Importar clases de Swing para la interfaz gráfica
import javax.swing.table.DefaultTableModel; // Importar DefaultTableModel para manejar tablas
import java.awt.*; // Importar AWT para configurar el aspecto de la ventana
import java.awt.event.*; // Importar clases de eventos
import java.sql.*; // Importar clases para interactuar con la base de datos

// Clase InterfazAdminPasajeros que extiende JInternalFrame para crear un marco interno en la interfaz
public class InterfazAdminPasajeros extends JInternalFrame {

    // Declaración de componentes de la interfaz
    private JTable tablePasajeros; // Tabla para mostrar la lista de pasajeros
    private JScrollPane scrollPane; // Panel de desplazamiento para la tabla
    private JButton btnModificar; // Botón para modificar pasajeros
    private JButton btnEliminar; // Botón para eliminar pasajeros

    // Constructor de la interfaz de administración de pasajeros
    public InterfazAdminPasajeros() {
        initComponents(); // Inicializa los componentes de la interfaz
        cargarPasajerosDesdeBaseDeDatos(); // Carga la lista de pasajeros desde la base de datos
    }

    // Método para inicializar los componentes de la interfaz
    private void initComponents() {
        setTitle("Administrar Pasajeros"); // Establece el título del marco interno
        setClosable(true); // Permite cerrar el marco interno
        setResizable(true); // Permite cambiar el tamaño del marco interno
        setMaximizable(true); // Permite maximizar el marco interno
        setIconifiable(true); // Permite iconificar el marco interno
        setPreferredSize(new Dimension(600, 400)); // Establece el tamaño preferido del marco interno

        // Inicialización de la tabla y el panel de desplazamiento
        tablePasajeros = new JTable(); // Crea una nueva tabla
        scrollPane = new JScrollPane(tablePasajeros); // Crea un panel de desplazamiento para la tabla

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
        int filaSeleccionada = tablePasajeros.getSelectedRow(); // Obtiene la fila seleccionada en la tabla
        if (filaSeleccionada >= 0) {
            // Obtiene los datos del pasajero seleccionado
            String idPasajero = tablePasajeros.getValueAt(filaSeleccionada, 0).toString();
            String nombre = tablePasajeros.getValueAt(filaSeleccionada, 1).toString();
            String nacionalidad = tablePasajeros.getValueAt(filaSeleccionada, 2).toString();
            String pasaporte = tablePasajeros.getValueAt(filaSeleccionada, 3).toString();

            // Muestra ventanas de diálogo para ingresar los nuevos datos del pasajero
            String nuevoNombre = JOptionPane.showInputDialog(this, "Ingrese el nuevo nombre:", nombre);
            String nuevaNacionalidad = JOptionPane.showInputDialog(this, "Ingrese la nueva nacionalidad:", nacionalidad);
            String nuevoPasaporte = JOptionPane.showInputDialog(this, "Ingrese el nuevo número de pasaporte:", pasaporte);

            // Verifica que se ingresaron nuevos datos y los actualiza en la base de datos
            if (nuevoNombre != null && nuevaNacionalidad != null && nuevoPasaporte != null) {
                actualizarPasajeroEnBaseDeDatos(idPasajero, nuevoNombre, nuevaNacionalidad, nuevoPasaporte); // Actualiza el pasajero en la base de datos
                cargarPasajerosDesdeBaseDeDatos(); // Recarga la lista de pasajeros para reflejar los cambios
            }
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione un pasajero para modificar.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Método para manejar el evento de clic en el botón Eliminar
    private void btnEliminarActionPerformed(ActionEvent evt) {
        int filaSeleccionada = tablePasajeros.getSelectedRow(); // Obtiene la fila seleccionada en la tabla
        if (filaSeleccionada >= 0) {
            int confirmacion = JOptionPane.showConfirmDialog(this, "¿Estás seguro de que quieres eliminar este pasajero?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
            if (confirmacion == JOptionPane.YES_OPTION) {
                String idPasajero = tablePasajeros.getValueAt(filaSeleccionada, 0).toString();
                eliminarPasajeroEnBaseDeDatos(idPasajero); // Elimina el pasajero de la base de datos
                cargarPasajerosDesdeBaseDeDatos(); // Recarga la lista de pasajeros después de la eliminación
                JOptionPane.showMessageDialog(this, "Pasajero eliminado exitosamente.", "Pasajero Eliminado", JOptionPane.INFORMATION_MESSAGE);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Seleccione un pasajero para eliminar.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Método para cargar la lista de pasajeros desde la base de datos y mostrarla en la tabla
    private void cargarPasajerosDesdeBaseDeDatos() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("ID Pasajero");
        model.addColumn("Nombre");
        model.addColumn("Nacionalidad");
        model.addColumn("Número de Pasaporte");

        try (Connection conexion = Conexion.conectar()) {
            PreparedStatement statement = conexion.prepareStatement("SELECT * FROM tb_regis");
            ResultSet rs = statement.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("nacionalidad"),
                    rs.getString("numero_pasaporte")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar los pasajeros desde la base de datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

        tablePasajeros.setModel(model);
    }

    // Método para actualizar un pasajero en la base de datos
    private void actualizarPasajeroEnBaseDeDatos(String idPasajero, String nuevoNombre, String nuevaNacionalidad, String nuevoPasaporte) {
        try (Connection conexion = Conexion.conectar()) {
            PreparedStatement statement = conexion.prepareStatement("UPDATE tb_regis SET nombre = ?, nacionalidad = ?, numero_pasaporte = ? WHERE id = ?");
            statement.setString(1, nuevoNombre);
            statement.setString(2, nuevaNacionalidad);
            statement.setString(3, nuevoPasaporte);
            statement.setInt(4, Integer.parseInt(idPasajero));
            statement.executeUpdate(); // Ejecuta la actualización en la base de datos
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al actualizar el pasajero en la base de datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Método para eliminar un pasajero de la base de datos
    private void eliminarPasajeroEnBaseDeDatos(String idPasajero) {
        try (Connection conexion = Conexion.conectar()) {
            PreparedStatement statement = conexion.prepareStatement("DELETE FROM tb_regis WHERE id = ?");
            statement.setInt(1, Integer.parseInt(idPasajero));
            statement.executeUpdate(); // Ejecuta la eliminación en la base de datos
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al eliminar el pasajero de la base de datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Método main para ejecutar la interfaz de administración de pasajeros
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                InterfazAdminPasajeros interfaz = new InterfazAdminPasajeros();
                interfaz.setVisible(true); // Hace visible la interfaz
            }
        });
    }
}
