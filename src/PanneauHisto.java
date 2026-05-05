import java.awt.Graphics;
import javax.swing.JPanel;

public class PanneauHisto extends JPanel {
    private LesJoueurs lesJo;
    private int[] tabC;
    private java.awt.Color[] couleurs;

    public void setData(LesJoueurs lesJo, int[] tabC, java.awt.Color[] couleurs) {
        this.lesJo = lesJo;
        this.tabC = tabC;
        this.couleurs = couleurs;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (lesJo == null || lesJo.getNbJoueurs() == 0) return;

        int nbJo = lesJo.getNbJoueurs();
        int largeurMax = getWidth();
        int hautMax = getHeight() - 40;
        int largRect = largeurMax / nbJo;
        int decalageLarg = 10;

        int maxGagne = 1;
        for (int i = 0; i < nbJo; i++) {
            int v = lesJo.getJoueur(tabC[i]).getNbpartiesGagnees();
            if (v > maxGagne) maxGagne = v;
        }

        for (int i = 0; i < nbJo; i++) {
            Joueur j = lesJo.getJoueur(tabC[i]);
            int nbGagne = j.getNbpartiesGagnees();
            int hautBarre = (nbGagne * hautMax) / maxGagne;

            g.setColor(couleurs[i]);
            int x = i * largRect + decalageLarg;
            int y = hautMax - hautBarre;
            g.fillRect(x, y, largRect - decalageLarg, hautBarre);

            g.setColor(java.awt.Color.BLACK);
            g.drawString(j.getPseudo(), x, hautMax + 15);
            g.drawString("" + nbGagne, x + largRect / 2 - 5, hautMax + 30);
        }
    }
}