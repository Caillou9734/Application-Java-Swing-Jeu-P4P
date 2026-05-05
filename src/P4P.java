import javax.swing.JButton;
import java.awt.Color;
import javax.swing.JPanel;
import java.awt.Dimension;
import javax.swing.BorderFactory;
public class P4P extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(P4P.class.getName());

    
private LesJoueurs listeJ;      
private Joueur joueur1;         
private Joueur joueur2;         
private LesParties lp;          
private Plateau PJeu;           
private Jeu lejeu;              
private int joueurCourant;      
private boolean selection;     // true = phase égrainage en cours
private Case caseCourante;      
private int nbPionsDepot;       
private int nbgj1, nbgj2;       
private int xsel, ysel;         
private int xd, yd;             
private int pxd, pyd;           //position précédente, interdit le retour arrière
private int xa, ya;            
private int compt;              
private boolean finPartie;      
private boolean partieEnCours = false;


public P4P() {
    initComponents();
    
    this.listeJ = new LesJoueurs();
    this.lp = new LesParties();                        
    this.listeJ.creationJoueursTest(this.lp);
    
    this.joueur1 = null;
    this.joueur2 = null;         
    java.net.URL urlDef = getClass().getResource("/Img/joueurDefaut.png");
    if (urlDef != null) {
        java.awt.Image imgDef = new javax.swing.ImageIcon(urlDef).getImage();
        photoJ1.setImage(imgDef);
        photoJ2.setImage(imgDef);
    }
    
    this.lejeu = new Jeu();
    this.PJeu = lejeu.getPlateau();
    
    this.joueurCourant = 1;
    this.nbgj1 = 8;
    this.nbgj2 = 8;
    this.compt = 0;
    this.caseCourante = null;
    this.selection = false;
    this.finPartie = false;
    this.partieEnCours = false;
    
    this.initPanneau();
    this.affichePanneau();
    this.PJeu.afficheValPlateau();

    

    this.setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
    jMenuItem5.setEnabled(false);
    etatLB.setText("Sélectionnez deux joueurs via le menu Joueurs");
}
    
private void affichePanneau() {
    for (int i = 0; i < 16; i++) {
        JPanel pan = (JPanel) PCentre.getComponent(i);
        JButton BH = (JButton) pan.getComponent(0); // Bouton du sommet
        JPanel PB = (JPanel) pan.getComponent(1);    // Panneau du bas
        
        int lig = i / 4;
        int col = i % 4;
        Case c = PJeu.getCase(lig, col);
        int valSommet = c.getSommetCase();

        // --- bouton sommet
        BH.setOpaque(true);
        BH.setBorderPainted(true);
        BH.setText(c.getNbPions() > 0 ? "" + c.getNbPions() : ""); // Affiche le nombre de pions
        
        switch (valSommet) {
            case 1  -> { BH.setBackground(Color.RED);                        BH.setForeground(Color.WHITE); }
            case 2  -> { BH.setBackground(new Color(101, 52, 0));            BH.setForeground(Color.WHITE); }
            case 0  -> { BH.setBackground(Color.ORANGE);                     BH.setForeground(Color.BLACK); }
            default -> { BH.setBackground(Color.YELLOW); BH.setText(""); }   // case vide = jaune
        }

        // pile dessous
        PB.removeAll(); // On nettoie pour redessiner
        int nbDessous = c.getNbPions() - 1;

        if (nbDessous > 0) {
            //GridLayout pour que les petits carrés s'alignent proprement
            PB.setLayout(new java.awt.GridLayout(1, nbDessous, 2, 0)); 
            
            // parcourt la pile du bas vers le haut (jusqu'au pion juste sous le sommet)
            for (int k = 0; k < nbDessous; k++) {
                JPanel petitPion = new JPanel();
                petitPion.setOpaque(true);
    
                int v = c.getValCase(k);
                if (v == 1) petitPion.setBackground(Color.RED);
                else if (v == 2) petitPion.setBackground(new Color(101, 52, 0));
                else if (v == 0) petitPion.setBackground(Color.ORANGE);
                else petitPion.setBackground(Color.YELLOW);
                PB.add(petitPion);
            }
        }
        PB.revalidate();
        PB.repaint();
    }
    PCentre.repaint();
    afficheEgrainage();

}
        
