package view;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import controller.AtencionController;
import controller.DuenoController;
import controller.MascotaController;
import model.Atencion;
import model.Dueno;
import model.Gato;
import model.Mascota;
import model.Perro;

public class Menu extends javax.swing.JFrame {
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private JTabbedPane tabsMenu;
    private JPanel panelDuenos;
    private JPanel panelMascotas;
    private JPanel panelAtenciones;
    private JPanel panelCamposDueno;
    private JPanel panelBotonesDueno;
    private JPanel panelCamposMascota;
    private JPanel panelAccionesMascota;
    private JPanel panelBotonesMascota;
    private JPanel panelFiltro;
    private JPanel panelCamposAtencion;
    private JPanel panelBotonesAtencion;
    private JLabel lblIdDueno;
    private JLabel lblNombreDueno;
    private JLabel lblTelefono;
    private JLabel lblEmail;
    private JLabel lblIdMascota;
    private JLabel lblNombreMascota;
    private JLabel lblEdad;
    private JLabel lblTipo;
    private JLabel lblTamano;
    private JLabel lblInterior;
    private JLabel lblDueno;
    private JLabel lblFiltroDueno;
    private JLabel lblIdAtencion;
    private JLabel lblFecha;
    private JLabel lblMotivo;
    private JLabel lblCosto;
    private JLabel lblMascota;
    private JTextField txtIdDueno;
    private JTextField txtNombreDueno;
    private JTextField txtTelefono;
    private JTextField txtEmail;
    private JButton btnAgregarDueno;
    private JButton btnBuscarDueno;
    private JButton btnEliminarDueno;
    private JButton btnActualizarDueno;
    private JTable tablaDuenos;
    private JScrollPane scrollDuenos;
    private JTextField txtIdMascota;
    private JTextField txtNombreMascota;
    private JTextField txtEdad;
    private JComboBox<String> cmbTipo;
    private JComboBox<String> cmbTamano;
    private JCheckBox chkInterior;
    private JComboBox<Dueno> cmbDueno;
    private JButton btnAgregarMascota;
    private JButton btnBuscarMascota;
    private JButton btnEliminarMascota;
    private JButton btnActualizarMascota;
    private JTable tablaMascotas;
    private JScrollPane scrollMascotas;
    private JComboBox<Dueno> cmbFiltroDueno;
    private JButton btnFiltrar;
    private JTextField txtIdAtencion;
    private JTextField txtFecha;
    private JTextField txtMotivo;
    private JTextField txtCosto;
    private JComboBox<Mascota> cmbMascota;
    private JButton btnAgregarAtencion;
    private JButton btnBuscarAtencion;
    private JButton btnEliminarAtencion;
    private JButton btnActualizarAtencion;
    private JButton btnHistorialMascota;
    private JButton btnMostrarTodasAtenciones;
    private JTable tablaAtenciones;
    private JScrollPane scrollAtenciones;
    // End of variables declaration//GEN-END:variables

    public Menu() {
        initComponents();
        configurarEdicionTablaDuenos(tablaDuenos);
        configurarEdicionTablaMascotas(tablaMascotas);
        configurarEdicionTablaAtenciones(tablaAtenciones);
        configurarMenu();
        setTitle("Veterinaria EFT");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(950, 600);
        setLocationRelativeTo(null);
    }

    private final DuenoController duenoController = new DuenoController();
    private final MascotaController mascotaController = new MascotaController();
    private final AtencionController atencionController = new AtencionController();

