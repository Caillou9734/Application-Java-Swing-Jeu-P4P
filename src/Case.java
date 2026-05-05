public class Case {
    private java.util.ArrayList<Integer> pions;

    public Case() {
        this.pions = new java.util.ArrayList<>();
    }
    public int getSommetCase() {
        if (this.pions.isEmpty()) {
            return -1; 
        }
        return this.pions.get(this.pions.size() - 1);
    }

    public void empilePion(int val) {
        this.pions.add(val);
    }

    public int defilePion() {
        if (!this.pions.isEmpty()) {
            return this.pions.remove(0); // bas de la pile
        }
        return -1;
    }

    // Autres méthodes utiles 
    public int getNbPions() { return pions.size(); }
    public void videCase() { this.pions.clear(); }
    public boolean estVide() { return this.pions.isEmpty(); }
    
    public int getValCase(int i) {
        if (i >= 0 && i < this.pions.size()) {
            return this.pions.get(i);
        }
        return -1;
    }
}