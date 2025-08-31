
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class Window extends javax.swing.JFrame {
    Vector v;
    /*EQUIPO LOS BACKYARDIGANS
    ESCOBAR GARCÍA JULIO ALONSO
    ESTRADA WONG ALVARO RAFAEL
    RAMIREZ MATA ROBERTO
    GUTIERREZ CARRILLO DIEGO ROMAN
    CHAVEZ ANDRADE HUGO LEMUEL
    */
    
    public Window()  {
        initComponents();
        
        btn_bubblesort.setEnabled(false);
        btn_shellsort.setEnabled(false);
        btn_radixsort.setEnabled(false);
        btn_quicksort.setEnabled(false);
        btn_create_vector.addActionListener(new ActionListener(){
            
            public void actionPerformed(ActionEvent ae) {
                v= new Vector();
                txtarea_vect_desord.setText(v.toString());
                btn_bubblesort.setEnabled(true);
                btn_shellsort.setEnabled(true);
                btn_radixsort.setEnabled(true);
                btn_quicksort.setEnabled(true);
            }
        });
       btn_clear.addActionListener(new ActionListener(){
            
            public void actionPerformed(ActionEvent ae) {
                txtarea_vect_desord.setText("");
                txtarea_result.setText("");
                btn_bubblesort.setEnabled(false);
                btn_shellsort.setEnabled(false);
                btn_radixsort.setEnabled(false);
                btn_quicksort.setEnabled(false);
            }
           
       });
        btn_bubblesort.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae) {
                
                lbl_check.setText("");
                lbl_check.setText("Bubble sort");
                txtarea_result.setText("");
                int []copia= v.getA().clone();
                new javax.swing.Timer(500, new ActionListener(){
                    
                    public void actionPerformed(ActionEvent ae) {
                        int []ordenar = Algoritms.bubblesort(copia);
                        txtarea_result.setText(arrayToString(ordenar));
                    }
                }){{
                    setRepeats(false); // solo una vez
                    start();
                }};
                
                
            }
            
        });
        btn_shellsort.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae) {
                lbl_check.setText("");
                lbl_check.setText("Shell sort");
                txtarea_result.setText("");
                int []copia= v.getA().clone();
                
                new javax.swing.Timer(500, new ActionListener(){
                    
                    public void actionPerformed(ActionEvent ae) {
                        int []ordenar = Algoritms.shellsort(copia);
                        txtarea_result.setText(arrayToString(ordenar));
                    }
                }){{
                    setRepeats(false); // solo una vez
                    start();
                }};
                
                
            }
            
        });
        btn_radixsort.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae) {
                lbl_check.setText("");
                lbl_check.setText("Radix sort"); 
                txtarea_result.setText("");
                int []copia= v.getA().clone();
                new javax.swing.Timer(500, new ActionListener(){
                    
                    public void actionPerformed(ActionEvent ae) {
                        int []ordenar = Algoritms.radixsort(copia);
                        txtarea_result.setText(arrayToString(ordenar));
                    }
                }){{
                    setRepeats(false); // solo una vez
                    start();
                }};
                
                
            }
            
        });
        btn_quicksort.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent ae) {
                lbl_check.setText("");
                lbl_check.setText("Quick sort");
                txtarea_result.setText("");
                int []copia= v.getA().clone();
                new javax.swing.Timer(500, new ActionListener(){
                    
                    public void actionPerformed(ActionEvent ae) {
                        int []ordenar = Algoritms.qsort(copia,0,copia.length-1);
                        txtarea_result.setText(arrayToString(ordenar));
                    }
                }){{
                    setRepeats(false); // solo una vez
                    start();
                }};
            }
            
        });
        
    }
    private String arrayToString(int[] arr) {
        StringBuilder sb = new StringBuilder();
        for (int i : arr) {
            sb.append(i).append(" ");
        }
        return sb.toString();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        txtarea_result = new java.awt.TextArea();
        btn_create_vector = new javax.swing.JButton();
        btn_bubblesort = new javax.swing.JButton();
        btn_shellsort = new javax.swing.JButton();
        btn_quicksort = new javax.swing.JButton();
        btn_radixsort = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        txtarea_vect_desord = new java.awt.TextArea();
        lblx = new javax.swing.JLabel();
        lbl_check = new javax.swing.JLabel();
        btn_clear = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel2.setText("ALGORITMOS DE ORDENAMIENTO");

        txtarea_result.setEditable(false);

        btn_create_vector.setText("GENERAR VECTOR");

        btn_bubblesort.setText("Burbuja");

        btn_shellsort.setText("Shellsort");

        btn_quicksort.setText("Quicksort");

        btn_radixsort.setText("Radix");

        jLabel1.setText("Haga click sobre el Algoritmo por el cual desee ordenar el vector");

        txtarea_vect_desord.setEditable(false);

        lblx.setText("Ha elegido el algoritmo de ordenamiento:");

        lbl_check.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

        btn_clear.setText("Limpiar");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(380, 380, 380)
                        .addComponent(btn_create_vector))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(344, 344, 344)
                        .addComponent(jLabel2))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtarea_vect_desord, javax.swing.GroupLayout.PREFERRED_SIZE, 846, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtarea_result, javax.swing.GroupLayout.PREFERRED_SIZE, 846, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(26, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addGap(154, 154, 154))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btn_bubblesort)
                                .addGap(130, 130, 130)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblx)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(btn_shellsort)
                                        .addGap(121, 121, 121)
                                        .addComponent(btn_quicksort)
                                        .addGap(115, 115, 115)
                                        .addComponent(btn_radixsort)))))
                        .addGap(98, 98, 98))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(btn_clear)
                        .addGap(403, 403, 403))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(lbl_check, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(336, 336, 336))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(92, 92, 92)
                .addComponent(jLabel2)
                .addGap(35, 35, 35)
                .addComponent(btn_create_vector)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtarea_vect_desord, javax.swing.GroupLayout.PREFERRED_SIZE, 227, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 29, Short.MAX_VALUE)
                .addComponent(btn_clear)
                .addGap(33, 33, 33)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_bubblesort)
                    .addComponent(btn_shellsort)
                    .addComponent(btn_quicksort)
                    .addComponent(btn_radixsort))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblx)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbl_check, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtarea_result, javax.swing.GroupLayout.PREFERRED_SIZE, 217, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Window.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Window.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Window.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Window.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Window().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_bubblesort;
    private javax.swing.JButton btn_clear;
    private javax.swing.JButton btn_create_vector;
    private javax.swing.JButton btn_quicksort;
    private javax.swing.JButton btn_radixsort;
    private javax.swing.JButton btn_shellsort;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel lbl_check;
    private javax.swing.JLabel lblx;
    private java.awt.TextArea txtarea_result;
    private java.awt.TextArea txtarea_vect_desord;
    // End of variables declaration//GEN-END:variables
}
