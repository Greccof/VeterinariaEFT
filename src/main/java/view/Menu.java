package view;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.JTable;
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

    private final DuenoController duenoController = new DuenoController();
    private final MascotaController mascotaController = new MascotaController();
    private final AtencionController atencionController = new AtencionController();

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

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        tabsMenu = new javax.swing.JTabbedPane();
        panelDuenos = new javax.swing.JPanel();
        panelCamposDueno = new javax.swing.JPanel();
        lblIdDueno = new javax.swing.JLabel();
        txtIdDueno = new javax.swing.JTextField();
        lblNombreDueno = new javax.swing.JLabel();
        txtNombreDueno = new javax.swing.JTextField();
        lblTelefono = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        lblEmail = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        panelBotonesDueno = new javax.swing.JPanel();
        btnAgregarDueno = new javax.swing.JButton();
        btnBuscarDueno = new javax.swing.JButton();
        btnEliminarDueno = new javax.swing.JButton();
        btnActualizarDueno = new javax.swing.JButton();
        scrollDuenos = new javax.swing.JScrollPane();
        tablaDuenos = new javax.swing.JTable();
        panelMascotas = new javax.swing.JPanel();
        panelCamposMascota = new javax.swing.JPanel();
        lblIdMascota = new javax.swing.JLabel();
        txtIdMascota = new javax.swing.JTextField();
        lblNombreMascota = new javax.swing.JLabel();
        txtNombreMascota = new javax.swing.JTextField();
        lblEdad = new javax.swing.JLabel();
        txtEdad = new javax.swing.JTextField();
        lblTipo = new javax.swing.JLabel();
        cmbTipo = new javax.swing.JComboBox<>();
        lblTamano = new javax.swing.JLabel();
        cmbTamano = new javax.swing.JComboBox<>();
        lblInterior = new javax.swing.JLabel();
        chkInterior = new javax.swing.JCheckBox();
        lblDueno = new javax.swing.JLabel();
        cmbDueno = new javax.swing.JComboBox<>();
        panelAccionesMascota = new javax.swing.JPanel();
        panelBotonesMascota = new javax.swing.JPanel();
        btnAgregarMascota = new javax.swing.JButton();
        btnBuscarMascota = new javax.swing.JButton();
        btnEliminarMascota = new javax.swing.JButton();
        btnActualizarMascota = new javax.swing.JButton();
        panelFiltro = new javax.swing.JPanel();
        lblFiltroDueno = new javax.swing.JLabel();
        cmbFiltroDueno = new javax.swing.JComboBox<>();
        btnFiltrar = new javax.swing.JButton();
        scrollMascotas = new javax.swing.JScrollPane();
        tablaMascotas = new javax.swing.JTable();
        panelAtenciones = new javax.swing.JPanel();
        panelCamposAtencion = new javax.swing.JPanel();
        lblIdAtencion = new javax.swing.JLabel();
        txtIdAtencion = new javax.swing.JTextField();
        lblFecha = new javax.swing.JLabel();
        txtFecha = new javax.swing.JTextField();
        lblMotivo = new javax.swing.JLabel();
        txtMotivo = new javax.swing.JTextField();
        lblCosto = new javax.swing.JLabel();
        txtCosto = new javax.swing.JTextField();
        lblMascota = new javax.swing.JLabel();
        cmbMascota = new javax.swing.JComboBox<>();
        panelBotonesAtencion = new javax.swing.JPanel();
        btnAgregarAtencion = new javax.swing.JButton();
        btnBuscarAtencion = new javax.swing.JButton();
        btnEliminarAtencion = new javax.swing.JButton();
        btnActualizarAtencion = new javax.swing.JButton();
        btnHistorialMascota = new javax.swing.JButton();
        btnMostrarTodasAtenciones = new javax.swing.JButton();
        scrollAtenciones = new javax.swing.JScrollPane();
        tablaAtenciones = new javax.swing.JTable();

        panelDuenos.setLayout(new java.awt.BorderLayout());

        panelCamposDueno.setLayout(new java.awt.GridLayout(4, 2));

        lblIdDueno.setText("ID");
        panelCamposDueno.add(lblIdDueno);

        txtIdDueno.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtIdDuenoActionPerformed(evt);
            }
        });
        panelCamposDueno.add(txtIdDueno);

        lblNombreDueno.setText("Nombre");
        panelCamposDueno.add(lblNombreDueno);

        txtNombreDueno.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNombreDuenoActionPerformed(evt);
            }
        });
        panelCamposDueno.add(txtNombreDueno);

        lblTelefono.setText("Teléfono");
        panelCamposDueno.add(lblTelefono);

        txtTelefono.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtTelefonoActionPerformed(evt);
            }
        });
        panelCamposDueno.add(txtTelefono);

        lblEmail.setText("Email");
        panelCamposDueno.add(lblEmail);

        txtEmail.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtEmailActionPerformed(evt);
            }
        });
        panelCamposDueno.add(txtEmail);

        panelDuenos.add(panelCamposDueno, java.awt.BorderLayout.NORTH);

        panelBotonesDueno.setLayout(new java.awt.GridLayout(1, 4));

        btnAgregarDueno.setText("Agregar");
        btnAgregarDueno.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarDuenoActionPerformed(evt);
            }
        });
        panelBotonesDueno.add(btnAgregarDueno);

        btnBuscarDueno.setText("Buscar");
        btnBuscarDueno.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarDuenoActionPerformed(evt);
            }
        });
        panelBotonesDueno.add(btnBuscarDueno);

        btnEliminarDueno.setText("Eliminar");
        btnEliminarDueno.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarDuenoActionPerformed(evt);
            }
        });
        panelBotonesDueno.add(btnEliminarDueno);

        btnActualizarDueno.setText("Actualizar");
        btnActualizarDueno.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarDuenoActionPerformed(evt);
            }
        });
        panelBotonesDueno.add(btnActualizarDueno);

        panelDuenos.add(panelBotonesDueno, java.awt.BorderLayout.SOUTH);

        tablaDuenos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nombre", "Teléfono", "Email"
            }
        ));
        scrollDuenos.setViewportView(tablaDuenos);

        panelDuenos.add(scrollDuenos, java.awt.BorderLayout.CENTER);

        tabsMenu.addTab("Dueños", panelDuenos);

        panelMascotas.setLayout(new java.awt.BorderLayout());

        panelCamposMascota.setLayout(new java.awt.GridLayout(7, 2));

        lblIdMascota.setText("ID");
        panelCamposMascota.add(lblIdMascota);
        panelCamposMascota.add(txtIdMascota);

        lblNombreMascota.setText("Nombre");
        panelCamposMascota.add(lblNombreMascota);
        panelCamposMascota.add(txtNombreMascota);

        lblEdad.setText("Edad");
        panelCamposMascota.add(lblEdad);
        panelCamposMascota.add(txtEdad);

        lblTipo.setText("Tipo");
        panelCamposMascota.add(lblTipo);

        cmbTipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Perro", "Gato" }));
        cmbTipo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbTipoActionPerformed(evt);
            }
        });
        panelCamposMascota.add(cmbTipo);

        lblTamano.setText("Tamaño");
        panelCamposMascota.add(lblTamano);

        cmbTamano.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pequeño", "Mediano", "Grande" }));
        cmbTamano.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbTamanoActionPerformed(evt);
            }
        });
        panelCamposMascota.add(cmbTamano);

        lblInterior.setText("Interior");
        panelCamposMascota.add(lblInterior);

        chkInterior.setText("Es de interior");
        panelCamposMascota.add(chkInterior);

        lblDueno.setText("Dueño");
        panelCamposMascota.add(lblDueno);

        panelCamposMascota.add(cmbDueno);
        cmbDueno.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbDuenoActionPerformed(evt);
            }
        });

        panelMascotas.add(panelCamposMascota, java.awt.BorderLayout.NORTH);

        panelAccionesMascota.setLayout(new java.awt.GridLayout(2, 1));

        panelBotonesMascota.setLayout(new java.awt.GridLayout(1, 4));

        btnAgregarMascota.setText("Agregar");
        btnAgregarMascota.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarMascotaActionPerformed(evt);
            }
        });
        panelBotonesMascota.add(btnAgregarMascota);

        btnBuscarMascota.setText("Buscar");
        btnBuscarMascota.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarMascotaActionPerformed(evt);
            }
        });
        panelBotonesMascota.add(btnBuscarMascota);

        btnEliminarMascota.setText("Eliminar");
        btnEliminarMascota.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarMascotaActionPerformed(evt);
            }
        });
        panelBotonesMascota.add(btnEliminarMascota);

        btnActualizarMascota.setText("Actualizar");
        btnActualizarMascota.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarMascotaActionPerformed(evt);
            }
        });
        panelBotonesMascota.add(btnActualizarMascota);

        panelAccionesMascota.add(panelBotonesMascota);

        panelFiltro.setLayout(new java.awt.GridLayout(1, 3));

        lblFiltroDueno.setText("Filtrar por dueño");
        panelFiltro.add(lblFiltroDueno);

        panelFiltro.add(cmbFiltroDueno);
        cmbFiltroDueno.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbFiltroDuenoActionPerformed(evt);
            }
        });

        btnFiltrar.setText("Filtrar");
        btnFiltrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFiltrarActionPerformed(evt);
            }
        });
        panelFiltro.add(btnFiltrar);

        panelAccionesMascota.add(panelFiltro);

        panelMascotas.add(panelAccionesMascota, java.awt.BorderLayout.SOUTH);

        tablaMascotas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nombre", "Edad", "Tipo", "Tamaño/Interior", "Dueño", "Costo consulta"
            }
        ));
        scrollMascotas.setViewportView(tablaMascotas);

        panelMascotas.add(scrollMascotas, java.awt.BorderLayout.CENTER);

        tabsMenu.addTab("Mascotas", panelMascotas);

        panelAtenciones.setLayout(new java.awt.BorderLayout());

        panelCamposAtencion.setLayout(new java.awt.GridLayout(5, 2));

        lblIdAtencion.setText("ID");
        panelCamposAtencion.add(lblIdAtencion);
        panelCamposAtencion.add(txtIdAtencion);

        lblFecha.setText("Fecha (AAAA-MM-DD)");
        panelCamposAtencion.add(lblFecha);
        panelCamposAtencion.add(txtFecha);

        lblMotivo.setText("Motivo");
        panelCamposAtencion.add(lblMotivo);
        panelCamposAtencion.add(txtMotivo);

        lblCosto.setText("Costo");
        panelCamposAtencion.add(lblCosto);
        panelCamposAtencion.add(txtCosto);

        lblMascota.setText("Mascota");
        panelCamposAtencion.add(lblMascota);

        panelCamposAtencion.add(cmbMascota);
        cmbMascota.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cmbMascotaActionPerformed(evt);
            }
        });

        panelAtenciones.add(panelCamposAtencion, java.awt.BorderLayout.NORTH);

        panelBotonesAtencion.setLayout(new java.awt.GridLayout(1, 6));

        btnAgregarAtencion.setText("Agregar");
        btnAgregarAtencion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarAtencionActionPerformed(evt);
            }
        });
        panelBotonesAtencion.add(btnAgregarAtencion);

        btnBuscarAtencion.setText("Buscar");
        btnBuscarAtencion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarAtencionActionPerformed(evt);
            }
        });
        panelBotonesAtencion.add(btnBuscarAtencion);

        btnEliminarAtencion.setText("Eliminar");
        btnEliminarAtencion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarAtencionActionPerformed(evt);
            }
        });
        panelBotonesAtencion.add(btnEliminarAtencion);

        btnActualizarAtencion.setText("Actualizar");
        btnActualizarAtencion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarAtencionActionPerformed(evt);
            }
        });
        panelBotonesAtencion.add(btnActualizarAtencion);

        btnHistorialMascota.setText("Historial mascota");
        btnHistorialMascota.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHistorialMascotaActionPerformed(evt);
            }
        });
        panelBotonesAtencion.add(btnHistorialMascota);

        btnMostrarTodasAtenciones.setText("Mostrar todas");
        btnMostrarTodasAtenciones.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnMostrarTodasAtencionesActionPerformed(evt);
            }
        });
        panelBotonesAtencion.add(btnMostrarTodasAtenciones);

        panelAtenciones.add(panelBotonesAtencion, java.awt.BorderLayout.SOUTH);

        tablaAtenciones.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Fecha", "Motivo", "Costo", "Mascota"
            }
        ));
        scrollAtenciones.setViewportView(tablaAtenciones);

        panelAtenciones.add(scrollAtenciones, java.awt.BorderLayout.CENTER);

        tabsMenu.addTab("Atenciones", panelAtenciones);

        getContentPane().add(tabsMenu);
    }// </editor-fold>//GEN-END:initComponents

    private void configurarMenu() {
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



    private void btnAgregarDuenoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarDuenoActionPerformed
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
    }//GEN-LAST:event_btnAgregarDuenoActionPerformed

    private void btnBuscarDuenoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarDuenoActionPerformed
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
    }//GEN-LAST:event_btnBuscarDuenoActionPerformed

    private void btnEliminarDuenoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarDuenoActionPerformed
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
    }//GEN-LAST:event_btnEliminarDuenoActionPerformed


    private void btnAgregarMascotaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarMascotaActionPerformed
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
    }//GEN-LAST:event_btnAgregarMascotaActionPerformed

    private void btnBuscarMascotaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarMascotaActionPerformed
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
    }//GEN-LAST:event_btnBuscarMascotaActionPerformed

    private void seleccionarDueno(int idDueno) {
        ArrayList<Dueno> duenos = duenoController.listar();

        for (int i = 0; i < duenos.size(); i++) {
            if (duenos.get(i).getIdDueno() == idDueno) {
                cmbDueno.setSelectedIndex(i);
                return;
            }
        }
    }

    private void btnEliminarMascotaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarMascotaActionPerformed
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
    }//GEN-LAST:event_btnEliminarMascotaActionPerformed

    private void btnFiltrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFiltrarActionPerformed
        Dueno dueno = (Dueno) cmbFiltroDueno.getSelectedItem();

        if (dueno == null || dueno.getIdDueno() == 0) {
            refrescarMascotas(mascotaController.listar());
        } else {
            refrescarMascotas(
                    mascotaController.listarPorDueno(dueno.getIdDueno()));
        }
    }//GEN-LAST:event_btnFiltrarActionPerformed


    private void btnAgregarAtencionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarAtencionActionPerformed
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
    }//GEN-LAST:event_btnAgregarAtencionActionPerformed

    private void btnBuscarAtencionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarAtencionActionPerformed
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
    }//GEN-LAST:event_btnBuscarAtencionActionPerformed

    private void seleccionarMascota(int idMascota) {
        ArrayList<Mascota> mascotas = mascotaController.listar();

        for (Mascota mascota : mascotas) {
            if (mascota.getIdMascota() == idMascota) {
                cmbMascota.setSelectedItem(mascota);
                return;
            }
        }
    }

    private void btnEliminarAtencionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarAtencionActionPerformed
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
    }//GEN-LAST:event_btnEliminarAtencionActionPerformed

    private void btnHistorialMascotaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHistorialMascotaActionPerformed
        Mascota mascota = (Mascota) cmbMascota.getSelectedItem();

        if (mascota == null) {
            JOptionPane.showMessageDialog(null, "Selecciona una mascota.");
            return;
        }

        ArrayList<Atencion> historial = atencionController.historialMascota(
                mascota.getIdMascota());
        refrescarAtenciones(historial);
    }//GEN-LAST:event_btnHistorialMascotaActionPerformed

    private void btnMostrarTodasAtencionesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMostrarTodasAtencionesActionPerformed
        refrescarAtenciones(atencionController.listar());
    }//GEN-LAST:event_btnMostrarTodasAtencionesActionPerformed

    private void btnActualizarDuenoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarDuenoActionPerformed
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
    }//GEN-LAST:event_btnActualizarDuenoActionPerformed

    private void btnActualizarMascotaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarMascotaActionPerformed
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
    }//GEN-LAST:event_btnActualizarMascotaActionPerformed

    private void btnActualizarAtencionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarAtencionActionPerformed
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
    }//GEN-LAST:event_btnActualizarAtencionActionPerformed

    private void actualizarCamposTipo() {
        boolean esPerro = cmbTipo.getSelectedIndex() == 0;
        cmbTamano.setEnabled(esPerro);
        chkInterior.setEnabled(!esPerro);
    }


    private void cmbTipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbTipoActionPerformed
        actualizarCamposTipo();
    }//GEN-LAST:event_cmbTipoActionPerformed

    private void cmbTamanoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbTamanoActionPerformed
    }//GEN-LAST:event_cmbTamanoActionPerformed

    private void cmbDuenoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbDuenoActionPerformed
    }//GEN-LAST:event_cmbDuenoActionPerformed

    private void cmbFiltroDuenoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbFiltroDuenoActionPerformed
    }//GEN-LAST:event_cmbFiltroDuenoActionPerformed

    private void cmbMascotaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cmbMascotaActionPerformed
    }//GEN-LAST:event_cmbMascotaActionPerformed
    private void txtIdDuenoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdDuenoActionPerformed
    }//GEN-LAST:event_txtIdDuenoActionPerformed

    private void txtNombreDuenoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombreDuenoActionPerformed
    }//GEN-LAST:event_txtNombreDuenoActionPerformed

    private void txtTelefonoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtTelefonoActionPerformed
    }//GEN-LAST:event_txtTelefonoActionPerformed

    private void txtEmailActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtEmailActionPerformed
    }//GEN-LAST:event_txtEmailActionPerformed

    private void txtIdMascotaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdMascotaActionPerformed
    }//GEN-LAST:event_txtIdMascotaActionPerformed

    private void txtNombreMascotaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombreMascotaActionPerformed
    }//GEN-LAST:event_txtNombreMascotaActionPerformed

    private void txtEdadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtEdadActionPerformed
    }//GEN-LAST:event_txtEdadActionPerformed

    private void txtIdAtencionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtIdAtencionActionPerformed
    }//GEN-LAST:event_txtIdAtencionActionPerformed

    private void txtFechaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFechaActionPerformed
    }//GEN-LAST:event_txtFechaActionPerformed

    private void txtMotivoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMotivoActionPerformed
    }//GEN-LAST:event_txtMotivoActionPerformed

    private void txtCostoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCostoActionPerformed
    }//GEN-LAST:event_txtCostoActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizarAtencion;
    private javax.swing.JButton btnActualizarDueno;
    private javax.swing.JButton btnActualizarMascota;
    private javax.swing.JButton btnAgregarAtencion;
    private javax.swing.JButton btnAgregarDueno;
    private javax.swing.JButton btnAgregarMascota;
    private javax.swing.JButton btnBuscarAtencion;
    private javax.swing.JButton btnBuscarDueno;
    private javax.swing.JButton btnBuscarMascota;
    private javax.swing.JButton btnEliminarAtencion;
    private javax.swing.JButton btnEliminarDueno;
    private javax.swing.JButton btnEliminarMascota;
    private javax.swing.JButton btnFiltrar;
    private javax.swing.JButton btnHistorialMascota;
    private javax.swing.JButton btnMostrarTodasAtenciones;
    private javax.swing.JCheckBox chkInterior;
    private javax.swing.JComboBox<model.Dueno> cmbDueno;
    private javax.swing.JComboBox<model.Dueno> cmbFiltroDueno;
    private javax.swing.JComboBox<model.Mascota> cmbMascota;
    private javax.swing.JComboBox<String> cmbTamano;
    private javax.swing.JComboBox<String> cmbTipo;
    private javax.swing.JLabel lblCosto;
    private javax.swing.JLabel lblDueno;
    private javax.swing.JLabel lblEdad;
    private javax.swing.JLabel lblEmail;
    private javax.swing.JLabel lblFecha;
    private javax.swing.JLabel lblFiltroDueno;
    private javax.swing.JLabel lblIdAtencion;
    private javax.swing.JLabel lblIdDueno;
    private javax.swing.JLabel lblIdMascota;
    private javax.swing.JLabel lblInterior;
    private javax.swing.JLabel lblMascota;
    private javax.swing.JLabel lblMotivo;
    private javax.swing.JLabel lblNombreDueno;
    private javax.swing.JLabel lblNombreMascota;
    private javax.swing.JLabel lblTamano;
    private javax.swing.JLabel lblTelefono;
    private javax.swing.JLabel lblTipo;
    private javax.swing.JPanel panelAccionesMascota;
    private javax.swing.JPanel panelAtenciones;
    private javax.swing.JPanel panelBotonesAtencion;
    private javax.swing.JPanel panelBotonesDueno;
    private javax.swing.JPanel panelBotonesMascota;
    private javax.swing.JPanel panelCamposAtencion;
    private javax.swing.JPanel panelCamposDueno;
    private javax.swing.JPanel panelCamposMascota;
    private javax.swing.JPanel panelDuenos;
    private javax.swing.JPanel panelFiltro;
    private javax.swing.JPanel panelMascotas;
    private javax.swing.JScrollPane scrollAtenciones;
    private javax.swing.JScrollPane scrollDuenos;
    private javax.swing.JScrollPane scrollMascotas;
    private javax.swing.JTable tablaAtenciones;
    private javax.swing.JTable tablaDuenos;
    private javax.swing.JTable tablaMascotas;
    private javax.swing.JTabbedPane tabsMenu;
    private javax.swing.JTextField txtCosto;
    private javax.swing.JTextField txtEdad;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtFecha;
    private javax.swing.JTextField txtIdAtencion;
    private javax.swing.JTextField txtIdDueno;
    private javax.swing.JTextField txtIdMascota;
    private javax.swing.JTextField txtMotivo;
    private javax.swing.JTextField txtNombreDueno;
    private javax.swing.JTextField txtNombreMascota;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
