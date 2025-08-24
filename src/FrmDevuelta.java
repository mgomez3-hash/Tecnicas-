// ================= IMPORTACIONES =================
// Clases necesarias para construir la interfaz gráfica
import javax.swing.JComboBox;       // Lista desplegable
import javax.swing.JFrame;          // Ventana principal
import javax.swing.JLabel;          // Etiquetas de texto
import javax.swing.JButton;         // Botones
import javax.swing.JTextField;      // Campos de texto
import javax.swing.JTable;          // Tabla
import javax.swing.JScrollPane;     // Panel de desplazamiento (scroll para la tabla)
import javax.swing.DefaultComboBoxModel; // Modelo para llenar el JComboBox
import javax.swing.table.DefaultTableModel; // Modelo de datos para la tabla
import javax.swing.WindowConstants; // Comportamiento de cierre de la ventana
import java.awt.event.ActionEvent;  // Evento de acción (click, selección, etc.)
import java.awt.event.ActionListener; // Manejador de eventos (qué hacer al ocurrir un evento)

// ================= CLASE PRINCIPAL =================
//extends Significa que la clase FrmDevuelta hereda de la clase JFrame.
//JFrame es una clase de la biblioteca Swing de Java que representa una ventana gráfica.
public class FrmDevuelta extends JFrame {

    // ================= ATRIBUTOS =================
    // Array con las denominaciones de billetes y monedas
    private int[] denominacion = new int[]{100000, 50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50};
    
    // Arreglo para guardar cuántas existencias hay de cada denominación
    private int[] existencia = new int[denominacion.length];

    // Encabezado de la tabla (los títulos de las columnas)
    private String[] encabezados = new String[]{"Cantidad", "Presentación", "Denominación"};

    // Componentes de la interfaz
    private JComboBox<String> cmbDenominacion; // Lista desplegable
    private JTextField txtExistencia;          // Campo de texto para existencia
    private JTextField txtDevuelta;            // Campo de texto para el valor a devolver

    // ================= CONSTRUCTOR =================
    public FrmDevuelta() {
        // Configuración de la ventana principal
        setTitle("Cálculo de devueltas");             // Título de la ventana
        setSize(500, 400);                            // Tamaño de la ventana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Acción al cerrar (terminar programa)
        setLayout(null);                              // Sin diseño automático (posiciones absolutas)

        // =================== ETIQUETA ===================
        JLabel lblDenominacion = new JLabel("Denominación"); // Texto fijo
        lblDenominacion.setBounds(100, 10, 100, 25);         // Posición y tamaño
        getContentPane().add(lblDenominacion);               // Se agrega a la ventana

        // =================== LISTA DESPLEGABLE ===================
        cmbDenominacion = new JComboBox<>();                 // Crear lista vacía
        cmbDenominacion.setBounds(200, 10, 100, 25);         // Posición y tamaño
        getContentPane().add(cmbDenominacion);               // Agregar a la ventana

        // =================== CICLO FOR ===================
        // Convertir las denominaciones numéricas en cadenas de texto
        String[] strDenominacion = new String[denominacion.length];
         // Este ciclo convierte cada número entero del arreglo 'denominacion' en texto (String)
        // porque el JComboBox solo puede mostrar cadenas y no valores enteros directamente.
        for (int i = 0; i < denominacion.length; i++) {
            strDenominacion[i] = String.valueOf(denominacion[i]); // Conversión de int a String
        }
        // Asignar esas cadenas como elementos de la lista desplegable
        cmbDenominacion.setModel(new DefaultComboBoxModel<>(strDenominacion));

        // =================== BOTÓN ===================
        JButton btnActualizarExistencia = new JButton("Actualizar Existencia"); // Crear botón
        btnActualizarExistencia.setBounds(10, 40, 180, 25);                     // Posición
        getContentPane().add(btnActualizarExistencia);                          // Agregar

        // =================== CAJA DE TEXTO ===================
        txtExistencia = new JTextField();                   // Crear campo de texto
        txtExistencia.setBounds(200, 40, 100, 25);          // Posición
        getContentPane().add(txtExistencia);                // Agregar

        // =================== EVENTOS ===================
        // Cuando se cambia la selección en el combo
        cmbDenominacion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                consultarExistencia(); // Llamar al método que muestra existencia
            }
        });

        // Cuando se hace clic en el botón "Actualizar existencia"
        btnActualizarExistencia.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarExistencia(); // Llamar al método que actualiza existencia
            }
        });

        // =================== DEVUELTA ===================
        JLabel lblDevuelta = new JLabel("Valor a devolver"); // Etiqueta
        lblDevuelta.setBounds(10, 70, 120, 25);              // Posición
        getContentPane().add(lblDevuelta);                   // Agregar

        txtDevuelta = new JTextField();                      // Caja de texto
        txtDevuelta.setBounds(150, 70, 100, 25);             // Posición
        getContentPane().add(txtDevuelta);                   // Agregar

        JButton btnDevuelta = new JButton("Calcular");       // Botón calcular
        btnDevuelta.setBounds(260, 70, 100, 25);             // Posición
        getContentPane().add(btnDevuelta);                   // Agregar

        // =================== TABLA ===================
        JTable tblDevuelta = new JTable();                   // Crear tabla
        JScrollPane spDevuelta = new JScrollPane(tblDevuelta); // Scroll para la tabla
        spDevuelta.setBounds(10, 100, 450, 200);             // Posición
        getContentPane().add(spDevuelta);                    // Agregar a la ventana

        // Asignar el modelo de datos (estructura de filas y columnas) a la tabla
        DefaultTableModel dtm = new DefaultTableModel(null, encabezados);
        tblDevuelta.setModel(dtm);
    }

    // =================== MÉTODOS ===================
    // Mostrar la existencia de la denominación seleccionada
    private void consultarExistencia() {
        int existenciaActual = existencia[cmbDenominacion.getSelectedIndex()];
        txtExistencia.setText(String.valueOf(existenciaActual));
    }

    // Actualizar la existencia de la denominación seleccionada
    private void actualizarExistencia() {
        int existenciaActual = Integer.parseInt(txtExistencia.getText());
        existencia[cmbDenominacion.getSelectedIndex()] = existenciaActual;
    }
}