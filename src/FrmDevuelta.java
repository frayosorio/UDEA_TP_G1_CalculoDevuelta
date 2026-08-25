import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class FrmDevuelta extends JFrame {

    private int[] denominaciones = { 100000, 50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50 };
    private int[] existencias = new int[denominaciones.length];
    private String[] encabezados = { "Cantidad", "Presentación", "Denominación" };
    private JTextField txtExistencia;
    private JTextField txtDevuelta;
    private JComboBox cmbDenominacion;
    private JTable tblDevuelta;

    public FrmDevuelta() {
        setSize(400, 400);
        setTitle("Cálculo de Devuelta");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblDenominacion = new JLabel("Denominación");
        lblDenominacion.setBounds(10, 10, 100, 25);
        add(lblDenominacion);

        cmbDenominacion = new JComboBox();
        for (int denominacion : denominaciones) {
            cmbDenominacion.addItem(denominacion);
        }
        cmbDenominacion.setBounds(120, 10, 100, 25);
        add(cmbDenominacion);

        JButton btnExistencia = new JButton("Actualizar Existencia");
        btnExistencia.setBounds(10, 45, 180, 25);
        add(btnExistencia);

        txtExistencia = new JTextField();
        txtExistencia.setBounds(200, 45, 100, 25);
        add(txtExistencia);

        JLabel lblDevuelta = new JLabel("Valor a devolver");
        lblDevuelta.setBounds(10, 80, 100, 25);
        add(lblDevuelta);

        // agregar caja de texto para leer el valor a devolver
        txtDevuelta = new JTextField();
        txtDevuelta.setBounds(120, 80, 100, 25);
        add(txtDevuelta);

        // agregar boton para calcular la forma de devolver
        JButton btnDevuelta = new JButton("Calcular Devuelta");
        btnDevuelta.setBounds(230, 80, 150, 25);
        add(btnDevuelta);

        tblDevuelta = new JTable();
        JScrollPane spDevuelta = new JScrollPane(tblDevuelta);
        spDevuelta.setBounds(10, 125, 365, 200);
        add(spDevuelta);

        DefaultTableModel dtm = new DefaultTableModel(null, encabezados);
        tblDevuelta.setModel(dtm);

        cmbDenominacion.addActionListener(evento -> {
            consultarExistencia();
        });

        btnExistencia.addActionListener(evento -> {
            actualizarExistencia();
        });

        btnDevuelta.addActionListener(evento -> {
            calcularDevuelta();
        });

    }

    private void consultarExistencia() {
        if (cmbDenominacion.getSelectedIndex() >= 0) {
            txtExistencia.setText(String.valueOf(existencias[cmbDenominacion.getSelectedIndex()]));
        }
    }

    private void actualizarExistencia() {
        try {

            if (cmbDenominacion.getSelectedIndex() >= 0) {
                existencias[cmbDenominacion.getSelectedIndex()] = Integer.parseInt(txtExistencia.getText());
            }
        } catch (Exception e) {
            txtExistencia.setText("");
            txtExistencia.requestFocus();
            JOptionPane.showMessageDialog(null, "La existencia debe ser un número entero");
        }
    }

    private void calcularDevuelta() {
        try {
            // obtener dato de entrada
            int valorDevuelta = Integer.parseInt(txtDevuelta.getText());

            // proceso
            int[] devuelta = new int[denominaciones.length];

            int posicionDenominacion = 0;
            int totalFilas = 0;
            while (valorDevuelta > 0 && posicionDenominacion < denominaciones.length) {
                // Se requiere la actual denominación?
                if (valorDevuelta >= denominaciones[posicionDenominacion]) {
                    // obtener que cantidad es necesaria
                    int cantidadNecesaria = valorDevuelta / denominaciones[posicionDenominacion];
                    if (cantidadNecesaria > existencias[posicionDenominacion]) {
                        cantidadNecesaria = existencias[posicionDenominacion];
                    }
                    if (cantidadNecesaria > 0) {
                        // recalcular el valor de la devuelta
                        valorDevuelta -= cantidadNecesaria * denominaciones[posicionDenominacion];
                        devuelta[posicionDenominacion] = cantidadNecesaria;
                        totalFilas++;
                    }
                }
                posicionDenominacion++;
            }

            if (totalFilas > 0) {
                // mostrar resultados
                String[][] datos = new String[totalFilas][encabezados.length];

                totalFilas = 0;
                for (int i = 0; i < denominaciones.length; i++) {
                    if (devuelta[i] > 0) {
                        datos[totalFilas][0] = String.valueOf(devuelta[i]);
                        datos[totalFilas][1] = denominaciones[i] > 1000 ? "Billete(s)" : "Moneda(s)";
                        datos[totalFilas][2] = String.valueOf(denominaciones[i]);
                        totalFilas++;
                    }
                }

                DefaultTableModel dtm = new DefaultTableModel(datos, encabezados);
                tblDevuelta.setModel(dtm);

                if (valorDevuelta > 0) {
                    JOptionPane.showMessageDialog(null, "Esta pendiente por devolver " + valorDevuelta);
                }

            } else {
                JOptionPane.showMessageDialog(null, "No hay forma de devolver");
            }

        } catch (Exception e) {
            System.out.println(e);
            txtDevuelta.setText("");
            txtDevuelta.requestFocus();
            JOptionPane.showMessageDialog(null, "El valor a devolver debe ser un número");
        }
    }
}