import javax.swing.ImageIcon;
import javax.swing.JFileChooser;

public class SaisieJoueurDlg extends javax.swing.JDialog {
    private boolean ok; 
    private Joueur nouveauJoueur;
    private ImageIcon photo;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(SaisieJoueurDlg.class.getName());

   
    public SaisieJoueurDlg(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.ok = false;
        this.nouveauJoueur = null;
        Joueur defaut = new Joueur();
        if (defaut.getPhoto() != null)
            BPhoto.setImage(defaut.getPhoto().getImage());
}

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pseudoTF = new javax.swing.JTextField();
        pseudoLB = new javax.swing.JLabel();
        validerBT = new javax.swing.JButton();
        annulerBT = new javax.swing.JButton();
        pseudoLB1 = new javax.swing.JLabel();
        BParcourir = new javax.swing.JButton();
        BPhoto = new PanneauImage();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Saisie d'un nouveau joueur");
        setModal(true);
        setPreferredSize(new java.awt.Dimension(500, 400));

        pseudoTF.addActionListener(this::pseudoTFActionPerformed);

        pseudoLB.setText("Pseudo :");

        validerBT.setText("Valider");
        validerBT.addActionListener(this::validerBTActionPerformed);

        annulerBT.setText("Annuler");
        annulerBT.addActionListener(this::annulerBTActionPerformed);

        pseudoLB1.setText("Photo :");

        BParcourir.setText("Parcourir");
        BParcourir.addActionListener(this::BParcourirActionPerformed);

        javax.swing.GroupLayout BPhotoLayout = new javax.swing.GroupLayout(BPhoto);
        BPhoto.setLayout(BPhotoLayout);
        BPhotoLayout.setHorizontalGroup(
            BPhotoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );
        BPhotoLayout.setVerticalGroup(
            BPhotoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 100, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(annulerBT)
                        .addGap(18, 18, 18)
                        .addComponent(validerBT)
                        .addContainerGap(348, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(pseudoLB)
                                .addGap(18, 18, 18)
                                .addComponent(pseudoTF, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(pseudoLB1))
                        .addGap(0, 345, Short.MAX_VALUE))))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(86, 86, 86)
                    .addComponent(BParcourir, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGap(350, 350, 350)))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 208, Short.MAX_VALUE)
                    .addComponent(BPhoto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 209, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(73, 73, 73)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(pseudoLB)
                    .addComponent(pseudoTF, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(74, 74, 74)
                .addComponent(pseudoLB1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 184, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(annulerBT)
                    .addComponent(validerBT))
                .addContainerGap())
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                    .addContainerGap(167, Short.MAX_VALUE)
                    .addComponent(BParcourir, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(155, 155, 155)))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 150, Short.MAX_VALUE)
                    .addComponent(BPhoto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 150, Short.MAX_VALUE)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void pseudoTFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pseudoTFActionPerformed
        
    }//GEN-LAST:event_pseudoTFActionPerformed

    private void validerBTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_validerBTActionPerformed
    if (pseudoTF.getText().isEmpty()) {
        pseudoTF.setText("Pseudo invalide !");
        return;
    }
    this.ok = true; 
    this.nouveauJoueur = new Joueur(pseudoTF.getText());
    if (this.photo != null)
        this.nouveauJoueur.setPhoto(this.photo);
    this.setVisible(false);
    this.dispose();   
    }//GEN-LAST:event_validerBTActionPerformed

    private void annulerBTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_annulerBTActionPerformed
    this.setVisible(false);
    this.dispose();   
    }//GEN-LAST:event_annulerBTActionPerformed

    private void BParcourirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BParcourirActionPerformed
    JFileChooser jf = new JFileChooser();
    jf.setCurrentDirectory(new java.io.File("src/Img"));
    jf.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
        "Images", "png", "jpg", "jpeg", "gif"
    ));
    if (jf.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
        String path = jf.getSelectedFile().getPath();
        java.awt.Image img = java.awt.Toolkit.getDefaultToolkit().getImage(path);
        this.photo = new ImageIcon(img);
        BPhoto.setImage(img); 
    }
    }//GEN-LAST:event_BParcourirActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                SaisieJoueurDlg dialog = new SaisieJoueurDlg(new javax.swing.JFrame(), true);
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
    private javax.swing.JButton BParcourir;
    private PanneauImage BPhoto;
    private javax.swing.JButton annulerBT;
    private javax.swing.JLabel pseudoLB;
    private javax.swing.JLabel pseudoLB1;
    private javax.swing.JTextField pseudoTF;
    private javax.swing.JButton validerBT;
    // End of variables declaration//GEN-END:variables
public boolean isOk() {
    return ok; 
}

public Joueur getJoueur() {
    return nouveauJoueur; 
}
}
