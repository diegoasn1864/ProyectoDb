
package com.mycompany.proyectodb;


import java.util.Calendar;
import java.util.Locale;
import javax.swing.JOptionPane;
import java.sql.ResultSet;



public class jdlCotizacion extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(jdlCotizacion.class.getName());

 public jdlCotizacion(java.awt.Frame parent, boolean modal) {
    super(parent, modal);
    initComponents();
    this.setSize(1000, 700);
    this.limpiar();
    this.deshabilitar();
}
   
 
    public boolean validar(){
    boolean  exito = false;
    if( this.txtNumCotizacion.getText().isEmpty() ||  this.txtDescripcion.getText().isEmpty() ||
       this.txtNumCotizacion.getText().isEmpty() ||
       this.txtPrecio.getText().isEmpty()) exito = false;
            else exito = true;
    return exito;
}
   
   public void llenarTabla(int status ){
    CotizacionDb db = new CotizacionDb();
    ResultSet rs ;
    if(status==0){
        rs=db.buscarActivos();
        db.mostrarTabla(rs, tbDatos);
    }

    if(status==1){
        rs=db.buscarNoActivos();
        db.mostrarTabla(rs, tbDatos);
    }
}
    
    public void limpiar(){
    this.jdcFecha.setDate(Calendar.getInstance().getTime()); 
    this.txtDescripcion.setText("");
    this.txtNumCotizacion.setText("");
    this.txtPrecio.setText("");
    this.rdb12.setSelected(true);
    this.spnPorcentaje.setValue(0); 
    this.lblPagoInicial.setText("$ 0.0");
    this.lblPagoMensual.setText("$ 0.0");
    this.lblTotalFin.setText("$ 0.0");
    this.txtNumCotizacion.requestFocus();
}
    
public void habilitar(){
    this.txtNumCotizacion.setEnabled(true);
    this.txtDescripcion.setEnabled(true);
    this.txtPrecio.setEnabled(true);
    this.spnPorcentaje.setEnabled(true);
    this.rdb12.setEnabled(true);
    this.rdb24.setEnabled(true);
    this.rdb36.setEnabled(true);
    this.rdb48.setEnabled(true);
    this.btnGuardar.setEnabled(true);
    this.btnHabilitar.setEnabled(false);
    this.btnDeshabilitar.setEnabled(true);
}

public void deshabilitar() {
    this.txtNumCotizacion.setEnabled(true);
    this.txtDescripcion.setEnabled(true);
    this.txtPrecio.setEnabled(true);
    this.spnPorcentaje.setEnabled(true);
    this.jdcFecha.setEnabled(true);
    this.rdb12.setEnabled(true);
    this.rdb24.setEnabled(true);
    this.rdb36.setEnabled(true);
    this.rdb48.setEnabled(true);
    this.btnGuardar.setEnabled(true);
    this.btnHabilitar.setEnabled(false);
    this.btnDeshabilitar.setEnabled(false);
}

public boolean Validar() {
    boolean exito = true;
    if (this.txtNumCotizacion.getText().isEmpty()
            || this.txtDescripcion.getText().isEmpty()
            || this.txtPrecio.getText().isEmpty()) {
        exito = false;
    }
    return exito;
}

public Cotizacion llenarObjeto() {
    int plazos = 0;
    Cotizacion cot = new Cotizacion();
    cot.setNumCotizacion(this.txtNumCotizacion.getText());
    cot.setDescripcion(this.txtDescripcion.getText());
    cot.setPrecio(Float.parseFloat(this.txtPrecio.getText()));
    cot.setPorcentaje(Float.parseFloat(this.spnPorcentaje.getValue().toString()));
    cot.setFecha(new java.sql.Date(this.jdcFecha.getDate().getTime()));

    if (this.rdb12.isSelected()) plazos = 12;
    if (this.rdb24.isSelected()) plazos = 24;
    if (this.rdb36.isSelected()) plazos = 36;
    if (this.rdb48.isSelected()) plazos = 48;
    cot.setPlazos(plazos);
    return cot;
}

