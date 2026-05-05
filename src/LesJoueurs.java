import java.util.ArrayList;
import javax.swing.ImageIcon;

public class LesJoueurs {
    private ArrayList<Joueur> lstj;

    public LesJoueurs() {
        this.lstj = new ArrayList<>();
    }

    public void ajouteJoueur(Joueur j) {
        this.lstj.add(j);
    }

    public int getNbJoueurs() {
        return this.lstj.size();
    }

    public Joueur getJoueur(int i) {
        if (i >= 0 && i < lstj.size()) return this.lstj.get(i);
        return null;
    }

    public int getIndiceJoueur(Joueur j) {
        return this.lstj.indexOf(j);
    }

    public Joueur rechJoueur(String p) {
        for (Joueur j : lstj) {
            if (j.getPseudo().equalsIgnoreCase(p)) return j;
        }
        return null;
    }

    public void supprimeJoueur(Joueur j) {
        this.lstj.remove(j);
    }

    public LesJoueurs getJoueursNiveau(int niv) {
        LesJoueurs res = new LesJoueurs();
        for (Joueur j : lstj) {
            if (j.getNiveau() == niv) res.ajouteJoueur(j);
        }
        return res;
    }

    @Override
    public String toString() {
        String s = "";
        for (int i = 0; i < lstj.size(); i++) {
            s += (i + 1) + ". " + lstj.get(i).toString() + "\n";
        }
        return s;
    }

   
    public void creationJoueursTest(LesParties lp) {
        Joueur jm = new Joueur("Mario");
        java.net.URL urlM = getClass().getResource("/Img/mario.png");
        if (urlM != null) jm.setPhoto(new ImageIcon(urlM));

        Joueur jma = new Joueur("Marcus");
        java.net.URL urlMa = getClass().getResource("/Img/marcus.jpg");
        if (urlMa != null) jma.setPhoto(new ImageIcon(urlMa));

        Joueur jp = new Joueur("Pikachu");
        java.net.URL urlP = getClass().getResource("/Img/pikatchu.png");
        if (urlP != null) jp.setPhoto(new ImageIcon(urlP));

        Joueur jh = new Joueur("Halo");
        java.net.URL urlH = getClass().getResource("/Img/halo.jpg");
        if (urlH != null) jh.setPhoto(new ImageIcon(urlH));

        Joueur js = new Joueur("Sonic");
        java.net.URL urlS = getClass().getResource("/Img/sonic.png");
        if (urlS != null) js.setPhoto(new ImageIcon(urlS));

        Partie p;

        // Mario gagne contre Marcus (deux fois)
        jm.ajoutPartieJoue(jma, 1);  jma.ajoutPartieJoue(jm, -1);  
        p = new Partie(jm, jma, 10, 1); lp.ajoutePartie(p);

        jm.ajoutPartieJoue(jma, 1);  jma.ajoutPartieJoue(jm, -1);  
        p = new Partie(jm, jma, 12, 1); lp.ajoutePartie(p);

        jm.ajoutPartieJoue(jma, 1);  jma.ajoutPartieJoue(jm, -1);  
        jm.ajoutPartieJoue(jma, 1);  jma.ajoutPartieJoue(jm, -1);  

        // Mario gagne contre Pikachu
        jm.ajoutPartieJoue(jp, 1);   jp.ajoutPartieJoue(jm, -1);   
        p = new Partie(jm, jp, 14, 1); lp.ajoutePartie(p);

        jm.ajoutPartieJoue(jp, 1);   jp.ajoutPartieJoue(jm, -1);  
        p = new Partie(jm, jp, 8, 1); lp.ajoutePartie(p);

        // Marcus gagne contre Pikachu
        jma.ajoutPartieJoue(jp, 1);  jp.ajoutPartieJoue(jma, -1);  
        p = new Partie(jma, jp, 18, 1); lp.ajoutePartie(p);

        // Mario gagne contre Halo
        jm.ajoutPartieJoue(jh, 1);   jh.ajoutPartieJoue(jm, -1);  
        p = new Partie(jm, jh, 12, 1); lp.ajoutePartie(p);

        // Mario gagne contre Sonic
        jm.ajoutPartieJoue(js, 1);   js.ajoutPartieJoue(jm, -1);  
        p = new Partie(jm, js, 8, 1); lp.ajoutePartie(p);

        // Marcus gagne contre Pikachu
        jma.ajoutPartieJoue(jp, 1);  jp.ajoutPartieJoue(jma, -1); 
        p = new Partie(jma, jp, 8, 1); lp.ajoutePartie(p);

        // Pikachu gagne contre Halo (3 fois)
        jp.ajoutPartieJoue(jh, 1);   jh.ajoutPartieJoue(jp, -1);   
        p = new Partie(jp, jh, 8, 1); lp.ajoutePartie(p);

        jp.ajoutPartieJoue(jh, 1);   jh.ajoutPartieJoue(jp, -1);   
        p = new Partie(jp, jh, 8, 1); lp.ajoutePartie(p);

        jp.ajoutPartieJoue(jh, 1);   jh.ajoutPartieJoue(jp, -1);   
        p = new Partie(jp, jh, 8, 1); lp.ajoutePartie(p);

        this.ajouteJoueur(jm);
        this.ajouteJoueur(js);
        this.ajouteJoueur(jma);
        this.ajouteJoueur(jp);
        this.ajouteJoueur(jh);
    }
}
