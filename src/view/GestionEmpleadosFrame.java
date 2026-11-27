package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Locale;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import model.Empleado;
import model.EmpleadoPermanente;
import model.EmpleadoPorHora;
import model.EmpleadoTemporal;

public class GestionEmpleadosFrame extends JFrame {

    private static final int MAX_EMPLEADOS = 100;
    
    // Paleta de colores
    private final Color COLOR_FONDO = new Color(15, 23, 42);
    private final Color COLOR_PANEL = new Color(30, 41, 59);
    private final Color COLOR_VERDE = new Color(16, 185, 129);
    private final Color COLOR_TEXTO = new Color(241, 245, 249);
    private final Color COLOR_INPUT = new Color(51, 65, 85);

    private Empleado[] listaEmpleados = new Empleado[MAX_EMPLEADOS];
    private int contadorEmpleados = 0;

    private JComboBox<String> cmbTipo = new JComboBox<>(new String[]{"Por Hora", "Temporal", "Permanente"});
    private JTextField txtNombre = new JTextField(18);
    private JTextField txtApellido = new JTextField(18);
    private JTextField txtCedula = new JTextField(12);
    private JTextField txtHijos = new JTextField("0", 6);
    private JTextField txtHoras = new JTextField(10);
    private JTextField txtFechaIngreso = new JTextField(10);
    private JTextField txtFechaFin = new JTextField(10);
    private JTextField txtAntiguedad = new JTextField("0", 6);

    private JButton btnGuardar = generarBoton("Guardar");
    private JButton btnLimpiar = generarBoton("Limpiar");
    private JButton btnEliminar = generarBoton("Eliminar");

    private DefaultTableModel modeloTabla = new DefaultTableModel(
            new Object[]{"Tipo", "Nombre", "Apellido", "Cédula", "Hijos", "Sueldo (Bs.)", "Detalle"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private JTable tablaEmpleados = new JTable(modeloTabla);

    public GestionEmpleadosFrame() {
        setTitle("Sistema de Gestión de Empleados");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(COLOR_FONDO);

        aplicarEstilosInputs();
        
        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBackground(COLOR_FONDO);
        panelSuperior.add(armarFormulario(), BorderLayout.CENTER);
        
        JPanel panelBotones = new JPanel(new GridBagLayout());
        panelBotones.setBackground(COLOR_FONDO);
        panelBotones.setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0; gbc.insets = new Insets(0, 0, 15, 0);
        panelBotones.add(btnGuardar, gbc);
        gbc.gridy = 1;
        panelBotones.add(btnLimpiar, gbc);
        gbc.gridy = 2; gbc.insets = new Insets(0, 0, 0, 0);
        panelBotones.add(btnEliminar, gbc);
        
        panelSuperior.add(panelBotones, BorderLayout.EAST);
        add(panelSuperior, BorderLayout.NORTH);

        JPanel panelTabla = new JPanel(new BorderLayout());
        panelTabla.setBackground(COLOR_FONDO);
        panelTabla.setBorder(BorderFactory.createEmptyBorder(0, 15, 15, 15));

        configurarTabla();
        JScrollPane scroll = new JScrollPane(tablaEmpleados);
        scroll.getViewport().setBackground(COLOR_PANEL);
        scroll.setBorder(new LineBorder(COLOR_VERDE, 1));
        panelTabla.add(scroll, BorderLayout.CENTER);
        add(panelTabla, BorderLayout.CENTER);

        // Eventos
        btnGuardar.addActionListener((ActionEvent e) -> accionGuardar());
        btnLimpiar.addActionListener((ActionEvent e) -> accionLimpiar());
        btnEliminar.addActionListener((ActionEvent e) -> accionEliminar());
        cmbTipo.addActionListener((ActionEvent e) -> habilitarCamposPorTipo());

        habilitarCamposPorTipo();
        setSize(1050, 650);
        setLocationRelativeTo(null);
    }

    private JPanel armarFormulario() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(COLOR_FONDO);
        panel.setBorder(BorderFactory.createTitledBorder(
                new LineBorder(COLOR_VERDE, 1), "Datos del empleado", 
                0, 0, new Font("Times New Roman", Font.BOLD, 16), COLOR_VERDE));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 10, 6, 10);
        gbc.anchor = GridBagConstraints.WEST;

        int y = 0;
        agregarFila(panel, gbc, y++, "Tipo:", cmbTipo, "Nombre:", txtNombre);
        agregarFila(panel, gbc, y++, "Apellido:", txtApellido, "Cédula:", txtCedula);
        agregarFila(panel, gbc, y++, "Cantidad de hijos:", txtHijos, "Horas trabajadas:", txtHoras);
        agregarFila(panel, gbc, y++, "Fecha ingreso (dd/MM/yyyy):", txtFechaIngreso, "Fecha fin (dd/MM/yyyy):", txtFechaFin);
        
        JLabel lblAntiguedad = new JLabel("Antigüedad (años):");
        lblAntiguedad.setFont(new Font("Times New Roman", Font.BOLD, 15));
        lblAntiguedad.setForeground(COLOR_TEXTO);
        gbc.gridx = 0; gbc.gridy = y; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
        panel.add(lblAntiguedad, gbc);
        gbc.gridx = 1; gbc.weightx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        panel.add(txtAntiguedad, gbc);

        return panel;
    }

