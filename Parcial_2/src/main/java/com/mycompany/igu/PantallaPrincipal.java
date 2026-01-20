package com.mycompany.igu;

import com.mycompany.dominio.Moneda;
import com.mycompany.persistencia.ManejadorArchivo;
import com.mycompany.persistencia.Scraper;
import java.awt.Font;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class PantallaPrincipal extends javax.swing.JFrame {

    private DefaultTableModel modeloTabla;
    private final Map<String, String> MONEDAS_DESEADAS = new LinkedHashMap<>();

    // Formateador de números para manejar correctamente los decimales y miles.
    // Usamos Locale.GERMANY como ejemplo de un locale que usa ',' para decimales.
    private final NumberFormat numberFormat = NumberFormat.getInstance(Locale.GERMANY); 
    
    public PantallaPrincipal() {
        MONEDAS_DESEADAS.put("BRL", "Real Brasileño");
        MONEDAS_DESEADAS.put("ARS", "Peso Argentino");
        MONEDAS_DESEADAS.put("USD", "Dólar Estadounidense");
        MONEDAS_DESEADAS.put("GBP", "Libra Esterlina");
        MONEDAS_DESEADAS.put("EUR", "Euro");
        MONEDAS_DESEADAS.put("JPY", "Yen Japonés");

        initComponents();
        personalizarUI();
        inicializarTabla();
        cargarDatosIniciales();
        
        // Configurar el formateador para tener 2 decimales
        numberFormat.setMaximumFractionDigits(2);
        numberFormat.setMinimumFractionDigits(2);
    }

    private void personalizarUI() {
        tblMonedas.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        tblMonedas.setRowHeight(25);
        tblMonedas.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
    }

    private void inicializarTabla() {
        modeloTabla = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        modeloTabla.addColumn("Moneda");
        modeloTabla.addColumn("Valor en Pesos (ARS)");
        // ---- NUEVA COLUMNA ----
        modeloTabla.addColumn("Equivalente al Monto Ingresado");
        tblMonedas.setModel(modeloTabla);
    }

    private void cargarDatosIniciales() {
        List<Moneda> monedasGuardadas = ManejadorArchivo.leerDatos();
        if (!monedasGuardadas.isEmpty()) {
            actualizarTabla(monedasGuardadas);
        } else {
            actualizarCotizacionesDesdeAPI();
        }
    }

    private void actualizarCotizacionesDesdeAPI() {
        JOptionPane.showMessageDialog(this, "Actualizando tasas de cambio desde la API...", "Información", JOptionPane.INFORMATION_MESSAGE);

        Map<String, Double> tasasDesdeApi = Scraper.obtenerTasasDeCambio();

        if (tasasDesdeApi.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No se pudieron obtener los datos. Verifique su conexión a internet.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        List<Moneda> listaMonedas = new ArrayList<>();
        for (Map.Entry<String, String> entry : MONEDAS_DESEADAS.entrySet()) {
            String codigo = entry.getKey();
            String nombre = entry.getValue();
            double valorEnArs;

            if (codigo.equals("ARS")) {
                valorEnArs = 1.0;
            } else {
                double tasaContraArs = tasasDesdeApi.getOrDefault(codigo, 0.0);
                valorEnArs = (tasaContraArs > 0) ? (1 / tasaContraArs) : 0.0;
            }
            listaMonedas.add(new Moneda(nombre, valorEnArs));
        }

        actualizarTabla(listaMonedas);
        JOptionPane.showMessageDialog(this, "Datos actualizados correctamente.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }

    private void actualizarTabla(List<Moneda> listaMonedas) {
        modeloTabla.setRowCount(0);
        for (Moneda moneda : listaMonedas) {
            Object[] fila = {
                moneda.getNombre(),
                // Usamos el formateador para asegurar el formato con coma decimal
                numberFormat.format(moneda.getTasaDeCambio()),
                // La nueva columna inicialmente vacía
                "" 
            };
            modeloTabla.addRow(fila);
        }
    }
    
    private List<Moneda> obtenerDatosDeTabla() {
        List<Moneda> lista = new ArrayList<>();
        for (int i = 0; i < modeloTabla.getRowCount(); i++) {
            String nombre = (String) modeloTabla.getValueAt(i, 0);
            String valorString = (String) modeloTabla.getValueAt(i, 1);
            try {
                // Usamos el formateador para convertir de nuevo a double
                double tasa = numberFormat.parse(valorString).doubleValue();
                lista.add(new Moneda(nombre, tasa));
            } catch(ParseException e) {
                System.err.println("Error al parsear el valor de la tabla: " + valorString);
            }
        }
        return lista;
    }
    

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">                          
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblMonedas = new javax.swing.JTable();
        btnActualizar = new javax.swing.JButton();
        btnGuardarTxt = new javax.swing.JButton();
        btnAgregar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        lblMonto = new javax.swing.JLabel();
        txtMontoAConvertir = new javax.swing.JTextField();
        btnConvertir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Cotizaciones vs Peso Argentino");

        tblMonedas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(tblMonedas);

        btnActualizar.setText("Actualizar Datos");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });

        btnGuardarTxt.setText("Guardar en TXT");
        btnGuardarTxt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarTxtActionPerformed(evt);
            }
        });

        btnAgregar.setText("Agregar");
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });

        btnModificar.setText("Modificar");
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Valor de Monedas Extranjeras en Pesos Argentinos");

        lblMonto.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblMonto.setText("Monto en ARS a convertir:");

        txtMontoAConvertir.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        btnConvertir.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnConvertir.setText("Convertir");
        btnConvertir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConvertirActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 606, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblMonto)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtMontoAConvertir, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnConvertir)
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnActualizar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnGuardarTxt, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnAgregar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnModificar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnEliminar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMonto)
                    .addComponent(txtMontoAConvertir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnConvertir, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 12, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnGuardarTxt, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(btnAgregar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnModificar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEliminar))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>                        

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {                                              
        actualizarCotizacionesDesdeAPI();
    }                                             

    private void btnGuardarTxtActionPerformed(java.awt.event.ActionEvent evt) {                                              
        List<Moneda> monedasActuales = obtenerDatosDeTabla();
        ManejadorArchivo.guardarDatos(monedasActuales);
        JOptionPane.showMessageDialog(this,
            "Datos guardados en cotizaciones_globales.txt",
            "Guardado", JOptionPane.INFORMATION_MESSAGE);
    }                                             

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {                                           
        String nombre = JOptionPane.showInputDialog(this, "Ingrese el nombre de la moneda:", "Agregar Moneda", JOptionPane.PLAIN_MESSAGE);
        if (nombre != null && !nombre.trim().isEmpty()) {
            String valorStr = JOptionPane.showInputDialog(this, "Ingrese el valor en ARS:", "Agregar Moneda", JOptionPane.PLAIN_MESSAGE);
            try {
                // Validar y formatear el valor ingresado
                double valorDouble = Double.parseDouble(valorStr.replace(',', '.'));
                Object[] nuevaFila = {nombre.trim(), numberFormat.format(valorDouble), ""};
                modeloTabla.addRow(nuevaFila);
            } catch (NumberFormatException | NullPointerException e) {
                 JOptionPane.showMessageDialog(this, "Valor no válido. Ingrese un número correcto.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }                                          

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {                                             
        int filaSeleccionada = tblMonedas.getSelectedRow();
        if (filaSeleccionada >= 0) {
            String nombreActual = (String) modeloTabla.getValueAt(filaSeleccionada, 0);
            String valorActual = (String) modeloTabla.getValueAt(filaSeleccionada, 1);

            String nuevoNombre = (String) JOptionPane.showInputDialog(this, "Modificar nombre:", "Modificar Moneda", JOptionPane.PLAIN_MESSAGE, null, null, nombreActual);
            String nuevoValorStr = (String) JOptionPane.showInputDialog(this, "Modificar valor en ARS:", "Modificar Moneda", JOptionPane.PLAIN_MESSAGE, null, null, valorActual);

            modeloTabla.setValueAt(nuevoNombre != null ? nuevoNombre : nombreActual, filaSeleccionada, 0);
            if (nuevoValorStr != null) {
                try {
                    double valorDouble = Double.parseDouble(nuevoValorStr.replace(',', '.'));
                    modeloTabla.setValueAt(numberFormat.format(valorDouble), filaSeleccionada, 1);
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "Valor no válido. Se mantendrá el valor anterior.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }

        } else {
            JOptionPane.showMessageDialog(this, "Debe seleccionar una fila para modificar.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }                                            

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {                                            
        int filaSeleccionada = tblMonedas.getSelectedRow();
        if (filaSeleccionada >= 0) {
            int confirmacion = JOptionPane.showConfirmDialog(this, "¿Está seguro de que desea eliminar la fila seleccionada?", "Confirmar Eliminación", JOptionPane.YES_NO_OPTION);
            if (confirmacion == JOptionPane.YES_OPTION) {
                modeloTabla.removeRow(filaSeleccionada);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Debe seleccionar una fila para eliminar.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }                                           

    // ---- NUEVO MÉTODO PARA EL BOTÓN CONVERTIR ----
    private void btnConvertirActionPerformed(java.awt.event.ActionEvent evt) {                                             
        String montoStr = txtMontoAConvertir.getText().trim();
        if (montoStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, ingrese un monto para convertir.", "Campo Vacío", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            // Reemplazar coma por punto para el parseo
            double montoAConvertir = Double.parseDouble(montoStr.replace(',', '.'));

            if (modeloTabla.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "No hay monedas en la tabla para convertir.", "Tabla Vacía", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Iterar sobre la tabla para calcular y mostrar la equivalencia
            for (int i = 0; i < modeloTabla.getRowCount(); i++) {
                String valorEnPesosStr = (String) modeloTabla.getValueAt(i, 1);
                
                // Usar el NumberFormat para interpretar correctamente el string (ej: "1.555,21")
                double tasaDeCambio = numberFormat.parse(valorEnPesosStr).doubleValue();

                if (tasaDeCambio > 0) {
                    double equivalente = montoAConvertir / tasaDeCambio;
                    // Actualizar la tercera columna con el valor calculado y formateado
                    modeloTabla.setValueAt(numberFormat.format(equivalente), i, 2);
                } else {
                    modeloTabla.setValueAt("N/A", i, 2);
                }
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "El monto ingresado no es un número válido.", "Error de Formato", JOptionPane.ERROR_MESSAGE);
        } catch (ParseException e) {
            JOptionPane.showMessageDialog(this, "Error al leer una de las tasas de cambio de la tabla.", "Error de Parseo", JOptionPane.ERROR_MESSAGE);
        }
    }                                            

    // Variables declaration - do not modify                     
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnConvertir;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardarTxt;
    private javax.swing.JButton btnModificar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblMonto;
    private javax.swing.JTable tblMonedas;
    private javax.swing.JTextField txtMontoAConvertir;
    // End of variables declaration                   
}