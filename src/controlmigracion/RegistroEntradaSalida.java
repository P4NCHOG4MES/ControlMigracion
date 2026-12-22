package controlmigracion; // Paquete donde se encuentra la clase

import com.github.lgooddatepicker.components.DatePicker; // Importa la clase DatePicker del paquete com.github.lgooddatepicker.components
import com.github.lgooddatepicker.components.DatePickerSettings; // Importa la clase DatePickerSettings del paquete com.github.lgooddatepicker.components
import com.github.lgooddatepicker.components.TimePicker; // Importa la clase TimePicker del paquete com.github.lgooddatepicker.components
import com.github.lgooddatepicker.components.TimePickerSettings; // Importa la clase TimePickerSettings del paquete com.github.lgooddatepicker.components
import javax.swing.*; // Importa las clases de javax.swing para construir la interfaz gráfica
import java.awt.*; // Importa las clases de java.awt para manejar componentes gráficos
import java.awt.event.*; // Importa las clases de java.awt.event para manejar eventos
import java.sql.*; // Importa las clases de java.sql para interactuar con la base de datos
import java.time.LocalDate; // Importa la clase LocalDate del paquete java.time para manejar fechas
import java.time.LocalTime; // Importa la clase LocalTime del paquete java.time para manejar horas

// Definición de la clase RegistroEntradaSalida que extiende de JInternalFrame (ventana interna)
public class RegistroEntradaSalida extends JInternalFrame {

    // Componentes de la interfaz gráfica
    private JComboBox<String> comboBoxPasajeros; // ComboBox para mostrar nombres de pasajeros
    private TimePicker timePicker; // Selector de tiempo
    private DatePicker datePicker; // Selector de fecha
    private JComboBox<String> comboBoxRegistro; // ComboBox para seleccionar entrada o salida
    private JButton btnRegistrar; // Botón para registrar entrada o salida

    // Conexión a la base de datos
    private Connection conexion;

    // Constructor de la clase
    public RegistroEntradaSalida(Connection conexion) {
        this.conexion = conexion; // Inicializa la conexión a la base de datos
        initComponents(); // Inicializa los componentes de la interfaz
        cargarNombresPasajeros(); // Carga los nombres de los pasajeros desde la base de datos
        
        // Establecer la hora actual en el TimePicker
        timePicker.setTime(LocalTime.now()); // Configura el TimePicker con la hora actual
    }