    private void configurarMenu() {
        btnAgregarDueno.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarDuenoActionPerformed(evt);
            }
        });
        btnBuscarDueno.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarDuenoActionPerformed(evt);
            }
        });
        btnActualizarDueno.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarDuenoActionPerformed(evt);
            }
        });
        btnEliminarDueno.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarDuenoActionPerformed(evt);
            }
        });

        btnAgregarMascota.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarMascotaActionPerformed(evt);
            }
        });
        btnBuscarMascota.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarMascotaActionPerformed(evt);
            }
        });
        btnActualizarMascota.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarMascotaActionPerformed(evt);
            }
        });
        btnEliminarMascota.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarMascotaActionPerformed(evt);
            }
        });
        btnFiltrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFiltrarActionPerformed(evt);
            }
        });

        btnAgregarAtencion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarAtencionActionPerformed(evt);
            }
        });
        btnBuscarAtencion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarAtencionActionPerformed(evt);
            }
        });
        btnActualizarAtencion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarAtencionActionPerformed(evt);
            }
        });
        btnEliminarAtencion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarAtencionActionPerformed(evt);
            }
        });
        btnHistorialMascota.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHistorialMascotaActionPerformed(evt);
            }
        });
        btnMostrarTodasAtenciones.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMostrarTodasAtencionesActionPerformed(evt);
            }
        });

        cmbTipo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                actualizarCamposTipo();
            }
        });

        actualizarCamposTipo();
        refrescarTodo();
    }

    private void configurarEdicionTablaDuenos(JTable tabla) {
        DefaultTableModel modelo = new DefaultTableModel(
                new Object[]{"ID", "Nombre", "Teléfono", "Email"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return columna != 0;
            }
        };

        tabla.setModel(modelo);
    }

    private void configurarEdicionTablaMascotas(JTable tabla) {
        DefaultTableModel modelo = new DefaultTableModel(
                new Object[]{"ID", "Nombre", "Edad", "Tipo", "Tamaño/Interior",
                    "Dueño", "Costo consulta"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return columna == 1 || columna == 2 || columna == 4;
            }
        };

        tabla.setModel(modelo);
    }

    private void configurarEdicionTablaAtenciones(JTable tabla) {
        DefaultTableModel modelo = new DefaultTableModel(
                new Object[]{"ID", "Fecha", "Motivo", "Costo", "Mascota"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return columna == 1 || columna == 2 || columna == 3;
            }
        };

        tabla.setModel(modelo);
    }

    private void refrescarTodo() {
        refrescarDuenos();
        refrescarMascotas(mascotaController.listar());
        refrescarAtenciones(atencionController.listar());
    }

    private void refrescarDuenos() {
        DefaultTableModel modelo = (DefaultTableModel) tablaDuenos.getModel();
        modelo.setRowCount(0);
        cmbDueno.removeAllItems();
        cmbFiltroDueno.removeAllItems();
        cmbFiltroDueno.addItem(new Dueno(0, "Todos los dueños", "", ""));

        for (Dueno dueno : duenoController.listar()) {
            modelo.addRow(new Object[]{
                dueno.getIdDueno(),
                dueno.getNombre(),
                dueno.getTelefono(),
                dueno.getEmail()
            });
            cmbDueno.addItem(dueno);
            cmbFiltroDueno.addItem(dueno);
        }

        refrescarComboMascotas();
    }

    private void refrescarComboMascotas() {
        cmbMascota.removeAllItems();
        for (Mascota mascota : mascotaController.listar()) {
            cmbMascota.addItem(mascota);
        }
    }

    private void refrescarMascotas(ArrayList<Mascota> mascotas) {
        DefaultTableModel modelo = (DefaultTableModel) tablaMascotas.getModel();
        modelo.setRowCount(0);

        for (Mascota mascota : mascotas) {
            String detalle;

            if (mascota instanceof Perro) {
                Perro perro = (Perro) mascota;
                detalle = perro.getTamano();
            } else {
                Gato gato = (Gato) mascota;
                if (gato.isEsInterior()) {
                    detalle = "Interior";
                } else {
                    detalle = "Exterior";
                }
            }

            Dueno dueno = duenoController.buscarPorId(mascota.getIdDueno());
            String nombreDueno = "";

            if (dueno != null) {
                nombreDueno = dueno.getNombre();
            }

            modelo.addRow(new Object[]{
                mascota.getIdMascota(),
                mascota.getNombre(),
                mascota.getEdad(),
                mascota.getTipo(),
                detalle,
                nombreDueno,
                mascota.calcularCostoConsulta()
            });
        }

        refrescarComboMascotas();
    }

    private void refrescarAtenciones(ArrayList<Atencion> atenciones) {
        DefaultTableModel modelo = (DefaultTableModel) tablaAtenciones.getModel();
        modelo.setRowCount(0);

        for (Atencion atencion : atenciones) {
            Mascota mascota = mascotaController.buscarPorId(atencion.getIdMascota());
            String nombreMascota = "";

            if (mascota != null) {
                nombreMascota = mascota.getNombre();
            }

            modelo.addRow(new Object[]{
                atencion.getIdAtencion(),
                atencion.getFecha(),
                atencion.getMotivo(),
                atencion.getCosto(),
                nombreMascota
            });
        }
    }



    private void btnAgregarDuenoActionPerformed(java.awt.event.ActionEvent evt) {
        String nombre = txtNombreDueno.getText();
        String telefono = txtTelefono.getText();
        String email = txtEmail.getText();

        if (nombre.isEmpty() || telefono.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "El nombre, teléfono y email no pueden quedar vacíos.");
            return;
        }

        Dueno dueno = new Dueno(0, nombre, telefono, email);
        if (duenoController.insertar(dueno)) {
            JOptionPane.showMessageDialog(null, "Registro agregado");
            refrescarTodo();
        } else {
            JOptionPane.showMessageDialog(null, "No se pudo agregar el registro");
        }
    }

    private void btnBuscarDuenoActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int idDueno = Integer.parseInt(txtIdDueno.getText());
            Dueno dueno = duenoController.buscarPorId(idDueno);

            if (dueno == null) {
                JOptionPane.showMessageDialog(null, "No se encontró el dueño.");
                return;
            }

            txtNombreDueno.setText(dueno.getNombre());
            txtTelefono.setText(dueno.getTelefono());
            txtEmail.setText(dueno.getEmail());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Ingresa un ID numérico.");
        }
    }

    private void btnEliminarDuenoActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int idDueno = Integer.parseInt(txtIdDueno.getText());
            if (duenoController.eliminar(idDueno)) {
                JOptionPane.showMessageDialog(null, "Registro eliminado");
                refrescarTodo();
            } else {
                JOptionPane.showMessageDialog(null, "No se pudo eliminar el registro");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Ingresa un ID numérico.");
        }
    }


    private void btnAgregarMascotaActionPerformed(java.awt.event.ActionEvent evt) {
        String nombre = txtNombreMascota.getText();
        String edadTexto = txtEdad.getText();

        if (nombre.isEmpty() || edadTexto.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "El nombre y la edad no pueden quedar vacíos.");
            return;
        }

        Dueno dueno = (Dueno) cmbDueno.getSelectedItem();
        if (dueno == null) {
            JOptionPane.showMessageDialog(null,
                    "Primero agrega o selecciona un dueño.");
            return;
        }

        try {
            int edad = Integer.parseInt(edadTexto);
            Mascota mascota;

            if (cmbTipo.getSelectedIndex() == 0) {
                String tamano = (String) cmbTamano.getSelectedItem();
                mascota = new Perro(0, nombre, edad, dueno.getIdDueno(), tamano);
            } else {
                boolean esInterior = chkInterior.isSelected();
                mascota = new Gato(0, nombre, edad, dueno.getIdDueno(), esInterior);
            }

            if (mascotaController.insertar(mascota)) {
                JOptionPane.showMessageDialog(null, "Registro agregado");
                refrescarTodo();
            } else {
                JOptionPane.showMessageDialog(null, "No se pudo agregar el registro");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "La edad debe ser un número.");
        }
    }

    private void btnBuscarMascotaActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int idMascota = Integer.parseInt(txtIdMascota.getText());
            Mascota mascota = mascotaController.buscarPorId(idMascota);

            if (mascota == null) {
                JOptionPane.showMessageDialog(null, "No se encontró la mascota.");
                return;
            }

            txtNombreMascota.setText(mascota.getNombre());
            txtEdad.setText(String.valueOf(mascota.getEdad()));
            cmbTipo.setSelectedItem(mascota.getTipo());

            if (mascota instanceof Perro) {
                Perro perro = (Perro) mascota;
                cmbTamano.setSelectedItem(perro.getTamano());
            } else {
                Gato gato = (Gato) mascota;
                chkInterior.setSelected(gato.isEsInterior());
            }

            seleccionarDueno(mascota.getIdDueno());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Ingresa un ID numérico.");
        }
    }

    private void seleccionarDueno(int idDueno) {
        ArrayList<Dueno> duenos = duenoController.listar();

        for (int i = 0; i < duenos.size(); i++) {
            if (duenos.get(i).getIdDueno() == idDueno) {
                cmbDueno.setSelectedIndex(i);
                return;
            }
        }
    }

    private void btnEliminarMascotaActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int idMascota = Integer.parseInt(txtIdMascota.getText());
            if (mascotaController.eliminar(idMascota)) {
                JOptionPane.showMessageDialog(null, "Registro eliminado");
                refrescarTodo();
            } else {
                JOptionPane.showMessageDialog(null, "No se pudo eliminar el registro");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Ingresa un ID numérico.");
        }
    }

    private void btnFiltrarActionPerformed(java.awt.event.ActionEvent evt) {
        Dueno dueno = (Dueno) cmbFiltroDueno.getSelectedItem();

        if (dueno == null || dueno.getIdDueno() == 0) {
            refrescarMascotas(mascotaController.listar());
        } else {
            refrescarMascotas(
                    mascotaController.listarPorDueno(dueno.getIdDueno()));
        }
    }


    private void btnAgregarAtencionActionPerformed(java.awt.event.ActionEvent evt) {
        String fechaTexto = txtFecha.getText();
        String motivo = txtMotivo.getText();
        String costoTexto = txtCosto.getText();

        if (fechaTexto.isEmpty() || motivo.isEmpty() || costoTexto.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "La fecha, motivo y costo no pueden quedar vacíos.");
            return;
        }

        Mascota mascota = (Mascota) cmbMascota.getSelectedItem();

        if (mascota == null) {
            JOptionPane.showMessageDialog(null, "Primero agrega una mascota.");
            return;
        }

        try {
            LocalDate fecha = LocalDate.parse(fechaTexto);
            int costo = Integer.parseInt(costoTexto);
            Atencion atencion = new Atencion(0, fecha, motivo, costo,
                    mascota.getIdMascota());
            if (atencionController.insertar(atencion)) {
                JOptionPane.showMessageDialog(null, "Registro agregado");
                refrescarTodo();
            } else {
                JOptionPane.showMessageDialog(null, "No se pudo agregar el registro");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "El costo debe ser un número.");
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(null,
                    "La fecha debe tener formato AAAA-MM-DD.");
        }
    }

    private void btnBuscarAtencionActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int idAtencion = Integer.parseInt(txtIdAtencion.getText());
            Atencion atencion = atencionController.buscarPorId(idAtencion);

            if (atencion == null) {
                JOptionPane.showMessageDialog(null, "No se encontró la atención.");
                return;
            }

            txtFecha.setText(atencion.getFecha().toString());
            txtMotivo.setText(atencion.getMotivo());
            txtCosto.setText(String.valueOf(atencion.getCosto()));
            seleccionarMascota(atencion.getIdMascota());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Ingresa un ID numérico.");
        }
    }

    private void seleccionarMascota(int idMascota) {
        ArrayList<Mascota> mascotas = mascotaController.listar();

        for (Mascota mascota : mascotas) {
            if (mascota.getIdMascota() == idMascota) {
                cmbMascota.setSelectedItem(mascota);
                return;
            }
        }
    }

    private void btnEliminarAtencionActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            int idAtencion = Integer.parseInt(txtIdAtencion.getText());
            if (atencionController.eliminar(idAtencion)) {
                JOptionPane.showMessageDialog(null, "Registro eliminado");
                refrescarTodo();
            } else {
                JOptionPane.showMessageDialog(null, "No se pudo eliminar el registro");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Ingresa un ID numérico.");
        }
    }

    private void btnHistorialMascotaActionPerformed(java.awt.event.ActionEvent evt) {
        Mascota mascota = (Mascota) cmbMascota.getSelectedItem();

        if (mascota == null) {
            JOptionPane.showMessageDialog(null, "Selecciona una mascota.");
            return;
        }

        ArrayList<Atencion> historial = atencionController.historialMascota(
                mascota.getIdMascota());
        refrescarAtenciones(historial);
    }

    private void btnMostrarTodasAtencionesActionPerformed(java.awt.event.ActionEvent evt) {
        refrescarAtenciones(atencionController.listar());
    }

    private void btnActualizarDuenoActionPerformed(java.awt.event.ActionEvent evt) {
        if (tablaDuenos.isEditing()) {
            tablaDuenos.getCellEditor().stopCellEditing();
        }
        int fila = tablaDuenos.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(null, "Debes seleccionar una fila");
            return;
        }
        DefaultTableModel modelo = (DefaultTableModel) tablaDuenos.getModel();
        int idDueno = Integer.parseInt(modelo.getValueAt(fila, 0).toString());
        String nombre = modelo.getValueAt(fila, 1).toString();
        String telefono = modelo.getValueAt(fila, 2).toString();
        String email = modelo.getValueAt(fila, 3).toString();

        if (nombre.isEmpty() || telefono.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "No puedes dejar los datos vacíos.");
            refrescarDuenos();
            return;
        }

        Dueno dueno = new Dueno(idDueno, nombre, telefono, email);

        if (!duenoController.actualizar(dueno)) {
            JOptionPane.showMessageDialog(null,
                    "No se pudo actualizar el dueño.");
            refrescarDuenos();
        } else {
            JOptionPane.showMessageDialog(null, "Registro actualizado");
        }
    }

    private void btnActualizarMascotaActionPerformed(java.awt.event.ActionEvent evt) {
        if (tablaMascotas.isEditing()) {
            tablaMascotas.getCellEditor().stopCellEditing();
        }
        int fila = tablaMascotas.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(null, "Debes seleccionar una fila");
            return;
        }
        DefaultTableModel modelo = (DefaultTableModel) tablaMascotas.getModel();
        int idMascota = Integer.parseInt(modelo.getValueAt(fila, 0).toString());
        String nombre = modelo.getValueAt(fila, 1).toString();
        String edadTexto = modelo.getValueAt(fila, 2).toString();
        String tipo = modelo.getValueAt(fila, 3).toString();
        String detalle = modelo.getValueAt(fila, 4).toString();
        Mascota mascotaAnterior = mascotaController.buscarPorId(idMascota);

        if (nombre.isEmpty() || edadTexto.isEmpty() || detalle.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "No puedes dejar los datos vacíos.");
            refrescarMascotas(mascotaController.listar());
            return;
        }

        if (mascotaAnterior == null) {
            refrescarMascotas(mascotaController.listar());
            return;
        }

        try {
            int edad = Integer.parseInt(edadTexto);
            Mascota mascota;

            if (tipo.equals("Perro")) {
                mascota = new Perro(idMascota, nombre, edad,
                        mascotaAnterior.getIdDueno(), detalle);
            } else {
                boolean esInterior = detalle.equals("Interior");
                mascota = new Gato(idMascota, nombre, edad,
                        mascotaAnterior.getIdDueno(), esInterior);
            }

            if (!mascotaController.actualizar(mascota)) {
                JOptionPane.showMessageDialog(null,
                        "No se pudo actualizar la mascota.");
                refrescarMascotas(mascotaController.listar());
            } else {
                JOptionPane.showMessageDialog(null, "Registro actualizado");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null,
                    "La edad debe ser un número.");
            refrescarMascotas(mascotaController.listar());
        }
    }

    private void btnActualizarAtencionActionPerformed(java.awt.event.ActionEvent evt) {
        if (tablaAtenciones.isEditing()) {
            tablaAtenciones.getCellEditor().stopCellEditing();
        }
        int fila = tablaAtenciones.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(null, "Debes seleccionar una fila");
            return;
        }
        DefaultTableModel modelo = (DefaultTableModel) tablaAtenciones.getModel();
        int idAtencion = Integer.parseInt(modelo.getValueAt(fila, 0).toString());
        String fechaTexto = modelo.getValueAt(fila, 1).toString();
        String motivo = modelo.getValueAt(fila, 2).toString();
        String costoTexto = modelo.getValueAt(fila, 3).toString();
        Atencion atencionAnterior = atencionController.buscarPorId(idAtencion);

        if (fechaTexto.isEmpty() || motivo.isEmpty() || costoTexto.isEmpty()) {
            JOptionPane.showMessageDialog(null,
                    "No puedes dejar los datos vacíos.");
            refrescarAtenciones(atencionController.listar());
            return;
        }

        if (atencionAnterior == null) {
            refrescarAtenciones(atencionController.listar());
            return;
        }

        try {
            LocalDate fecha = LocalDate.parse(fechaTexto);
            int costo = Integer.parseInt(costoTexto);
            Atencion atencion = new Atencion(idAtencion, fecha, motivo,
                    costo, atencionAnterior.getIdMascota());

            if (!atencionController.actualizar(atencion)) {
                JOptionPane.showMessageDialog(null,
                        "No se pudo actualizar la atención.");
                refrescarAtenciones(atencionController.listar());
            } else {
                JOptionPane.showMessageDialog(null, "Registro actualizado");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null,
                    "El costo debe ser un número.");
            refrescarAtenciones(atencionController.listar());
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(null,
                    "La fecha debe tener formato AAAA-MM-DD.");
            refrescarAtenciones(atencionController.listar());
        }
    }

    private void actualizarCamposTipo() {
        boolean esPerro = cmbTipo.getSelectedIndex() == 0;
        cmbTamano.setEnabled(esPerro);
        chkInterior.setEnabled(!esPerro);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        setLayout(new BorderLayout());
        tabsMenu = new JTabbedPane();
        panelDuenos = new JPanel(new BorderLayout());
        panelMascotas = new JPanel(new BorderLayout());
        panelAtenciones = new JPanel(new BorderLayout());

        panelCamposDueno = new JPanel(new GridLayout(4, 2, 8, 8));
        lblIdDueno = new JLabel("ID (solo para buscar o eliminar)");
        txtIdDueno = new JTextField();
        lblNombreDueno = new JLabel("Nombre");
        txtNombreDueno = new JTextField();
        lblTelefono = new JLabel("Teléfono");
        txtTelefono = new JTextField();
        lblEmail = new JLabel("Email");
        txtEmail = new JTextField();
        panelCamposDueno.add(lblIdDueno);
        panelCamposDueno.add(txtIdDueno);
        panelCamposDueno.add(lblNombreDueno);
        panelCamposDueno.add(txtNombreDueno);
        panelCamposDueno.add(lblTelefono);
        panelCamposDueno.add(txtTelefono);
        panelCamposDueno.add(lblEmail);
        panelCamposDueno.add(txtEmail);

        panelBotonesDueno = new JPanel(new GridLayout(1, 4, 8, 8));
        btnAgregarDueno = new JButton("Agregar");
        btnBuscarDueno = new JButton("Buscar");
        btnEliminarDueno = new JButton("Eliminar");
        btnActualizarDueno = new JButton("Actualizar");
        panelBotonesDueno.add(btnAgregarDueno);
        panelBotonesDueno.add(btnBuscarDueno);
        panelBotonesDueno.add(btnEliminarDueno);
        panelBotonesDueno.add(btnActualizarDueno);

        tablaDuenos = new JTable(new DefaultTableModel(
                new Object[][]{}, new String[]{"ID", "Nombre", "Teléfono", "Email"}
        ));
        scrollDuenos = new JScrollPane(tablaDuenos);
        panelDuenos.add(panelCamposDueno, BorderLayout.NORTH);
        panelDuenos.add(panelBotonesDueno, BorderLayout.SOUTH);
        panelDuenos.add(scrollDuenos, BorderLayout.CENTER);
        tabsMenu.addTab("Dueños", panelDuenos);

        panelCamposMascota = new JPanel(new GridLayout(7, 2, 8, 8));
        lblIdMascota = new JLabel("ID (solo para buscar o eliminar)");
        txtIdMascota = new JTextField();
        lblNombreMascota = new JLabel("Nombre");
        txtNombreMascota = new JTextField();
        lblEdad = new JLabel("Edad");
        txtEdad = new JTextField();
        lblTipo = new JLabel("Tipo");
        cmbTipo = new JComboBox<>(new String[]{"Perro", "Gato"});
        lblTamano = new JLabel("Tamaño");
        cmbTamano = new JComboBox<>(new String[]{"Pequeño", "Mediano", "Grande"});
        lblInterior = new JLabel("Interior");
        chkInterior = new JCheckBox("Es de interior");
        lblDueno = new JLabel("Dueño");
        cmbDueno = new JComboBox<>();
        panelCamposMascota.add(lblIdMascota);
        panelCamposMascota.add(txtIdMascota);
        panelCamposMascota.add(lblNombreMascota);
        panelCamposMascota.add(txtNombreMascota);
        panelCamposMascota.add(lblEdad);
        panelCamposMascota.add(txtEdad);
        panelCamposMascota.add(lblTipo);
        panelCamposMascota.add(cmbTipo);
        panelCamposMascota.add(lblTamano);
        panelCamposMascota.add(cmbTamano);
        panelCamposMascota.add(lblInterior);
        panelCamposMascota.add(chkInterior);
        panelCamposMascota.add(lblDueno);
        panelCamposMascota.add(cmbDueno);

        panelBotonesMascota = new JPanel(new GridLayout(1, 4, 8, 8));
        btnAgregarMascota = new JButton("Agregar");
        btnBuscarMascota = new JButton("Buscar");
        btnEliminarMascota = new JButton("Eliminar");
        btnActualizarMascota = new JButton("Actualizar");
        panelBotonesMascota.add(btnAgregarMascota);
        panelBotonesMascota.add(btnBuscarMascota);
        panelBotonesMascota.add(btnEliminarMascota);
        panelBotonesMascota.add(btnActualizarMascota);

        panelFiltro = new JPanel(new GridLayout(1, 3, 8, 8));
        lblFiltroDueno = new JLabel("Filtrar por dueño");
        cmbFiltroDueno = new JComboBox<>();
        btnFiltrar = new JButton("Filtrar");
        panelFiltro.add(lblFiltroDueno);
        panelFiltro.add(cmbFiltroDueno);
        panelFiltro.add(btnFiltrar);

        panelAccionesMascota = new JPanel(new GridLayout(2, 1, 8, 8));
        panelAccionesMascota.add(panelBotonesMascota);
        panelAccionesMascota.add(panelFiltro);

        tablaMascotas = new JTable(new DefaultTableModel(
                new Object[][]{}, new String[]{"ID", "Nombre", "Edad", "Tipo", "Tamaño/Interior", "Dueño", "Costo consulta"}
        ));
        scrollMascotas = new JScrollPane(tablaMascotas);
        panelMascotas.add(panelCamposMascota, BorderLayout.NORTH);
        panelMascotas.add(panelAccionesMascota, BorderLayout.SOUTH);
        panelMascotas.add(scrollMascotas, BorderLayout.CENTER);
        tabsMenu.addTab("Mascotas", panelMascotas);

        panelCamposAtencion = new JPanel(new GridLayout(5, 2, 8, 8));
        lblIdAtencion = new JLabel("ID (solo para buscar o eliminar)");
        txtIdAtencion = new JTextField();
        lblFecha = new JLabel("Fecha (AAAA-MM-DD)");
        txtFecha = new JTextField();
        lblMotivo = new JLabel("Motivo");
        txtMotivo = new JTextField();
        lblCosto = new JLabel("Costo");
        txtCosto = new JTextField();
        lblMascota = new JLabel("Mascota");
        cmbMascota = new JComboBox<>();
        panelCamposAtencion.add(lblIdAtencion);
        panelCamposAtencion.add(txtIdAtencion);
        panelCamposAtencion.add(lblFecha);
        panelCamposAtencion.add(txtFecha);
        panelCamposAtencion.add(lblMotivo);
        panelCamposAtencion.add(txtMotivo);
        panelCamposAtencion.add(lblCosto);
        panelCamposAtencion.add(txtCosto);
        panelCamposAtencion.add(lblMascota);
        panelCamposAtencion.add(cmbMascota);

        panelBotonesAtencion = new JPanel(new GridLayout(1, 6, 8, 8));
        btnAgregarAtencion = new JButton("Agregar");
        btnBuscarAtencion = new JButton("Buscar");
        btnEliminarAtencion = new JButton("Eliminar");
        btnActualizarAtencion = new JButton("Actualizar");
        btnHistorialMascota = new JButton("Historial mascota");
        btnMostrarTodasAtenciones = new JButton("Mostrar todas");
        panelBotonesAtencion.add(btnAgregarAtencion);
        panelBotonesAtencion.add(btnBuscarAtencion);
        panelBotonesAtencion.add(btnEliminarAtencion);
        panelBotonesAtencion.add(btnActualizarAtencion);
        panelBotonesAtencion.add(btnHistorialMascota);
        panelBotonesAtencion.add(btnMostrarTodasAtenciones);

        tablaAtenciones = new JTable(new DefaultTableModel(
                new Object[][]{}, new String[]{"ID", "Fecha", "Motivo", "Costo", "Mascota"}
        ));
        scrollAtenciones = new JScrollPane(tablaAtenciones);
        panelAtenciones.add(panelCamposAtencion, BorderLayout.NORTH);
        panelAtenciones.add(panelBotonesAtencion, BorderLayout.SOUTH);
        panelAtenciones.add(scrollAtenciones, BorderLayout.CENTER);
        tabsMenu.addTab("Atenciones", panelAtenciones);

        add(tabsMenu, BorderLayout.CENTER);
    }
    // </editor-fold>//GEN-END:initComponents
}
