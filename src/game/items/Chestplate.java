package game.items;

public class Chestplate {
  private int armor;
    private int cost;

    //armor getter
    public int getArmor() {
        return armor;
    }
    //armor setter
    public void setArmor(int armor) {
        this.armor = armor;
    }
    //cost getter
    public int getCost() {
        return cost;
    }
    //cost setter
    public void setCost(int cost) {
        this.cost = cost;
    }

    
    public Chestplate (int armor, int cost) { 
      this.armor = armor;
      this.cost = cost;
        
    }
}
