package game.map.room;

public class Boss {
  private int health; // Health of the boss
  private int attackPower; // Attack power of the boss
  private boolean isDefeated; // Status of the boss
  
  //public Boss(int health, int attackPower){
  // this.health = health;
  //  this.attackPower = attackPower;
  //  this.isDefeated = false;
  //}
  
  public boolean runRoom(){
    return true;
  }
}

// 'takeDamage(int damage)': Reduces the boss's health by the specified damage and checks if the boss is defeated.
// 'attack()': Returns the attack power of the boss.
// 'isDefeated()': Returns whether the boss is defeated.
// 'getHealth()': Returns the current health of the boss.
