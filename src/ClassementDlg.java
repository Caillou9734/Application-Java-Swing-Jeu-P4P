import javax.swing.DefaultListModel;
public class ClassementDlg extends javax.swing.JDialog {
    
    private LesJoueurs lesJo;
    private LesParties lesPa;
    private int tabC[];
    
    private java.awt.Color[] couleurs;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ClassementDlg.class.getName());

    
    public ClassementDlg(java.awt.Frame parent, boolean modal, LesJoueurs lesj, LesParties lp) {
    super(parent, modal);
    initComponents();
    this.lesJo = lesj;
    this.lesPa = lp;
    this.tabC = new int[this.lesJo.getNbJoueurs()];
    initClassement();
    this.couleurs = new java.awt.Color[this.lesJo.getNbJoueurs()];
    for(int i=0; i<this.lesJo.getNbJoueurs(); i++) {
        this.couleurs[i] = java.awt.Color.CYAN; 
    }
    panneauHisto1.setData(this.lesJo, this.tabC, this.couleurs);
    
    initListeJoueursClasses();
    initEdition();
    }
    
    private void initClassement() {
        for (int i = 0; i < this.lesJo.getNbJoueurs(); i++)
            tabC[i] = i;
        for (int i = 0; i < this.lesJo.getNbJoueurs() - 1; i++) {
            int max = this.lesJo.getJoueur(tabC[i]).getNbpartiesGagnees();
            for (int j = i + 1; j < this.lesJo.getNbJoueurs(); j++)
                if (this.lesJo.getJoueur(tabC[j]).getNbpartiesGagnees() > max) {
                    int temp = tabC[i]; tabC[i] = tabC[j]; tabC[j] = temp;
                    max = this.lesJo.getJoueur(tabC[i]).getNbpartiesGagnees();
                }
        }
        this.couleurs = new java.awt.Color[this.lesJo.getNbJoueurs()];
        for (int i = 0; i < this.lesJo.getNbJoueurs(); i++)
            this.couleurs[i] = new java.awt.Color(
                (int)(Math.random() * 200) + 30,
                (int)(Math.random() * 200) + 30,
                (int)(Math.random() * 200) + 30
            );
        panneauHisto1.setData(this.lesJo, this.tabC, this.couleurs);
}
    
    private void initEdition() {
    Edition.setText("");
    Edition.append("=== HISTORIQUE DES PARTIES ===\n\n");
    for (int i = 0; i < lesPa.getNbPartie(); i++) {
        Partie p = lesPa.getPartie(i);
        String gagnant;
        if (p.getRes() == 1) gagnant = p.getJ1().getPseudo();
        else if (p.getRes() == 2) gagnant = p.getJ2().getPseudo();
        else gagnant = "Match nul";
        
        Edition.append("Partie " + (i+1) + " : "
            + p.getJ1().getPseudo() + " VS " + p.getJ2().getPseudo()
            + " → Vainqueur : " + gagnant
            + " (" + p.getNbCoups() + " coups)\n");
    }
}
    private void initListeJoueursClasses() {
    DefaultListModel<String> model = new DefaultListModel<>();
    for (int i = 0; i < this.lesJo.getNbJoueurs(); i++)
        model.addElement(this.lesJo.getJoueur(tabC[i]).getPseudo()
            + " : " + this.lesJo.getJoueur(tabC[i]).getNbpartiesGagnees() + " victoire(s)");
    listeJoueursClasses.setModel(model);
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        scroll = new javax.swing.JScrollPane();
        Edition = new javax.swing.JTextArea();
        jScrollPane1 = new javax.swing.JScrollPane();
        listeJoueursClasses = new javax.swing.JList<>();
        panneauHisto1 = new PanneauHisto();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(0, 0));
        setModal(true);
        setPreferredSize(new java.awt.Dimension(750, 500));
        getContentPane().setLayout(new java.awt.GridLayout(1, 0));

        Edition.setColumns(20);
        Edition.setRows(5);
        scroll.setViewportView(Edition);

        getContentPane().add(scroll);

        listeJoueursClasses.setModel(new javax.swing.AbstractListModel<String>() {
            String[] strings = { "Item 1", "Item 2", "Item 3", "Item 4", "Item 5" };
            public int getSize() { return strings.length; }
            public String getElementAt(int i) { return strings[i]; }
        });
        jScrollPane1.setViewportView(listeJoueursClasses);

        getContentPane().add(jScrollPane1);
        getContentPane().add(panneauHisto1);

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                ClassementDlg dialog = new ClassementDlg(new javax.swing.JFrame(), true, new LesJoueurs(), new LesParties());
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
    private javax.swing.JTextArea Edition;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JList<String> listeJoueursClasses;
    private PanneauHisto panneauHisto1;
    private javax.swing.JScrollPane scroll;
    // End of variables declaration//GEN-END:variables
}
