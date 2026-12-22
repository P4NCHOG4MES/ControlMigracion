package controlmigracion;

// Importaciones necesarias
import javax.swing.*; // Importar clases de Swing para la interfaz gráfica
import javax.swing.table.DefaultTableModel; // Importar DefaultTableModel para manejar tablas
import java.awt.*; // Importar AWT para configurar el aspecto de la ventana
import java.awt.event.*; // Importar clases de eventos
import java.sql.*; // Importar clases para interactuar con la base de datos

// Clase HistorialRegistros que extiende JInternalFrame para crear un marco interno en la interfaz
public class HistorialRegistros extends JInternalFrame {

    // Declaración de componentes de la interfaz
    private JComboBox<String> monthComboBox; // ComboBox para seleccionar el mes
    private JComboBox<String> yearComboBox; // ComboBox para seleccionar el año
    private JComboBox<String> filterComboBox; // ComboBox para filtrar registros
    private JButton filterButton; // Botón para aplicar el filtro
    private JTable tableRegistros; // Tabla para mostrar los registros
    private DefaultTableModel tableModel; // Modelo de la tabla para gestionar los datos
    private Connection conexion; // Conexión a la base de datos

    // Constructor de la clase HistorialRegistros
    public HistorialRegistros(Connection conexion) {
        super("Historial de Registros de Entradas y Salidas", true, true, true, true); // Llamar al constructor de la superclase JInternalFrame
        this.conexion = conexion; // Asignar la conexión pasada como argumento
        initComponents(); // Inicializar y configurar los componentes de la interfaz
    }

    // Método para inicializar y configurar los componentes de la interfaz
    private void initComponents() {
        // Configuración del marco interno
        setSize(550, 650);
        setClosable(true); // Permitir que el marco se pueda cerrar
        setResizable(false); // Deshabilitar la capacidad de cambiar el tamaño

        // Inicialización de componentes de la interfaz
        monthComboBox = new JComboBox<>(new String[]{"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"});
        yearComboBox = new JComboBox<>(new String[]{"2020", "2021", "2022", "2023", "2024", "2025"});
        filterComboBox = new JComboBox<>(new String[]{"Todos", "Entradas", "Salidas"});
        filterButton = new JButton("Filtrar");

        // Panel para los controles de filtrado
        JPanel filterPanel = new JPanel();
        filterPanel.add(new JLabel("Mes:"));
        filterPanel.add(monthComboBox);
        filterPanel.add(new JLabel("Año:"));
        filterPanel.add(yearComboBox);
        filterPanel.add(new JLabel("Filtrar:"));
        filterPanel.add(filterComboBox);
        filterPanel.add(filterButton);

        // Modelo de la tabla para gestionar los datos
        tableModel = new DefaultTableModel();
        tableModel.addColumn("Nombre");
        tableModel.addColumn("Hora");
        tableModel.addColumn("Fecha");
        tableModel.addColumn("Registro");
        tableRegistros = new JTable(tableModel); // Crear tabla con el modelo
        JScrollPane scrollPane = new JScrollPane(tableRegistros); // Añadir la tabla a un JScrollPane

        // Panel principal que contiene los controles de filtrado y la tabla
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.add(filterPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        setContentPane(mainPanel); // Establecer el panel principal como contenido del marco interno

        // Acción para aplicar el filtro al hacer clic en el botón de filtrar
        filterButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                filtrarRegistros(); // Llamar al método para filtrar registros
            }
        });
    }

    // Método para filtrar registros según los criterios seleccionados
    private void filtrarRegistros() {
        // Obtener el mes, año y filtro seleccionados
        String selectedMonth = (String) monthComboBox.getSelectedItem();
        String selectedYear = (String) yearComboBox.getSelectedItem();
        String selectedFilter = (String) filterComboBox.getSelectedItem();
        
        // Construir la consulta SQL base
        String sql = "SELECT nombre, hora, fecha, registro FROM registro_de_datos WHERE MONTH(fecha) = ? AND YEAR(fecha) = ?";
        
        // Agregar condiciones adicionales según el filtro seleccionado
        if (selectedFilter.equals("Entradas")) {
            sql += " AND registro = 'Entrada'";
        } else if (selectedFilter.equals("Salidas")) {
            sql += " AND registro = 'Salida'";
        }

        // Crear un nuevo modelo de tabla para cargar los registros filtrados
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Nombre");
        model.addColumn("Hora");
        model.addColumn("Fecha");
        model.addColumn("Registro");

        try (PreparedStatement pstmt = conexion.prepareStatement(sql)) {
            // Establecer los parámetros de la consulta
            pstmt.setString(1, obtenerNumeroMes(selectedMonth));
            pstmt.setString(2, selectedYear);
            // Ejecutar la consulta
            ResultSet rs = pstmt.executeQuery();
            // Iterar sobre los resultados y agregarlos al modelo de la tabla
            while (rs.next()) {
                model.addRow(new Object[]{rs.getString("nombre"), rs.getTime("hora"), rs.getDate("fecha"), rs.getString("registro")});
            }
        } catch (SQLException e) {
            // Mostrar mensaje de error en caso de fallo en la consulta
            JOptionPane.showMessageDialog(this, "Error al cargar los registros desde la base de datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }

        // Establecer el nuevo modelo de tabla
        tableRegistros.setModel(model);
    }

    // Método para obtener el número de mes a partir del nombre del mes
    private String obtenerNumeroMes(String nombreMes) {
        // Array con los nombres de los meses
        String[] meses = new String[]{"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};
        // Iterar sobre el array para encontrar el número de mes correspondiente
        for (int i = 0; i < meses.length; i++) {
            if (meses[i].equals(nombreMes)) {
                return String.valueOf(i + 1);
            }
        }
        return "1"; // Por defecto, enero
    }
}
