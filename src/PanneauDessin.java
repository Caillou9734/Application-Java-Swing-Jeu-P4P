import java.awt.Color;
import java.awt.Graphics;
import javax.swing.JPanel;

public class PanneauDessin extends JPanel {
    private int v, total;

    public void setStats(int v, int total) {
        this.v = v;
        this.total = total;
        repaint(); // Force le dessin à se refaire
    }

    @Override
protected void paintComponent(Graphics g) {
    super.paintComponent(g);
    if (total > 0) {
        //   calcule le diamètre maximum 
        int diametre = Math.min(getWidth() - 20, getHeight() - 80);
        
        //  Centrage horizontal
        int x = (getWidth() - diametre) / 2;
        int y = 10; 

        int angleV = (int)((double) v / total * 360);
        
        //  Dessin du camembert 
        g.setColor(Color.GREEN);
        g.fillArc(x, y, diametre, diametre, 0, angleV);
        
        g.setColor(Color.RED);
        g.fillArc(x, y, diametre, diametre, angleV, 360 - angleV);

        //  Dessin de la légende 
        int debutLegendeY = getHeight() - 50;
        
        g.setColor(Color.GREEN);
        g.fillRect(10, debutLegendeY, 15, 15);
        g.setColor(Color.BLACK);
        g.drawString("Victoires : " + v, 30, debutLegendeY + 12);

        g.setColor(Color.RED);
        g.fillRect(10, debutLegendeY + 20, 15, 15);
        g.setColor(Color.BLACK);
        g.drawString("Défaites : " + (total - v), 30, debutLegendeY + 32);
    }
}
}