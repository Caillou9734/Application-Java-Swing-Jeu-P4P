
public class Plateau {
    private Case[][] tab; 

    public Plateau() {
        this.tab = new Case[4][4];
        initPlateau(); // initialise les cases vides
    }

    private void initPlateau() {
        for (int i = 0; i < 4; i++)
            for (int j = 0; j < 4; j++)
                tab[i][j] = new Case();
    }

    public boolean caseValide(int x, int y) {
        return x >= 0 && x <= 3 && y >= 0 && y <= 3;
    }

    public Case getCase(int x, int y) {
        if (caseValide(x, y)) return tab[x][y];
        else return null;
    }

    public int getSommetCase(int x, int y) {
        if (caseValide(x, y)) return getCase(x, y).getSommetCase();
        else return -1;
    }

    
    public void deposePionCase(int val, int x, int y) {
        if (caseValide(x, y))
            tab[x][y].empilePion(val);
    }

   
    public void initPlateauJeu() {
        // Vide tout d'abord
        for (int i = 0; i < 4; i++)
            for (int j = 0; j < 4; j++)
                tab[i][j].videCase();

        // Place 2 galets neutres dans les 4 coins
        int[] coins = {0, 3};
        for (int i : coins)
            for (int j : coins) {
                tab[i][j].empilePion(0);
                tab[i][j].empilePion(0);
            }
    }

   
    public void afficheValPlateau() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (tab[i][j].estVide()) {
                    System.out.print("Vide\t");
                } else {
                    String s = "";
                    for (int k = 0; k < tab[i][j].getNbPions(); k++)
                        s += tab[i][j].getValCase(k);
                    System.out.print(s + "\t");
                }
            }
            System.out.println();
        }
    }
}