    private void agregarFila(JPanel p, GridBagConstraints gbc, int fila, String l1, JComponent c1, String l2, JComponent c2) {
        JLabel lbl1 = new JLabel(l1);
        lbl1.setFont(new Font("Times New Roman", Font.BOLD, 15));
        lbl1.setForeground(COLOR_TEXTO);
        gbc.gridx = 0; gbc.gridy = fila; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
        p.add(lbl1, gbc);

        gbc.gridx = 1; gbc.weightx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        p.add(c1, gbc);

        JLabel lbl2 = new JLabel(l2);
        lbl2.setFont(new Font("Times New Roman", Font.BOLD, 15));
        lbl2.setForeground(COLOR_TEXTO);
        gbc.gridx = 2; gbc.weightx = 0; gbc.fill = GridBagConstraints.NONE;
        p.add(lbl2, gbc);

        gbc.gridx = 3; gbc.weightx = 1; gbc.fill = GridBagConstraints.HORIZONTAL;
        p.add(c2, gbc);
    }

    private JButton generarBoton(String texto) {
        JButton btn = new JButton(texto) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);
                super.paintComponent(g);
                g2.dispose();
            }
            @Override
            protected void paintBorder(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(COLOR_VERDE);
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 25, 25);
                g2.dispose();
            }
        };
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setFocusPainted(false);
        btn.setForeground(COLOR_VERDE);
        btn.setBackground(COLOR_PANEL);
        btn.setFont(new Font("Times New Roman", Font.BOLD, 15));
        btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(120, 38));
        return btn;
    }

    private void aplicarEstilosInputs() {
        JTextField[] inputs = {txtNombre, txtApellido, txtCedula, txtHijos, txtHoras, txtFechaIngreso, txtFechaFin, txtAntiguedad};
        for (JTextField txt : inputs) {
            txt.setBackground(COLOR_INPUT);
            txt.setForeground(Color.WHITE);
            txt.setCaretColor(COLOR_VERDE);
            txt.setFont(new Font("Times New Roman", Font.PLAIN, 15));
            txt.setBorder(BorderFactory.createCompoundBorder(
                    new LineBorder(COLOR_VERDE, 1),
                    BorderFactory.createEmptyBorder(4, 6, 4, 6)
            ));
        }
        cmbTipo.setBackground(COLOR_INPUT);
        cmbTipo.setForeground(Color.WHITE);
        cmbTipo.setFont(new Font("Times New Roman", Font.PLAIN, 15));
        cmbTipo.setBorder(new LineBorder(COLOR_VERDE, 1));
    }

    private void configurarTabla() {
        tablaEmpleados.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaEmpleados.setFillsViewportHeight(true);
        tablaEmpleados.setBackground(COLOR_PANEL);
        tablaEmpleados.setForeground(COLOR_TEXTO);
        tablaEmpleados.setGridColor(COLOR_FONDO);
        tablaEmpleados.setRowHeight(28);
        tablaEmpleados.setFont(new Font("Times New Roman", Font.PLAIN, 15));
        
        DefaultTableCellRenderer centrar = new DefaultTableCellRenderer();
        centrar.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < tablaEmpleados.getColumnCount(); i++) {
            tablaEmpleados.getColumnModel().getColumn(i).setCellRenderer(centrar);
        }
        tablaEmpleados.getColumnModel().getColumn(6).setPreferredWidth(240);

        JTableHeader header = tablaEmpleados.getTableHeader();
        header.setBackground(COLOR_FONDO);
        header.setForeground(COLOR_VERDE);
        header.setFont(new Font("Times New Roman", Font.BOLD, 15));
        header.setBorder(new LineBorder(COLOR_VERDE, 1));
    }

    private void habilitarCamposPorTipo() {
        String tipo = cmbTipo.getSelectedItem().toString();
        txtHoras.setEnabled(tipo.equals("Por Hora"));
        txtFechaIngreso.setEnabled(tipo.equals("Temporal"));
        txtFechaFin.setEnabled(tipo.equals("Temporal"));
        txtAntiguedad.setEnabled(tipo.equals("Permanente"));

        if (!tipo.equals("Por Hora")) txtHoras.setText("");
        if (!tipo.equals("Temporal")) { txtFechaIngreso.setText(""); txtFechaFin.setText(""); }
        if (!tipo.equals("Permanente")) txtAntiguedad.setText("");
        if (tipo.equals("Permanente") && txtAntiguedad.getText().isEmpty()) txtAntiguedad.setText("0");
    }

    private void accionGuardar() {
        int r = JOptionPane.showConfirmDialog(this, "¿Desea guardar la información?", "Confirmar", JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (r != JOptionPane.YES_OPTION) return;

        if (!validarCampos()) return;

        Empleado emp = crearEmpleado();
        if (emp == null) return;

        listaEmpleados[contadorEmpleados] = emp;
        contadorEmpleados++;

        actualizarTabla();
        limpiarFormulario();
        JOptionPane.showMessageDialog(this, "Datos almacenados correctamente.", "Éxito", JOptionPane.PLAIN_MESSAGE);
    }

    // Método de validación extraído para no mezclar tanta lógica
    private boolean validarCampos() {
        if (txtNombre.getText().trim().isEmpty() || txtApellido.getText().trim().isEmpty() || txtCedula.getText().trim().isEmpty()) {
            mostrarError("Nombre, apellido y cédula son obligatorios.");
            return false;
        }
        
        // Validar cédula duplicada
        for (int i = 0; i < contadorEmpleados; i++) {
            if (listaEmpleados[i].getCedula().equalsIgnoreCase(txtCedula.getText().trim())) {
                mostrarError("Ya existe un empleado con esa cédula.");
                return false;
            }
        }
        
        if (contadorEmpleados >= MAX_EMPLEADOS) {
            mostrarError("No hay espacio para más registros.");
            return false;
        }
        return true;
    }

    private Empleado crearEmpleado() {
        try {
            int hijos = Integer.parseInt(txtHijos.getText().trim());
            if (hijos < 0) { mostrarError("Los hijos no pueden ser negativos."); return null; }

            String tipo = cmbTipo.getSelectedItem().toString();
            String nom = txtNombre.getText().trim();
            String ape = txtApellido.getText().trim();
            String ced = txtCedula.getText().trim();

            if (tipo.equals("Por Hora")) {
                double horas = Double.parseDouble(txtHoras.getText().trim());
                return new EmpleadoPorHora(nom, ape, ced, hijos, horas);
            } 
            
            if (tipo.equals("Temporal")) {
                DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
                LocalDate in = LocalDate.parse(txtFechaIngreso.getText().trim(), fmt);
                LocalDate fin = LocalDate.parse(txtFechaFin.getText().trim(), fmt);
                if (fin.isBefore(in)) { mostrarError("La fecha fin no puede ser menor a la de ingreso."); return null; }
                return new EmpleadoTemporal(nom, ape, ced, hijos, in, fin);
            }
            
            int ant = Integer.parseInt(txtAntiguedad.getText().trim());
            if (ant < 0) { mostrarError("La antigüedad no puede ser negativa."); return null; }
            return new EmpleadoPermanente(nom, ape, ced, hijos, ant);

        } catch (NumberFormatException e) {
            mostrarError("Verifique los campos numéricos.");
            return null;
        } catch (DateTimeParseException e) {
            mostrarError("Formato de fecha incorrecto (Use dd/MM/yyyy).");
            return null;
        }
    }

    private void accionLimpiar() {
        int r = JOptionPane.showConfirmDialog(this, "¿Está seguro de limpiar los datos?", "Confirmar", JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (r == JOptionPane.YES_OPTION) limpiarFormulario();
    }

    private void limpiarFormulario() {
        txtNombre.setText("");
        txtApellido.setText("");
        txtCedula.setText("");
        txtHijos.setText("0");
        txtHoras.setText("");
        txtFechaIngreso.setText("");
        txtFechaFin.setText("");
        txtAntiguedad.setText("0");
        cmbTipo.setSelectedIndex(0);
        habilitarCamposPorTipo();
        txtNombre.requestFocus();
    }

    private void accionEliminar() {
        int fila = tablaEmpleados.getSelectedRow();
        if (fila == -1) {
            mostrarError("Seleccione un empleado de la tabla.");
            return;
        }

        int r = JOptionPane.showConfirmDialog(this, "¿Eliminar el empleado seleccionado?", "Confirmar", JOptionPane.YES_NO_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (r != JOptionPane.YES_OPTION) return;

        // Desplazar elementos manualmente en el arreglo
        for (int i = fila; i < contadorEmpleados - 1; i++) {
            listaEmpleados[i] = listaEmpleados[i + 1];
        }
        listaEmpleados[contadorEmpleados - 1] = null;
        contadorEmpleados--;

        actualizarTabla();
        JOptionPane.showMessageDialog(this, "Empleado eliminado.", "Éxito", JOptionPane.PLAIN_MESSAGE);
    }

    private void actualizarTabla() {
        modeloTabla.setRowCount(0);
        // Usamos Locale.getDefault() para que formatee los decimales según el idioma del sistema
        for (int i = 0; i < contadorEmpleados; i++) {
            Empleado e = listaEmpleados[i];
            modeloTabla.addRow(new Object[]{
                    e.getTipo(), e.getNombre(), e.getApellido(), e.getCedula(), e.getHijos(),
                    String.format(Locale.getDefault(), "%,.2f", e.calcularSueldo()),
                    e.getDetalle()
            });
        }
    }

    private void mostrarError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.PLAIN_MESSAGE);
    }
}