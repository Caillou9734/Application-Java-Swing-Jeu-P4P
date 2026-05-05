
public class Jeu {
    private Plateau platJeu; 

    public Jeu() {
        this.platJeu = new Plateau();
        this.platJeu.initPlateauJeu(); // 2 galets neutres dans les coins
        this.platJeu.afficheValPlateau();
    }

    // Retourne le plateau de jeu
    public Plateau getPlateau() {
        return this.platJeu;
    }

    // vérifie l'alignement de 4 galets pour le joueur valj

    public boolean gagne(int valj) {
        if (valj != 1 && valj != 2) return false;
        return verifLignes(valj) || verifColonnes(valj) || verifDiagonales(valj);
    }

    private boolean verifLignes(int valj) {
        for (int i = 0; i < 4; i++) {
            if (platJeu.getSommetCase(i, 0) == valj &&
                platJeu.getSommetCase(i, 1) == valj &&
                platJeu.getSommetCase(i, 2) == valj &&
                platJeu.getSommetCase(i, 3) == valj)
                return true;
        }
        return false;
    }

    private boolean verifColonnes(int valj) {
        for (int j = 0; j < 4; j++) {
            if (platJeu.getSommetCase(0, j) == valj &&
                platJeu.getSommetCase(1, j) == valj &&
                platJeu.getSommetCase(2, j) == valj &&
                platJeu.getSommetCase(3, j) == valj)
                return true;
        }
        return false;
    }

    private boolean verifDiagonales(int valj) {
        boolean diag1 = (platJeu.getSommetCase(0, 0) == valj &&
                         platJeu.getSommetCase(1, 1) == valj &&
                         platJeu.getSommetCase(2, 2) == valj &&
                         platJeu.getSommetCase(3, 3) == valj);
        boolean diag2 = (platJeu.getSommetCase(3, 0) == valj &&
                         platJeu.getSommetCase(2, 1) == valj &&
                         platJeu.getSommetCase(1, 2) == valj &&
                         platJeu.getSommetCase(0, 3) == valj);
        return diag1 || diag2;
    }

    // adjacence sans diagonale

    public boolean adjacent(int xd, int yd, int xa, int ya) {
        int dx = Math.abs(xa - xd);
        int dy = Math.abs(ya - yd);
        return (dx == 1 && dy == 0) || (dx == 0 && dy == 1);
    }

    // retourne 0 si ok, 1 si retour arrière, 2 si non adjacent

    public int jouePion(int pxd, int pyd, int xd, int yd, int xa, int ya, int valp) {
        // Pas de retour arrière 
        if (xa == pxd && ya == pyd) {
            System.out.println("Mouvement interdit : pas de retour arrière");
            return 1;
        }
        // La case d'arrivée doit être adjacente 
        if (!adjacent(xd, yd, xa, ya)) {
            System.out.println("Mouvement interdit : positions non adjacentes");
            return 2;
        }
        // Dépôt du pion sur la case d'arrivée
        platJeu.deposePionCase(valp, xa, ya);
        return 0;
    }
}