    // Método para inicializar los componentes de la interfaz gráfica
    private void initComponents() {
        setTitle("Registro de Entradas y Salidas"); // Establece el título del InternalFrame
        setClosable(true); // Hace que el InternalFrame sea cerrable
        setResizable(true); // Hace que el InternalFrame sea redimensionable
        setMaximizable(true); // Hace que el InternalFrame sea maximizable

        // Etiquetas
        JLabel lblNombre = new JLabel("Pasajero:"); // Etiqueta para el combo box de pasajeros
        JLabel lblHora = new JLabel("Hora:"); // Etiqueta para el selector de hora
        JLabel lblFecha = new JLabel("Fecha:"); // Etiqueta para el selector de fecha
        JLabel lblRegistro = new JLabel("Registro:"); // Etiqueta para el nuevo campo de registro

        comboBoxPasajeros = new JComboBox<>(); // Inicializa el ComboBox para nombres de pasajeros
        TimePickerSettings timeSettings = new TimePickerSettings(); // Configuración del selector de tiempo
        timeSettings.setDisplayToggleTimeMenuButton(false); // Oculta el botón para mostrar/ocultar el menú de selección de hora
        timePicker = new TimePicker(timeSettings); // Inicializa el selector de tiempo con la configuración especificada
        DatePickerSettings dateSettings = new DatePickerSettings(); // Configuración del selector de fecha
        dateSettings.setFormatForDatesCommonEra("yyyy-MM-dd"); // Establece el formato de fecha
        datePicker = new DatePicker(dateSettings); // Inicializa el selector de fecha con la configuración especificada
        comboBoxRegistro = new JComboBox<>(new String[]{"Entrada", "Salida"}); // ComboBox para seleccionar entrada o salida
        btnRegistrar = new JButton("Registrar"); // Inicializa el botón con el texto "Registrar"

        JPanel panelCampos = new JPanel(new GridLayout(4, 2, 5, 5)); // Panel para organizar los componentes de la interfaz
        panelCampos.add(lblNombre); // Agrega la etiqueta "Pasajero" al panel
        panelCampos.add(comboBoxPasajeros); // Agrega el ComboBox de pasajeros al panel
        panelCampos.add(lblHora); // Agrega la etiqueta "Hora" al panel
        panelCampos.add(timePicker); // Agrega el selector de tiempo al panel
        panelCampos.add(lblFecha); // Agrega la etiqueta "Fecha" al panel
        panelCampos.add(datePicker); // Agrega el selector de fecha al panel
        panelCampos.add(lblRegistro); // Agrega la etiqueta "Registro" al panel
        panelCampos.add(comboBoxRegistro); // Agrega el ComboBox de registro al panel

        JPanel panelBoton = new JPanel(); // Panel para el botón
        panelBoton.add(btnRegistrar); // Agrega el botón al panel

        JPanel panelPrincipal = new JPanel(); // Panel principal
        panelPrincipal.setLayout(new BorderLayout()); // Establece un diseño de borde para el panel principal
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20)); // Establece un borde vacío alrededor del panel principal
        panelPrincipal.add(panelCampos, BorderLayout.CENTER); // Agrega el panel de campos al centro del panel principal
        panelPrincipal.add(panelBoton, BorderLayout.SOUTH); // Agrega el panel de botones en la parte inferior del panel principal

        getContentPane().add(panelPrincipal); // Agrega el panel principal al contenido del InternalFrame

        pack(); // Ajusta automáticamente el tamaño del InternalFrame para que se ajuste a sus componentes

        // Agregar acción al botón Registrar
        btnRegistrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt) {
                btnRegistrarActionPerformed(evt); // Define la acción a realizar cuando se presiona el botón Registrar
            }
        });
    }

    // Método para cargar los nombres de los pasajeros desde la base de datos
    private void cargarNombresPasajeros() {
        try (Connection conexion = Conexion.conectar()) { // Establece una conexión con la base de datos
            Statement statement = conexion.createStatement(); // Crea un objeto Statement para ejecutar consultas SQL
            ResultSet rs = statement.executeQuery("SELECT nombre FROM tb_regis"); // Ejecuta una consulta para obtener los nombres de los pasajeros
            while (rs.next()) { // Itera sobre los resultados de la consulta
                comboBoxPasajeros.addItem(rs.getString("nombre")); // Agrega cada nombre de pasajero al ComboBox de pasajeros
            }
        } catch (SQLException e) { // Captura cualquier excepción SQL que ocurra durante la ejecución del bloque try
            JOptionPane.showMessageDialog(this, "Error al cargar los nombres de los pasajeros desde la base de datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE); // Muestra un mensaje de error en caso de que ocurra una excepción
        }
    }

    // Método para registrar la entrada o salida de un pasajero
    private void btnRegistrarActionPerformed(ActionEvent evt) {
        String nombre = (String) comboBoxPasajeros.getSelectedItem(); // Obtiene el nombre del pasajero seleccionado en el ComboBox
        LocalTime hora = timePicker.getTime(); // Obtiene la hora seleccionada en el selector de tiempo
        LocalDate fecha = datePicker.getDate(); // Obtiene la fecha seleccionada en el selector de fecha
        String registro = (String) comboBoxRegistro.getSelectedItem(); // Obtiene el tipo de registro seleccionado en el ComboBox de registro

        // Verificar si la hora y la fecha son válidas
        if (hora == null) { // Si la hora es nula
            JOptionPane.showMessageDialog(this, "Ingrese una hora válida", "Error", JOptionPane.ERROR_MESSAGE); // Muestra un mensaje de error
            return; // Sale del método
        }

        if (fecha == null) { // Si la fecha es nula
            JOptionPane.showMessageDialog(this, "Ingrese una fecha válida", "Error", JOptionPane.ERROR_MESSAGE); // Muestra un mensaje de error
            return; // Sale del método
        }

        try {
            // Insertar los datos en la base de datos
            String sql = "INSERT INTO registro_de_datos (nombre, hora, fecha, registro) VALUES (?, ?, ?, ?)"; // Consulta SQL para insertar un nuevo registro en la base de datos
            PreparedStatement pstmt = conexion.prepareStatement(sql); // Crea un objeto PreparedStatement para ejecutar la consulta SQL
            pstmt.setString(1, nombre); // Establece el nombre del pasajero en el primer parámetro de la consulta
            pstmt.setTime(2, java.sql.Time.valueOf(hora)); // Establece la hora seleccionada en el segundo parámetro de la consulta
            pstmt.setDate(3, java.sql.Date.valueOf(fecha)); // Establece la fecha seleccionada en el tercer parámetro de la consulta
            pstmt.setString(4, registro); // Establece el tipo de registro en el cuarto parámetro de la consulta
            pstmt.executeUpdate(); // Ejecuta la consulta SQL para insertar el nuevo registro en la base de datos

            JOptionPane.showMessageDialog(this, "Registro de entrada/salida guardado correctamente", "Éxito", JOptionPane.INFORMATION_MESSAGE); // Muestra un mensaje de éxito
        } catch (SQLException e) { // Captura cualquier excepción SQL que ocurra durante la ejecución del bloque try
            JOptionPane.showMessageDialog(this, "Error al guardar el registro en la base de datos: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE); // Muestra un mensaje de error en caso de que ocurra una excepción
        }
    }
}
