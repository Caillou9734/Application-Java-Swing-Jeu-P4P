public class ScoresDlg extends javax.swing.JDialog {
    private LesJoueurs lesJ;
    
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ScoresDlg.class.getName());

    
    public ScoresDlg(java.awt.Frame parent, boolean modal, LesJoueurs lesJ, LesParties lesP) {
        super(parent, modal);
        initComponents();
        this.lesJ = lesJ;
        
        
        // Centrage 
        setSize(750, 500);
        setLocationRelativeTo(parent);
        // remplit la liste
        initListe();
    }
    
    // remplit la liste
    private void initListe() {
    javax.swing.DefaultListModel<String> model = new javax.swing.DefaultListModel<>();
    for (int i = 0; i < lesJ.getNbJoueurs(); i++)
        model.addElement(lesJ.getJoueur(i).getPseudo());
    listeJoueurs.setModel(model);
    }
    
    
    private void afficheInfos(Joueur j) {
        String texte = "=== " + j.getPseudo() + " ===\n";
        texte += "Niveau : " + j.getNiveau() + "\n";
        
        texte += "Parties jouées : " + j.getNba() + "\n";
        texte += "Victoires : " + j.getNbpartiesGagnees() + "\n";
        texte += "Défaites : " + j.getNbpartiesPerdues() + "\n";
        texte += "Nuls : " + j.getNbpartiesNul() + "\n";
        zoneInfos.setText(texte);
    }
    
    
    private void afficheCamembert(Joueur j) {
        int v = j.getNbpartiesGagnees();
        int total = j.getNba();
        panneauCamembert.setStats(v, total);
    }
    
    private void afficheGalerie(Joueur j) {
    panneauGalerie.removeAll(); // vide l'ancienne galerie
    
    
    //adversaires distincts
    LesJoueurs adversaires = j.getAdversaires();
    int nb = adversaires.getNbJoueurs();
    
    if (nb == 0) {
        panneauGalerie.revalidate();
        panneauGalerie.repaint();
        return;
    }
    
    panneauGalerie.setLayout(new java.awt.GridLayout(nb, 1, 0, 5));
    
    for (int i = 0; i < nb; i++) {
        Joueur adv = adversaires.getJoueur(i);
        
        javax.swing.JPanel panAdv = new javax.swing.JPanel(new java.awt.BorderLayout());
        PanneauImage photo = new PanneauImage();
        if (adv.getPhoto() != null)
            photo.setImage(adv.getPhoto().getImage()); 
        
        javax.swing.JLabel pseudo = new javax.swing.JLabel(adv.getPseudo());
        pseudo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        
        panAdv.add(photo, java.awt.BorderLayout.CENTER);
        panAdv.add(pseudo, java.awt.BorderLayout.SOUTH);
        panneauGalerie.add(panAdv);
    }
    
    panneauGalerie.revalidate();
    panneauGalerie.repaint();
}
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Titre = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        listeJoueurs = new javax.swing.JList<>();
        boutonFermer = new javax.swing.JButton();
        panneauCentre = new javax.swing.JPanel();
        panneauInfos = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        zoneInfos = new javax.swing.JTextArea();
        panneauCamembert = new PanneauDessin();
        panneauGalerie = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        Titre.setFont(new java.awt.Font("Helvetica Neue", 1, 16)); // NOI18N
        Titre.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Titre.setText("Statistiques des Joueurs");
        getContentPane().add(Titre, java.awt.BorderLayout.NORTH);

        jScrollPane1.setPreferredSize(new java.awt.Dimension(100, 500));

        listeJoueurs.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        listeJoueurs.addListSelectionListener(this::listeJoueursValueChanged);
        jScrollPane1.setViewportView(listeJoueurs);

        getContentPane().add(jScrollPane1, java.awt.BorderLayout.WEST);

        boutonFermer.setText("Fermer");
        boutonFermer.addActionListener(this::boutonFermerActionPerformed);
        getContentPane().add(boutonFermer, java.awt.BorderLayout.SOUTH);

        panneauCentre.setPreferredSize(new java.awt.Dimension(350, 0));
        panneauCentre.setLayout(new java.awt.GridLayout(2, 1));

        panneauInfos.setLayout(new java.awt.BorderLayout());

        zoneInfos.setEditable(false);
        zoneInfos.setColumns(20);
        zoneInfos.setRows(5);
        jScrollPane2.setViewportView(zoneInfos);

        panneauInfos.add(jScrollPane2, java.awt.BorderLayout.CENTER);

        panneauCentre.add(panneauInfos);

        javax.swing.GroupLayout panneauCamembertLayout = new javax.swing.GroupLayout(panneauCamembert);
        panneauCamembert.setLayout(panneauCamembertLayout);
        panneauCamembertLayout.setHorizontalGroup(
            panneauCamembertLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        panneauCamembertLayout.setVerticalGroup(
            panneauCamembertLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 128, Short.MAX_VALUE)
        );

        panneauCentre.add(panneauCamembert);

        getContentPane().add(panneauCentre, java.awt.BorderLayout.CENTER);

        panneauGalerie.setBorder(javax.swing.BorderFactory.createTitledBorder("Adversaires"));
        panneauGalerie.setPreferredSize(new java.awt.Dimension(200, 0));

        javax.swing.GroupLayout panneauGalerieLayout = new javax.swing.GroupLayout(panneauGalerie);
        panneauGalerie.setLayout(panneauGalerieLayout);
        panneauGalerieLayout.setHorizontalGroup(
            panneauGalerieLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        panneauGalerieLayout.setVerticalGroup(
            panneauGalerieLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        getContentPane().add(panneauGalerie, java.awt.BorderLayout.EAST);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    
    // Gestionnaire d'événement 
    private void listeJoueursValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_listeJoueursValueChanged
        if (evt.getValueIsAdjusting()) return; // évite les doubles déclenchements
        int index = listeJoueurs.getSelectedIndex();
        if (index == -1) return;
        Joueur j = lesJ.getJoueur(index);
        afficheInfos(j);
        afficheCamembert(j);
        afficheGalerie(j);
    }//GEN-LAST:event_listeJoueursValueChanged

    private void boutonFermerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_boutonFermerActionPerformed
    dispose();
    }//GEN-LAST:event_boutonFermerActionPerformed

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
                ScoresDlg dialog = new ScoresDlg(new javax.swing.JFrame(), true, new LesJoueurs(), new LesParties());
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
    private javax.swing.JLabel Titre;
    private javax.swing.JButton boutonFermer;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JList<String> listeJoueurs;
    private PanneauDessin panneauCamembert;
    private javax.swing.JPanel panneauCentre;
    private javax.swing.JPanel panneauGalerie;
    private javax.swing.JPanel panneauInfos;
    private javax.swing.JTextArea zoneInfos;
    // End of variables declaration//GEN-END:variables
}
