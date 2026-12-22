package controlmigracion; // Paquete donde se encuentra la clase

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.text.SimpleDateFormat;

public class VisualizadorRegistros extends JFrame {

    // Componentes de la interfaz gráfica
    private JTable tableRegistros; // Tabla para mostrar los registros
    private JComboBox<String> comboBoxFiltro; // ComboBox para filtrar los registros por tipo
    private JButton btnFiltrar; // Botón para aplicar el filtro

    // Conexión a la base de datos
    private Connection conexion;

    // JDesktopPane para manejar los JInternalFrames
    private JDesktopPane desktopPane;

    // Constructor de la clase
    public VisualizadorRegistros(Connection conexion) {
        this.conexion = conexion; // Establece la conexión a la base de datos
        initComponents(); // Inicializa los componentes de la interfaz
        cargarRegistros(); // Carga los registros desde la base de datos
    }

    // Método para inicializar los componentes de la interfaz gráfica
    private void initComponents() {
        setTitle("Visualizador de Registros"); // Establece el título de la ventana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Define el comportamiento al cerrar la ventana

        // Barra de menú
        JMenuBar menuBar = new JMenuBar();
        setJMenuBar(menuBar);

        JMenu menu = new JMenu("Opciones"); // Menú de opciones
        menuBar.add(menu);

        JMenuItem menuItem = new JMenuItem("Abrir Registro Entrada/Salida"); // Elemento de menú para abrir el registro de entrada/salida
        menu.add(menuItem);

        // Acción para abrir el registro de entrada/salida
        menuItem.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                abrirRegistroEntradaSalida(); // Método para abrir el registro de entrada/salida
            }
        });

        // JDesktopPane para manejar los JInternalFrames
        desktopPane = new JDesktopPane();
        getContentPane().add(desktopPane, BorderLayout.CENTER);

        // Panel para el filtro
        JPanel panelFiltro = new JPanel();
        comboBoxFiltro = new JComboBox<>(new String[]{"Todos", "Entradas", "Salidas"}); // ComboBox para seleccionar el tipo de filtro
        btnFiltrar = new JButton("Filtrar"); // Botón para aplicar el filtro
        panelFiltro.add(comboBoxFiltro);
        panelFiltro.add(btnFiltrar);

        // Tabla para mostrar los registros
        tableRegistros = new JTable();
        JScrollPane scrollPane = new JScrollPane(tableRegistros);

        // Establece el diseño y agrega los componentes a la ventana
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(panelFiltro, BorderLayout.NORTH);
        getContentPane().add(scrollPane, BorderLayout.CENTER);

        pack(); // Ajusta automáticamente el tamaño de la ventana

        // Acción para aplicar el filtro
        btnFiltrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                cargarRegistros(); // Método para cargar los registros según el filtro seleccionado
            }
        });
    }

    // Método para cargar los registros desde la base de datos
    private void cargarRegistros() {
        String filtro = (String) comboBoxFiltro.getSelectedItem(); // Obtiene el tipo de filtro seleccionado
        String sql = "SELECT nombre, hora, fecha, registro FROM registro_de_datos"; // Consulta SQL para seleccionar todos los registros

        // Agrega condicionales según el tipo de filtro seleccionado
        if (filtro.equals("Salidas")) {
            sql += " WHERE registro = 'Salida'"; // Filtro para mostrar solo salidas
        } else if (filtro.equals("Entradas")) {
            sql += " WHERE registro = 'Entrada'"; // Filtro para mostrar solo entradas
        }

        DefaultTableModel model = new DefaultTableModel(); // Modelo de tabla para almacenar los registros
        model.addColumn("Nombre"); // Columna para el nombre
        model.addColumn("Hora"); // Columna para la hora
        model.addColumn("Fecha"); // Columna para la fecha
        model.addColumn("Registro"); // Columna para el tipo de registro

        try (Statement statement = conexion.createStatement();
             ResultSet rs = statement.executeQuery(sql)) { // Ejecuta la consulta SQL
            while (rs.next()) { // Itera sobre los resultados de la consulta
                // Agrega cada registro como una fila en el modelo de tabla
                model.addRow(new Object[]{rs.getString("nombre"), rs.getTime("hora"), rs.getDate("fecha"), rs.getString("registro")});
            }
        } catch (SQLException e) {
            // Manejo de excepciones si ocurre algún error al cargar los registros desde la base de datos
            JOptionPane.showMessageDialog(this, "Error al cargar los registros desde la base de datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

        tableRegistros.setModel(model); // Establece el modelo de tabla en la tabla
    }

    // Método para abrir el registro de entrada/salida en un JInternalFrame
    private void abrirRegistroEntradaSalida() {
        RegistroEntradaSalida registro = new RegistroEntradaSalida(conexion); // Crea una instancia del registro de entrada/salida
        JInternalFrame internalFrame = new JInternalFrame("Registro de Entrada/Salida", true, true, true, true); // Crea un JInternalFrame
        internalFrame.add(registro.getContentPane()); // Agrega el contenido del registro de entrada/salida al JInternalFrame
        internalFrame.pack(); // Ajusta automáticamente el tamaño del JInternalFrame
        desktopPane.add(internalFrame); // Agrega el JInternalFrame al JDesktopPane
        internalFrame.setVisible(true); // Hace visible el JInternalFrame
    }

    // Método main para ejecutar la aplicación
    public static void main(String[] args) {
        Connection conexion = Conexion.conectar(); // Establece la conexión a la base de datos
        if (conexion == null) { // Verifica si la conexión es nula
            JOptionPane.showMessageDialog(null, "No se pudo conectar a la base de datos", "Error", JOptionPane.ERROR_MESSAGE); // Muestra un mensaje de error si no se puede conectar a la base de datos
            System.exit(1); // Sale de la aplicación con un código de error
        }

        // Crea una instancia de la ventana principal y la hace visible
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                var frame = new VisualizadorRegistros(conexion);
                frame.setVisible(true);
            }
        });
    }
}