private void traiteFinTour() {
    this.selection = false;
    this.PJeu.afficheValPlateau();

    if (lejeu.gagne(joueurCourant)) {
        String gagnant = (joueurCourant == 1) ? joueur1.getPseudo() : joueur2.getPseudo();
        etatLB.setText(gagnant + " a gagné !");
        Partie part = new Partie(joueur1, joueur2, this.compt, this.joueurCourant);
        this.lp.ajoutePartie(part);
        if (joueurCourant == 1) {
            joueur1.ajoutPartieJoue(joueur2, 1);
            joueur2.ajoutPartieJoue(joueur1, -1);
        } else {
            joueur2.ajoutPartieJoue(joueur1, 1);
            joueur1.ajoutPartieJoue(joueur2, -1);
        }
        this.compt = 0;
        this.finPartie = true;
        this.partieEnCours = false;

    } else if (joueurCourant == 1) {
        this.joueurCourant = 2;
        if (this.nbgj2 == 0) {
            etatLB.setText("Match nul !");
            joueur1.ajoutPartieJoue(joueur2, 0);
            joueur2.ajoutPartieJoue(joueur1, 0);
            Partie part = new Partie(joueur1, joueur2, this.compt, 0);
            this.lp.ajoutePartie(part);
            this.compt = 0;
            this.finPartie = true;
            this.partieEnCours = false;
        } else {
            etatLB.setText("C'est au joueur 2 (" + joueur2.getPseudo() + ") de jouer");
        }

    } else {
        this.joueurCourant = 1;
        if (this.nbgj1 == 0) {
            etatLB.setText("Match nul !");
            joueur1.ajoutPartieJoue(joueur2, 0);
            joueur2.ajoutPartieJoue(joueur1, 0);
            Partie part = new Partie(joueur1, joueur2, this.compt, 0);
            this.lp.ajoutePartie(part);
            this.compt = 0;
            this.finPartie = true;
            this.partieEnCours = false;
        } else {
            etatLB.setText("C'est au joueur 1 (" + joueur1.getPseudo() + ") de jouer");
        }
    }

    afficheJoueurs();
    affichePanneau();
}

private void afficheEgrainage() {
    panneauEgrainage.removeAll();
    if (selection && caseCourante != null) {
        int nb = caseCourante.getNbPions();
        panneauEgrainage.setLayout(new java.awt.GridLayout(nb, 1, 0, 2));
        //  affiche les pions restants dans la main
        for (int i = 0; i < nb; i++) {
            JPanel p = new JPanel();
            int v = caseCourante.getValCase(i);
            if (v == 1) p.setBackground(Color.RED);
            else if (v == 2) p.setBackground(new Color(101, 52, 0));
            else p.setBackground(Color.ORANGE);
            panneauEgrainage.add(p);
        }
    }
    panneauEgrainage.revalidate();
    panneauEgrainage.repaint();
}
private void initPanneau() {
    this.PCentre.setLayout(new java.awt.GridLayout(4, 4, 10, 10));
    for (int i = 0; i < 16; i++) {
        JPanel caseGrille = new JPanel(new java.awt.GridLayout(2, 1));
        
        caseGrille.setPreferredSize(new Dimension(90, 90)); 
        caseGrille.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY));
        
        JButton BH = new JButton();
        BH.setName("" + i);
        BH.addActionListener(this::traitementActionPerformed);
        
        JPanel PB = new JPanel();
        PB.setBackground(Color.YELLOW);  
        
        caseGrille.add(BH);
        caseGrille.add(PB);
        this.PCentre.add(caseGrille);
    }
}
private void traitementActionPerformed(java.awt.event.ActionEvent evt) {
    if (finPartie) return;
    if (!partieEnCours) {          
        etatLB.setText("Lancez d'abord une partie via le menu Partie !");
        return;
    }    
    JButton bt = (JButton) evt.getSource();
    int numCase = Integer.parseInt(bt.getName());
    int x = numCase / 4;
    int y = numCase % 4;

    if (!selection) {
            // dépôt
            if (PJeu.getCase(x, y).estVide()) {
            etatLB.setText("Case vide ! Choisissez une case avec des galets.");
            return;
        }

        // Vérification des galets restants
        if ((joueurCourant == 1 && nbgj1 <= 0) || (joueurCourant == 2 && nbgj2 <= 0)) {
            etatLB.setText("Vous n'avez plus de galets !");
            return;
        }

        this.compt++;           
        this.selection = true;  //  passe en phase d'égrainage
        this.xsel = x; this.ysel = y;
        this.xd = x; this.yd = y;
        this.pxd = -1; this.pyd = -1;

        // Dépôt du pion du joueur courant sur la case
        PJeu.deposePionCase(joueurCourant, xsel, ysel);
        if (joueurCourant == 1) nbgj1--; else nbgj2--;
        afficheJoueurs();

        // Duplication de la case dans caseCourante (pile à égrainer)
        this.caseCourante = new Case();
        for (int i = 0; i < PJeu.getCase(xsel, ysel).getNbPions(); i++)
            this.caseCourante.empilePion(PJeu.getCase(xsel, ysel).getValCase(i));

        this.nbPionsDepot = this.caseCourante.getNbPions();

        affichePanneau();

        // La case de départ est vidée (les pions sont dans caseCourante)
        PJeu.getCase(xsel, ysel).videCase();

        etatLB.setText("Égrainage : semez " + nbPionsDepot + " pions sur des cases adjacentes.");

    } else {
        //  égrainage
        if (nbPionsDepot != 0) {
            this.xa = x; this.ya = y;
            int val = this.caseCourante.getValCase(0); // Pion du bas de la pile

            // Vérification de la validité du mouvement via Jeu.jouePion()
            int code = lejeu.jouePion(pxd, pyd, xd, yd, xa, ya, val);

            if (code == 0) {
                // Mouvement valide : on dépose le pion
                this.nbPionsDepot--;
                this.caseCourante.defilePion(); // On enlève ce pion de la main
                pxd = xd; pyd = yd;            // Mise à jour des positions
                xd = xa; yd = ya;

                affichePanneau();

                if (nbPionsDepot == 0)          // Plus de pions : fin du tour
                    traiteFinTour();
                else
                    etatLB.setText("Égrainage : encore " + nbPionsDepot + " pion(s) à semer.");
            } else {
                etatLB.setText("Mouvement impossible !");
            }
        }
    }
    affichePanneau();
}


        


