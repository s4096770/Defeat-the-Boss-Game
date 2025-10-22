package game.items;

public class Sword {

    private int baseDmg;
    private int cost;

    public int getBaseDmg() {
        return baseDmg;
    }

    //armor setter
    public void setBaseDmg(int baseDmg) {
        this.baseDmg = baseDmg;
    }

    //cost getter
    public int getCost() {
        return cost;
    }

    //cost setter
    public void setCost(int cost) {
        this.cost = cost;
    }

    //starter shield
    public Sword(int baseDmg, int cost) {
        this.baseDmg = baseDmg;
        this.cost = cost;
    }
}
