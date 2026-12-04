
package com.mycompany.proyectodb;
import java.awt.*;

public class jdlMenu extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(jdlMenu.class.getName());

  
    public jdlMenu(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        resolucionPantalla();
        
        
    }
    
 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pantalla = new javax.swing.JDesktopPane();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenuItem1 = new javax.swing.JMenu();
        Cotizacion = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        javax.swing.GroupLayout pantallaLayout = new javax.swing.GroupLayout(pantalla);
        pantalla.setLayout(pantallaLayout);
        pantallaLayout.setHorizontalGroup(
            pantallaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1047, Short.MAX_VALUE)
        );
        pantallaLayout.setVerticalGroup(
            pantallaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 645, Short.MAX_VALUE)
        );

        jMenuItem1.setText("Menu");
        jMenuItem1.addActionListener(this::jMenuItem1ActionPerformed);

        Cotizacion.setText("Cotizacion");
        Cotizacion.addActionListener(this::CotizacionActionPerformed);
        jMenuItem1.add(Cotizacion);

        jMenuBar1.add(jMenuItem1);

        jMenu2.setText("Edit");
        jMenuBar1.add(jMenu2);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pantalla, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(pantalla, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void CotizacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CotizacionActionPerformed
      
    jdlCotizacion jcotizacion = new jdlCotizacion();

    this.pantalla.add(jcotizacion);

    Dimension psize = this.pantalla.getSize();
    Dimension pmenu = jcotizacion.getSize();

    jcotizacion.setLocation(psize.width - pmenu.width, psize.height-pmenu.height);
    jcotizacion.setVisible(true);
    }//GEN-LAST:event_CotizacionActionPerformed

    private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem1ActionPerformed
        // TODO add your handling code here:
        System.out.println("clic");
        jdlCotizacion jcotizacion = new jdlCotizacion();

this.pantalla.add(jcotizacion);

Dimension psize = this.pantalla.getSize();
Dimension pmenu = jcotizacion.getSize();

jcotizacion.setLocation(psize.width - pmenu.width, psize.height-pmenu.height);
jcotizacion.setVisible(true);
    }//GEN-LAST:event_jMenuItem1ActionPerformed

    
    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                jdlMenu dialog = new jdlMenu(new javax.swing.JFrame(), true);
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

    public void resolucionPantalla(){

    Dimension d = Toolkit.getDefaultToolkit().getScreenSize();

    this.setSize(d);
}
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem Cotizacion;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenu jMenuItem1;
    private javax.swing.JDesktopPane pantalla;
    // End of variables declaration//GEN-END:variables
}