public void mostrarDatos(Cotizacion con){
    

    this.txtNumCotizacion.setText(con.getNumCotizacion());
    this.txtPrecio.setText(String.valueOf(con.getPrecio()));
    this.spnPorcentaje.setValue(con.getPorcentaje());
    switch(con.getPlazos()){
        case 12: this.rdb12.setSelected(true);break;
        case 24: this.rdb24.setSelected(true);break;
        case 36: this.rdb36.setSelected(true);break;
        case 48: this.rdb48.setSelected(true);break;
 }

     this.jdcFecha.setDate(con.getFecha());
    this.lblPagoInicial.setText(String.valueOf(con.calcularPagoInicial()));
    this.lblTotalFin.setText(String.valueOf(con.calcularTotalFin()));
    this.lblPagoMensual.setText(String.valueOf(con.calcularPagoMenual()));
}
    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
}


   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        btnNuevo = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        btnDeshabilitar = new javax.swing.JButton();
        btnHabilitar = new javax.swing.JButton();
        btnCerrar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        cmbStatus = new javax.swing.JComboBox<>();
        rdb12 = new javax.swing.JRadioButton();
        rdb24 = new javax.swing.JRadioButton();
        rdb36 = new javax.swing.JRadioButton();
        rdb48 = new javax.swing.JRadioButton();
        spnPorcentaje = new javax.swing.JSpinner();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbDatos = new javax.swing.JTable();
        txtNumCotizacion = new javax.swing.JTextField();
        txtDescripcion = new javax.swing.JTextField();
        txtPrecio = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        lblTotalFin = new javax.swing.JLabel();
        lblPagoInicial = new javax.swing.JLabel();
        lblPagoMensual = new javax.swing.JLabel();
        btnBuscar = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jdcFecha = new com.toedter.calendar.JDateChooser();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(null);

        btnNuevo.setText("Nuevo");
        btnNuevo.addActionListener(this::btnNuevoActionPerformed);
        getContentPane().add(btnNuevo);
        btnNuevo.setBounds(670, 70, 94, 32);

        btnGuardar.setText("Guardar");
        getContentPane().add(btnGuardar);
        btnGuardar.setBounds(670, 120, 94, 35);

        btnDeshabilitar.setText("Deshabilitar");
        getContentPane().add(btnDeshabilitar);
        btnDeshabilitar.setBounds(670, 170, 92, 35);

        btnHabilitar.setText("Habilitar");
        btnHabilitar.addActionListener(this::btnHabilitarActionPerformed);
        getContentPane().add(btnHabilitar);
        btnHabilitar.setBounds(670, 220, 94, 36);

        btnCerrar.setText("Cerrar");
        btnCerrar.addActionListener(this::btnCerrarActionPerformed);
        getContentPane().add(btnCerrar);
        btnCerrar.setBounds(320, 670, 88, 30);

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(this::btnLimpiarActionPerformed);
        getContentPane().add(btnLimpiar);
        btnLimpiar.setBounds(50, 670, 83, 30);

        btnCancelar.setText("Cancelar");
        btnCancelar.addActionListener(this::btnCancelarActionPerformed);
        getContentPane().add(btnCancelar);
        btnCancelar.setBounds(190, 670, 88, 30);

        cmbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        getContentPane().add(cmbStatus);
        cmbStatus.setBounds(340, 460, 148, 22);

        rdb12.setText("12 Meses");
        getContentPane().add(rdb12);
        rdb12.setBounds(157, 212, 98, 21);

        rdb24.setText("24 Meses");
        getContentPane().add(rdb24);
        rdb24.setBounds(273, 212, 98, 21);

        rdb36.setText("36 Meses");
        getContentPane().add(rdb36);
        rdb36.setBounds(389, 212, 98, 21);

        rdb48.setText("48 Meses");
        getContentPane().add(rdb48);
        rdb48.setBounds(499, 212, 98, 21);
        getContentPane().add(spnPorcentaje);
        spnPorcentaje.setBounds(157, 117, 64, 22);

        tbDatos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tbDatos);

        getContentPane().add(jScrollPane1);
        jScrollPane1.setBounds(10, 500, 524, 150);
        getContentPane().add(txtNumCotizacion);
        txtNumCotizacion.setBounds(157, 37, 121, 22);
        getContentPane().add(txtDescripcion);
        txtDescripcion.setBounds(157, 77, 121, 22);
        getContentPane().add(txtPrecio);
        txtPrecio.setBounds(157, 171, 71, 23);

        jPanel1.setBackground(new java.awt.Color(204, 204, 255));
        jPanel1.setLayout(null);

        jLabel3.setText("Pago inicial");
        jPanel1.add(jLabel3);
        jLabel3.setBounds(40, 50, 61, 10);

        jLabel1.setText("Pago mensual");
        jPanel1.add(jLabel1);
        jLabel1.setBounds(190, 50, 80, 20);

        jLabel9.setText("Total a financiar");
        jPanel1.add(jLabel9);
        jLabel9.setBounds(390, 60, 100, 10);

        lblTotalFin.setText("$0.0");
        jPanel1.add(lblTotalFin);
        lblTotalFin.setBounds(400, 120, 37, 10);

        lblPagoInicial.setText("$0.0");
        jPanel1.add(lblPagoInicial);
        lblPagoInicial.setBounds(40, 120, 37, 10);

        lblPagoMensual.setText("$0.0");
        jPanel1.add(lblPagoMensual);
        lblPagoMensual.setBounds(200, 120, 37, 16);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(40, 260, 545, 165);

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(this::btnBuscarActionPerformed);
        getContentPane().add(btnBuscar);
        btnBuscar.setBounds(296, 27, 94, 32);

        jLabel4.setText("Num cotizacion");
        getContentPane().add(jLabel4);
        jLabel4.setBounds(44, 40, 83, 16);

        jLabel5.setText("Descripcion");
        getContentPane().add(jLabel5);
        jLabel5.setBounds(44, 80, 62, 16);

        jLabel6.setText("Porcentaje ");
        getContentPane().add(jLabel6);
        jLabel6.setBounds(44, 120, 59, 16);

        jLabel7.setText("Precio");
        getContentPane().add(jLabel7);
        jLabel7.setBounds(40, 180, 37, 16);

        jLabel8.setText("Plazos");
        getContentPane().add(jLabel8);
        jLabel8.setBounds(44, 214, 37, 16);
        getContentPane().add(jdcFecha);
        jdcFecha.setBounds(550, 20, 190, 30);

        jLabel2.setText("Fecha");
        getContentPane().add(jLabel2);
        jLabel2.setBounds(470, 30, 50, 16);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        // TODO add your handling code here:
        this.habilitar();
    this.txtNumCotizacion.requestFocus();
    }//GEN-LAST:event_btnNuevoActionPerformed

    private void btnHabilitarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHabilitarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnHabilitarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        // TODO add your handling code here:
            this.limpiar();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        // TODO add your handling code here:
        this.limpiar();
        this.deshabilitar();
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
        // TODO add your handling code here:
        int opcion = JOptionPane.showConfirmDialog(this, "¿Deseas cerrar la ventana?",
            "Cotizacion", JOptionPane.YES_NO_OPTION);
    if (opcion == JOptionPane.YES_OPTION) {
        this.dispose();
    }
    }//GEN-LAST:event_btnCerrarActionPerformed

   
    public static void main(String args[]) {
      
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                jdlCotizacion dialog = new jdlCotizacion(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnCerrar;
    private javax.swing.JButton btnDeshabilitar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnHabilitar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JComboBox<String> cmbStatus;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private com.toedter.calendar.JDateChooser jdcFecha;
    private javax.swing.JLabel lblPagoInicial;
    private javax.swing.JLabel lblPagoMensual;
    private javax.swing.JLabel lblTotalFin;
    private javax.swing.JRadioButton rdb12;
    private javax.swing.JRadioButton rdb24;
    private javax.swing.JRadioButton rdb36;
    private javax.swing.JRadioButton rdb48;
    private javax.swing.JSpinner spnPorcentaje;
    private javax.swing.JTable tbDatos;
    private javax.swing.JTextField txtDescripcion;
    private javax.swing.JTextField txtNumCotizacion;
    private javax.swing.JTextField txtPrecio;
    // End of variables declaration//GEN-END:variables
}
