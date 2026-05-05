
public class VisuJoueursDlg extends javax.swing.JDialog {
    
    private LesJoueurs lesJ; // La collection de joueurs reçue
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VisuJoueursDlg.class.getName());

   
    public VisuJoueursDlg(java.awt.Frame parent, boolean modal, LesJoueurs lj) {
    super(parent, modal);
    initComponents();
    this.lesJ = lj;
    initListeNiveaux();
    }
    
    private void initListeNiveaux() {
    ListeNiveaux.removeAllItems();
    ListeNiveaux.addItem("Débutant");
    ListeNiveaux.addItem("Intermédiaire");
    ListeNiveaux.addItem("Avancé");
    ListeNiveaux.addItem("Expert");
    }


   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel3 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        Edition = new java.awt.TextArea();
        jPanel1 = new javax.swing.JPanel();
        BAfficher = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        Pseudo = new javax.swing.JTextField();
        BChercher = new javax.swing.JButton();
        ListeNiveaux = new javax.swing.JComboBox<>();
        BPhoto = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(0, 0));
        setMinimumSize(new java.awt.Dimension(0, 0));
        setPreferredSize(new java.awt.Dimension(700, 650));

        jLabel3.setText("Visualisation des joueurs");
        getContentPane().add(jLabel3, java.awt.BorderLayout.NORTH);

        Edition.setEditable(false);
        jScrollPane2.setViewportView(Edition);

        getContentPane().add(jScrollPane2, java.awt.BorderLayout.CENTER);

        jPanel1.setLayout(new java.awt.GridLayout(5, 1));

        BAfficher.setText("Afficher");
        BAfficher.addActionListener(this::BAfficherActionPerformed);
        jPanel1.add(BAfficher);

        jPanel2.setLayout(new java.awt.GridLayout(1, 0));

        jLabel1.setText("Pseudo ?");
        jPanel2.add(jLabel1);
        jPanel2.add(Pseudo);

        jPanel1.add(jPanel2);

        BChercher.setText("Rechercher");
        BChercher.addActionListener(this::BChercherActionPerformed);
        jPanel1.add(BChercher);

        ListeNiveaux.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        ListeNiveaux.addActionListener(this::ListeNiveauxActionPerformed);
        jPanel1.add(ListeNiveaux);
        jPanel1.add(BPhoto);

        getContentPane().add(jPanel1, java.awt.BorderLayout.EAST);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BAfficherActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BAfficherActionPerformed
        String texte = "";
    for (int i = 0; i < lesJ.getNbJoueurs(); i++) {
        texte += lesJ.getJoueur(i).toString() + "\n";
    }
    Edition.setText(texte);
    }//GEN-LAST:event_BAfficherActionPerformed

    private void BChercherActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BChercherActionPerformed
        String p = Pseudo.getText();
    Joueur j = lesJ.rechJoueur(p);
    if (j != null) {
        Edition.setText(j.toString());
        if (j.getPhoto() != null)
            BPhoto.setIcon(j.getPhoto());
    } else {
        Edition.setText("Joueur introuvable !");
    }
    }//GEN-LAST:event_BChercherActionPerformed

    private void ListeNiveauxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ListeNiveauxActionPerformed
        int index = ListeNiveaux.getSelectedIndex();
        int niveauMin, niveauMax;
        switch (index) {
        case 0 -> { niveauMin = 1; niveauMax = 3; }
        case 1 -> { niveauMin = 4; niveauMax = 6; }
        case 2 -> { niveauMin = 7; niveauMax = 9; }
        default -> { niveauMin = 10; niveauMax = 10; }
    }
    String res = "";
    for (int i = 0; i < lesJ.getNbJoueurs(); i++) {
        Joueur j = lesJ.getJoueur(i);
        if (j.getNiveau() >= niveauMin && j.getNiveau() <= niveauMax)
            res += j.toString() + "\n";
    }
    Edition.setText(res.isEmpty() ? "Aucun joueur à ce niveau." : res);
    }//GEN-LAST:event_ListeNiveauxActionPerformed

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
                // On ajoute "null" ou "new LesJoueurs()" comme 3ème paramètre
                VisuJoueursDlg dialog = new VisuJoueursDlg(new javax.swing.JFrame(), true, new LesJoueurs());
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
    private javax.swing.JButton BAfficher;
    private javax.swing.JButton BChercher;
    private javax.swing.JButton BPhoto;
    private java.awt.TextArea Edition;
    private javax.swing.JComboBox<String> ListeNiveaux;
    private javax.swing.JTextField Pseudo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane2;
    // End of variables declaration//GEN-END:variables
}
