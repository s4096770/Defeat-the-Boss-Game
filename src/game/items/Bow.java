package game.items;

public class Bow {
  private int baseDmg;
    private int cost;

    //baseDmg getter
    public int getBaseDmg() {
        return baseDmg;
    }
    //baseDmg setter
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
  
    public Bow (int baseDmg, int cost) {
      this.baseDmg = baseDmg;
      this.cost = cost;
        
    }
  
}