public void afficheJoueurs() {
    if (joueur1 == null || joueur2 == null) return;

    pseudoJ1.setText(joueur1.getPseudo());
    if (joueur1.getPhoto() != null)
        photoJ1.setImage(joueur1.getPhoto().getImage());

    pseudoJ2.setText(joueur2.getPseudo());
    if (joueur2.getPhoto() != null)
        photoJ2.setImage(joueur2.getPhoto().getImage());

    BCoulJ1.setBackground(java.awt.Color.RED);
    BCoulJ1.setOpaque(true);
    BCoulJ1.setBorderPainted(false);
    BCoulJ1.setText("");

    BCoulJ2.setBackground(new java.awt.Color(101, 52, 0));
    BCoulJ2.setOpaque(true);
    BCoulJ2.setBorderPainted(false);
    BCoulJ2.setText("");

    javax.swing.border.Border actif = javax.swing.BorderFactory.createLineBorder(java.awt.Color.GREEN, 3);
    javax.swing.border.Border inactif = javax.swing.BorderFactory.createLineBorder(java.awt.Color.LIGHT_GRAY, 1);
    if (joueurCourant == 1) {
        jPanel1.setBorder(actif);
        jPanel2.setBorder(inactif);
    } else {
        jPanel1.setBorder(inactif);
        jPanel2.setBorder(actif);
    }
}


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PCentre = new javax.swing.JPanel();
        panneauGauche = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        pseudoJ1 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        photoJ1 = new PanneauImage();
        BCoulJ1 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        pseudoJ2 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        photoJ2 = new PanneauImage();
        BCoulJ2 = new javax.swing.JButton();
        etatLB = new javax.swing.JLabel();
        East = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        panneauEgrainage = new javax.swing.JPanel();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu3 = new javax.swing.JMenu();
        jMenuItem5 = new javax.swing.JMenuItem();
        jMenuItem6 = new javax.swing.JMenuItem();
        jMenu1 = new javax.swing.JMenu();
        optSelection = new javax.swing.JMenuItem();
        jMenuItem1 = new javax.swing.JMenuItem();
        jMenuItem2 = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();
        jMenuItem3 = new javax.swing.JMenuItem();
        jMenuItem4 = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        PCentre.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        PCentre.setLayout(new java.awt.GridLayout(4, 4));
        getContentPane().add(PCentre, java.awt.BorderLayout.CENTER);

        panneauGauche.setPreferredSize(new java.awt.Dimension(150, 263));
        panneauGauche.setLayout(new java.awt.GridLayout(2, 1));

        jPanel1.setLayout(new javax.swing.BoxLayout(jPanel1, javax.swing.BoxLayout.Y_AXIS));

        pseudoJ1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pseudoJ1.setText("Pseudo Joueur 1");
        pseudoJ1.setAlignmentX(0.5F);
        jPanel1.add(pseudoJ1);

        jLabel1.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Joueur 1 :");
        jLabel1.setToolTipText("");
        jLabel1.setAlignmentX(0.5F);
        jPanel1.add(jLabel1);

        photoJ1.setPreferredSize(new java.awt.Dimension(100, 100));

        javax.swing.GroupLayout photoJ1Layout = new javax.swing.GroupLayout(photoJ1);
        photoJ1.setLayout(photoJ1Layout);
        photoJ1Layout.setHorizontalGroup(
            photoJ1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 150, Short.MAX_VALUE)
        );
        photoJ1Layout.setVerticalGroup(
            photoJ1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 189, Short.MAX_VALUE)
        );

        jPanel1.add(photoJ1);

        BCoulJ1.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);
        BCoulJ1.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        BCoulJ1.setPreferredSize(new java.awt.Dimension(0, 0));
        BCoulJ1.addActionListener(this::BCoulJ1ActionPerformed);
        jPanel1.add(BCoulJ1);

        panneauGauche.add(jPanel1);

        jPanel2.setLayout(new javax.swing.BoxLayout(jPanel2, javax.swing.BoxLayout.Y_AXIS));

        pseudoJ2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pseudoJ2.setText("Pseudo Joueur 2");
        pseudoJ2.setAlignmentX(0.5F);
        jPanel2.add(pseudoJ2);

        jLabel2.setFont(new java.awt.Font("Helvetica Neue", 1, 13)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Joueur 2 :");
        jLabel2.setToolTipText("");
        jLabel2.setAlignmentX(0.5F);
        jPanel2.add(jLabel2);

        photoJ2.setPreferredSize(new java.awt.Dimension(100, 100));

        javax.swing.GroupLayout photoJ2Layout = new javax.swing.GroupLayout(photoJ2);
        photoJ2.setLayout(photoJ2Layout);
        photoJ2Layout.setHorizontalGroup(
            photoJ2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 150, Short.MAX_VALUE)
        );
        photoJ2Layout.setVerticalGroup(
            photoJ2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 189, Short.MAX_VALUE)
        );

        jPanel2.add(photoJ2);

        BCoulJ2.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);
        BCoulJ2.setMaximumSize(new java.awt.Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));
        BCoulJ2.setPreferredSize(new java.awt.Dimension(0, 0));
        BCoulJ2.addActionListener(this::BCoulJ2ActionPerformed);
        jPanel2.add(BCoulJ2);

        panneauGauche.add(jPanel2);

        getContentPane().add(panneauGauche, java.awt.BorderLayout.WEST);

        etatLB.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etatLB.setPreferredSize(new java.awt.Dimension(0, 50));
        getContentPane().add(etatLB, java.awt.BorderLayout.SOUTH);

        jLabel3.setText("Galet à déposer :");

        panneauEgrainage.setPreferredSize(new java.awt.Dimension(150, 50));

        javax.swing.GroupLayout panneauEgrainageLayout = new javax.swing.GroupLayout(panneauEgrainage);
        panneauEgrainage.setLayout(panneauEgrainageLayout);
        panneauEgrainageLayout.setHorizontalGroup(
            panneauEgrainageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 150, Short.MAX_VALUE)
        );
        panneauEgrainageLayout.setVerticalGroup(
            panneauEgrainageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 298, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout EastLayout = new javax.swing.GroupLayout(East);
        East.setLayout(EastLayout);
        EastLayout.setHorizontalGroup(
            EastLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, EastLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel3)
                .addGap(22, 22, 22))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, EastLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(panneauEgrainage, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        EastLayout.setVerticalGroup(
            EastLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(EastLayout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(jLabel3)
                .addGap(27, 27, 27)
                .addComponent(panneauEgrainage, javax.swing.GroupLayout.PREFERRED_SIZE, 298, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        getContentPane().add(East, java.awt.BorderLayout.EAST);

        jMenu3.setText("Jeu");

        jMenuItem5.setText("Rejouer");
        jMenuItem5.addActionListener(this::jMenuItem5ActionPerformed);
        jMenu3.add(jMenuItem5);

        jMenuItem6.setText("Quitter");
        jMenuItem6.addActionListener(this::jMenuItem6ActionPerformed);
        jMenu3.add(jMenuItem6);

        jMenuBar1.add(jMenu3);

        jMenu1.setText("Joueurs");

        optSelection.setText("Sélectionner");
        optSelection.addActionListener(this::optSelectionActionPerformed);
        jMenu1.add(optSelection);

        jMenuItem1.setText("Ajouter");
        jMenuItem1.addActionListener(this::jMenuItem1ActionPerformed);
        jMenu1.add(jMenuItem1);

        jMenuItem2.setText("Visualisation");
        jMenuItem2.addActionListener(this::jMenuItem2ActionPerformed);
        jMenu1.add(jMenuItem2);

        jMenuBar1.add(jMenu1);

        jMenu2.setText("Statistiques");

        jMenuItem3.setText("Classement");
        jMenuItem3.addActionListener(this::jMenuItem3ActionPerformed);
        jMenu2.add(jMenuItem3);

        jMenuItem4.setText("Scores");
        jMenuItem4.addActionListener(this::jMenuItem4ActionPerformed);
        jMenu2.add(jMenuItem4);

        jMenuBar1.add(jMenu2);

        setJMenuBar(jMenuBar1);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem1ActionPerformed
    SaisieJoueurDlg diag = new SaisieJoueurDlg(this, true);

    diag.setVisible(true);
    
    if (diag.isOk()) {
        Joueur j = diag.getJoueur(); 
        this.listeJ.ajouteJoueur(j); 
    }

    }//GEN-LAST:event_jMenuItem1ActionPerformed

    private void jMenuItem2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem2ActionPerformed
    VisuJoueursDlg dlg = new VisuJoueursDlg(this, true, this.listeJ);
    dlg.setVisible(true);
    }//GEN-LAST:event_jMenuItem2ActionPerformed

    private void jMenuItem4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem4ActionPerformed
    ScoresDlg dlg = new ScoresDlg(this, true, this.listeJ, this.lp);
    dlg.setVisible(true);
    }//GEN-LAST:event_jMenuItem4ActionPerformed

    private void jMenuItem3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem3ActionPerformed
    ClassementDlg dlg = new ClassementDlg(this, true, this.listeJ, this.lp);
    dlg.setVisible(true); 
    }//GEN-LAST:event_jMenuItem3ActionPerformed

    private void optSelectionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_optSelectionActionPerformed
    SelectionJoueursDlg diag = new SelectionJoueursDlg(this, true, listeJ);
    diag.setVisible(true);

    if (diag.getOk()) {
        this.joueur1 = diag.getJoueur1();
        this.joueur2 = diag.getJoueur2();
        jMenuItem5.setEnabled(true);

        this.lejeu = new Jeu();
        this.PJeu = lejeu.getPlateau();

        this.joueurCourant = 1;
        this.nbgj1 = 8;
        this.nbgj2 = 8;
        this.compt = 0;
        this.caseCourante = null;
        this.selection = false;
        this.finPartie = false;
        this.partieEnCours = true;

        afficheJoueurs();
        affichePanneau();
        etatLB.setText("C'est au tour de " + joueur1.getPseudo());
    }
    }//GEN-LAST:event_optSelectionActionPerformed

    private void jMenuItem5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem5ActionPerformed
    if (joueur1 == null || joueur2 == null) return;
    this.lejeu = new Jeu();
    this.PJeu = lejeu.getPlateau();
    this.joueurCourant = 1;
    this.nbgj1 = 8;
    this.nbgj2 = 8;
    this.compt = 0;
    this.caseCourante = null;
    this.selection = false;
    this.finPartie = false;
    this.partieEnCours = true;
    affichePanneau();
    etatLB.setText("C'est au tour de " + joueur1.getPseudo());
    }//GEN-LAST:event_jMenuItem5ActionPerformed

    private void jMenuItem6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem6ActionPerformed
    System.exit(0);
    }//GEN-LAST:event_jMenuItem6ActionPerformed

    private void BCoulJ1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BCoulJ1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BCoulJ1ActionPerformed

    private void BCoulJ2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BCoulJ2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BCoulJ2ActionPerformed
    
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

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new P4P().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BCoulJ1;
    private javax.swing.JButton BCoulJ2;
    private javax.swing.JPanel East;
    private javax.swing.JPanel PCentre;
    private javax.swing.JLabel etatLB;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JMenuItem jMenuItem2;
    private javax.swing.JMenuItem jMenuItem3;
    private javax.swing.JMenuItem jMenuItem4;
    private javax.swing.JMenuItem jMenuItem5;
    private javax.swing.JMenuItem jMenuItem6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JMenuItem optSelection;
    private javax.swing.JPanel panneauEgrainage;
    private javax.swing.JPanel panneauGauche;
    private PanneauImage photoJ1;
    private PanneauImage photoJ2;
    private javax.swing.JLabel pseudoJ1;
    private javax.swing.JLabel pseudoJ2;
    // End of variables declaration//GEN-END:variables
}
