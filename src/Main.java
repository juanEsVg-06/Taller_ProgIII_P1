import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import exceptions.ValidacionBoletoException;

public class Main extends JFrame {
    private GestorBoletos gestor;

    // Componentes de la interfaz
    private JComboBox<String> comboRutas;
    private JTextField txtCedula;
    private JTextField txtNombre;
    private JTextField txtCantidad;
    private JButton btnComprar;
    private JTextArea areaVentas;

    // Labels para estadísticas
    private JLabel lblVendidosGuayaquil;
    private JLabel lblVendidosCuenca;
    private JLabel lblVendidosLoja;
    private JLabel lblDisponiblesGuayaquil;
    private JLabel lblDisponiblesCuenca;
    private JLabel lblDisponiblesLoja;
    private JLabel lblTotalRecaudado;

    public Main() {
        gestor = new GestorBoletos();

        setTitle("Sistema de Venta de Boletos");
        setSize(600, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Panel superior (inputs)
        JPanel panelInputs = new JPanel(new GridLayout(5, 2, 5, 5));
        panelInputs.add(new JLabel("Ruta:"));
        comboRutas = new JComboBox<>(new String[]{
                "QUITO - GUAYAQUIL ($10.50)",
                "QUITO - CUENCA ($12.75)",
                "QUITO - LOJA ($15.00)"
        });
        panelInputs.add(comboRutas);

        panelInputs.add(new JLabel("Cédula:"));
        txtCedula = new JTextField();
        panelInputs.add(txtCedula);

        panelInputs.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panelInputs.add(txtNombre);

        panelInputs.add(new JLabel("Cantidad de boletos (1-5):"));
        txtCantidad = new JTextField();
        panelInputs.add(txtCantidad);

        btnComprar = new JButton("Comprar");
        panelInputs.add(btnComprar);

        add(panelInputs, BorderLayout.NORTH);

        // Panel central (TextArea)
        areaVentas = new JTextArea();
        areaVentas.setEditable(false);
        add(new JScrollPane(areaVentas), BorderLayout.CENTER);

        // Panel inferior (labels)
        JPanel panelStats = new JPanel(new GridLayout(4, 2, 5, 5));
        lblVendidosGuayaquil = new JLabel("Vendidos QUITO-GUAYAQUIL: 0");
        lblVendidosCuenca = new JLabel("Vendidos QUITO-CUENCA: 0");
        lblVendidosLoja = new JLabel("Vendidos QUITO-LOJA: 0");

        lblDisponiblesGuayaquil = new JLabel("Disponibles QUITO-GUAYAQUIL: 20");
        lblDisponiblesCuenca = new JLabel("Disponibles QUITO-CUENCA: 20");
        lblDisponiblesLoja = new JLabel("Disponibles QUITO-LOJA: 20");

        lblTotalRecaudado = new JLabel("Total recaudado: $0.00");

        panelStats.add(lblVendidosGuayaquil);
        panelStats.add(lblDisponiblesGuayaquil);
        panelStats.add(lblVendidosCuenca);
        panelStats.add(lblDisponiblesCuenca);
        panelStats.add(lblVendidosLoja);
        panelStats.add(lblDisponiblesLoja);
        panelStats.add(lblTotalRecaudado);

        add(panelStats, BorderLayout.SOUTH);

        // Acción del botón
        btnComprar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                procesarCompra();
            }
        });
    }

    private void procesarCompra() {
        try {
            String cedula = txtCedula.getText().trim();
            String nombre = txtNombre.getText().trim();
            int ruta = comboRutas.getSelectedIndex();
            int cantidad = Integer.parseInt(txtCantidad.getText().trim());

            // Validación de cédula
            if (!validarCedula(cedula)) {
                JOptionPane.showMessageDialog(this, "La cédula debe tener 10 dígitos numéricos.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String resultado = gestor.procesarCompra(cedula, nombre, ruta, cantidad);
            areaVentas.append(resultado + "\n");

            actualizarLabels();

        } catch (ValidacionBoletoException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Ingrese un número válido en cantidad.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // Método para validar cédula (10 dígitos numéricos)
    private boolean validarCedula(String cedula) {
        return cedula.matches("\\d{10}");
    }

    private void actualizarLabels() {
        Ruta[] rutas = gestor.getRutasDisponibles();

        lblVendidosGuayaquil.setText("Vendidos QUITO-GUAYAQUIL: " + rutas[0].getBoletos_vendidos());
        lblDisponiblesGuayaquil.setText("Disponibles QUITO-GUAYAQUIL: " + rutas[0].disponibles());

        lblVendidosCuenca.setText("Vendidos QUITO-CUENCA: " + rutas[1].getBoletos_vendidos());
        lblDisponiblesCuenca.setText("Disponibles QUITO-CUENCA: " + rutas[1].disponibles());

        lblVendidosLoja.setText("Vendidos QUITO-LOJA: " + rutas[2].getBoletos_vendidos());
        lblDisponiblesLoja.setText("Disponibles QUITO-LOJA: " + rutas[2].disponibles());

        double totalRecaudado = 0;
        for (Venta v : gestor.getHistorialVentas()) {
            totalRecaudado += v.calcular_total_pagado();
        }
        lblTotalRecaudado.setText("Total recaudado: $" + String.format("%.2f", totalRecaudado));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Main ventana = new Main();
            ventana.setVisible(true);
        });
    }
}

