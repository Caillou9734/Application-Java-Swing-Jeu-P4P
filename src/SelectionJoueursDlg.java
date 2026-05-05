    public class SelectionJoueursDlg extends javax.swing.JDialog {
    private Joueur joueur1;
    private Joueur joueur2;
    private LesJoueurs lj;
    private boolean ok;
    
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(SelectionJoueursDlg.class.getName());

    
    public SelectionJoueursDlg(java.awt.Frame parent, boolean modal, LesJoueurs lj) {
    super(parent, modal);
    initComponents();
    this.joueur1 = null;
    this.joueur2 = null;
    this.lj = lj;
    this.ok = false;
    initListesJoueurs();
    }
    
    public Joueur getJoueur1() { return this.joueur1; }
    public Joueur getJoueur2() { return this.joueur2; }
    public boolean getOk()     { return this.ok; }

    // Remplit LJoueursDispo avec les pseudos des joueurs inscrits
    private void initListesJoueurs() {
        javax.swing.DefaultListModel<String> model = new javax.swing.DefaultListModel<>();
        for (int i = 0; i < lj.getNbJoueurs(); i++) {
            model.addElement(lj.getJoueur(i).getPseudo());
        }
        LJoueursDispo.setModel(model);
        // LJoueurs commence vide
        LJoueurs.setModel(new javax.swing.DefaultListModel<String>());
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PCentre = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        LJoueursDispo = new javax.swing.JList<>();
        PSelection = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        BAjout = new javax.swing.JButton();
        LRetrait = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        LJoueurs = new javax.swing.JList<>();
        jPanel1 = new javax.swing.JPanel();
        LTitre = new javax.swing.JLabel();
        PBas = new javax.swing.JPanel();
        BValider = new javax.swing.JButton();
        LMessage = new javax.swing.JLabel();
        BAnnuler = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(0, 0));
        setMinimumSize(new java.awt.Dimension(0, 0));
        setPreferredSize(new java.awt.Dimension(700, 400));

        PCentre.setPreferredSize(new java.awt.Dimension(500, 100));
        PCentre.setLayout(new java.awt.GridLayout(1, 3));

        LJoueursDispo.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane1.setViewportView(LJoueursDispo);

        PCentre.add(jScrollPane1);

        PSelection.setLayout(new java.awt.GridLayout(1, 4));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 72, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 212, Short.MAX_VALUE)
        );

        PSelection.add(jPanel2);

        BAjout.setText("==>");
        BAjout.addActionListener(this::BAjoutActionPerformed);
        PSelection.add(BAjout);

        LRetrait.setText("<<=");
        LRetrait.addActionListener(this::LRetraitActionPerformed);
        PSelection.add(LRetrait);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 72, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 212, Short.MAX_VALUE)
        );

        PSelection.add(jPanel3);

        PCentre.add(PSelection);

        LJoueurs.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane2.setViewportView(LJoueurs);

        PCentre.add(jScrollPane2);

        getContentPane().add(PCentre, java.awt.BorderLayout.CENTER);

        LTitre.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        LTitre.setText("Sélection des deux joueurs");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(346, 346, 346)
                .addComponent(LTitre)
                .addContainerGap(360, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(LTitre)
                .addContainerGap())
        );

        getContentPane().add(jPanel1, java.awt.BorderLayout.NORTH);

        PBas.setPreferredSize(new java.awt.Dimension(100, 100));
        PBas.setLayout(new java.awt.GridLayout());

        BValider.setText("Valider");
        BValider.addActionListener(this::BValiderActionPerformed);
        PBas.add(BValider);
        PBas.add(LMessage);

        BAnnuler.setText("Annuler");
        BAnnuler.addActionListener(this::BAnnulerActionPerformed);
        PBas.add(BAnnuler);

        getContentPane().add(PBas, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void BAnnulerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BAnnulerActionPerformed
    this.ok = false;
        this.setVisible(false);
        this.dispose();
    }//GEN-LAST:event_BAnnulerActionPerformed

    private void BAjoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BAjoutActionPerformed
     int index = LJoueursDispo.getSelectedIndex();
        if (index != -1) {
            javax.swing.DefaultListModel<String> modelDispo = 
                (javax.swing.DefaultListModel<String>) LJoueursDispo.getModel();
            javax.swing.DefaultListModel<String> modelSel = 
                (javax.swing.DefaultListModel<String>) LJoueurs.getModel();

            if (modelSel.getSize() < 2) {
                String pseudo = modelDispo.getElementAt(index);
                modelSel.addElement(pseudo);       // Ajoute à droite
                modelDispo.remove(index);           // Retire de gauche
                LMessage.setText("");
            } else {
                LMessage.setText("2 joueurs déjà sélectionnés !");
            }
        }
    
    }//GEN-LAST:event_BAjoutActionPerformed

    private void LRetraitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LRetraitActionPerformed
     int index = LJoueurs.getSelectedIndex();
        if (index != -1) {
            javax.swing.DefaultListModel<String> modelDispo = 
                (javax.swing.DefaultListModel<String>) LJoueursDispo.getModel();
            javax.swing.DefaultListModel<String> modelSel = 
                (javax.swing.DefaultListModel<String>) LJoueurs.getModel();

            String pseudo = modelSel.getElementAt(index);
            modelDispo.addElement(pseudo);   // Remet à gauche
            modelSel.remove(index);          // Retire de droite
            LMessage.setText("");
        }
    }//GEN-LAST:event_LRetraitActionPerformed

    private void BValiderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BValiderActionPerformed
    javax.swing.DefaultListModel<String> modelSel = 
            (javax.swing.DefaultListModel<String>) LJoueurs.getModel();

        if (modelSel.getSize() == 2) {
            String pseudo1 = modelSel.getElementAt(0);
            String pseudo2 = modelSel.getElementAt(1);
            this.joueur1 = lj.rechJoueur(pseudo1);
            this.joueur2 = lj.rechJoueur(pseudo2);
            this.ok = true;
            this.setVisible(false);
        } else {
            LMessage.setText("Sélectionnez exactement 2 joueurs !");
        }
    }//GEN-LAST:event_BValiderActionPerformed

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
                SelectionJoueursDlg dialog = new SelectionJoueursDlg(new javax.swing.JFrame(), true, new LesJoueurs());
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
    private javax.swing.JButton BAjout;
    private javax.swing.JButton BAnnuler;
    private javax.swing.JButton BValider;
    private javax.swing.JList<String> LJoueurs;
    private javax.swing.JList<String> LJoueursDispo;
    private javax.swing.JLabel LMessage;
    private javax.swing.JButton LRetrait;
    private javax.swing.JLabel LTitre;
    private javax.swing.JPanel PBas;
    private javax.swing.JPanel PCentre;
    private javax.swing.JPanel PSelection;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    // End of variables declaration//GEN-END:variables
}
