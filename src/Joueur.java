import java.util.ArrayList;
import javax.swing.ImageIcon;

public class Joueur {
    private String pseudo;
    private ImageIcon photo;
    private int niveau;
    private ArrayList<Joueur> adversaires; 
    private ArrayList<Integer> resultats;  

    public Joueur() {
        this.pseudo = "pseudo";
        this.niveau = 1;
        this.adversaires = new ArrayList<>();
        this.resultats = new ArrayList<>();
        java.net.URL url = getClass().getResource("/Img/joueurDefaut.png");
        this.photo = (url != null) ? new ImageIcon(url) : null;
    }

    public Joueur(String pseudo) {
        this.pseudo = pseudo;
        this.niveau = 1;
        this.adversaires = new ArrayList<>();
        this.resultats = new ArrayList<>();
        java.net.URL url = getClass().getResource("/Img/joueurDefaut.png");
        this.photo = (url != null) ? new ImageIcon(url) : null;
    }

    public String getPseudo() { return pseudo; }
    public void setPseudo(String pseudo) { this.pseudo = pseudo; }
    public ImageIcon getPhoto() { return this.photo; }
    public void setPhoto(ImageIcon photo) { this.photo = photo; }
    public int getNiveau() { return this.niveau; }
    public void setNiveau(int niveau) { this.niveau = niveau; }
    public ArrayList<Integer> getResultats() { return this.resultats; }

    public int getNba() { return this.adversaires.size(); }

    public Joueur getAdversaire(int i) {
        if (i >= 0 && i < this.adversaires.size())
            return this.adversaires.get(i);
        else return null;
    }

    public ArrayList<Integer> getResultatsAdv(String adv) {
        ArrayList<Integer> lst = new ArrayList<>();
        for (int i = 0; i < this.adversaires.size(); i++)
            if (this.adversaires.get(i).pseudo.equals(adv))
                lst.add(this.resultats.get(i));
        return lst;
    }

    public LesJoueurs getAdversaires() {
        LesJoueurs lj = new LesJoueurs();
        for (int i = 0; i < this.adversaires.size(); i++) {
            Joueur jo = this.adversaires.get(i);
            boolean trouve = false;
            for (int j = 0; j < lj.getNbJoueurs(); j++)
                if (lj.getJoueur(j).getPseudo().equals(jo.getPseudo()))
                    trouve = true;
            if (!trouve) lj.ajouteJoueur(jo);
        }
        return lj;
    }

    
    public void ajoutPartieJoue(Joueur j, int res) {
        this.adversaires.add(j);
        this.resultats.add(res);
        if (res == 1)
            if (this.niveau != 10)
                this.niveau += 1;
    }

    public int getNbpartiesGagnees() {
        int compt = 0;
        for (int i = 0; i < this.resultats.size(); i++)
            if (this.resultats.get(i) == 1) compt++;
        return compt;
    }

    public int getNbpartiesPerdues() {
        int compt = 0;
        for (int i = 0; i < this.resultats.size(); i++)
            if (this.resultats.get(i) == -1) compt++;  
        return compt;
    }

    public int getNbpartiesNul() {
        int compt = 0;
        for (int i = 0; i < this.resultats.size(); i++)
            if (this.resultats.get(i) == 0) compt++;
        return compt;
    }

    @Override
    public String toString() {
        String s = "=== " + pseudo + " ===\n";
        s += "Niveau : " + niveau + "\n";
        s += "Parties jouées : " + getNba() + "\n";
        s += "Victoires : " + getNbpartiesGagnees() + "\n";
        s += "Défaites : " + getNbpartiesPerdues() + "\n";
        s += "Nuls : " + getNbpartiesNul() + "\n";
        s += "--- Historique ---\n";
        for (int i = 0; i < this.adversaires.size(); i++) {
            String res;
            if (this.resultats.get(i) == 1)       res = "Victoire";
            else if (this.resultats.get(i) == -1)  res = "Défaite";
            else                                    res = "Nul";
            s += "  vs " + this.adversaires.get(i).getPseudo() + " → " + res + "\n";
        }
        return s;
    }
}
