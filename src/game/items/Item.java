package game.items;

public class Item {

    final ItemType type;

    final int mod;
    final int cost;

    public Bow bow;
    public Chestplate chest;
    public Helmet hel;
    public Shield shield;
    public Staff staff;
    public Sword sword;

    public Item(ItemType item, int cost, int mod) {
        this.type = item;
        this.mod = mod;
        this.cost = cost;
        switch (item) {
            case BOW:
                this.bow = new Bow(mod, cost);
                break;
            case CHESTPLATE:
                this.chest = new Chestplate(mod, cost);
                break;
            case HELMET:
                this.hel = new Helmet(mod, cost);
                break;
            case SHIELD:
                this.shield = new Shield(mod, cost);
                break;
            case STAFF:
                this.staff = new Staff(mod, cost);
                break;
            case SWORD:
                this.sword = new Sword(mod, cost);
                break;
            default:
                break;
        }
    }

    
   // TODO toString
   public String toString(){
    //print out the item, the name and the cost of the item
    return " ";
    }
}
