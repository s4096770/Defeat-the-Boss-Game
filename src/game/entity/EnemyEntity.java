package game.entity;

public class EnemyEntity {
  public int maxHealth; // Max health the enemy can be, will be defaulted to health
  public int health; // Enemy Health
  public int dmgMin; // Min damage enemy can do
  public int dmgMax; // Max damage enemy can do
  public double speed; // Speed of enemy, used to calc who goes first
  public double mult; // Multiplier of dmg, for eg if enemy stronger, 0.8 mult to reduce damage to enemy by 20%, allows for more variation

  public EnemyEntity(int health, int dmgMin, int dmgMax, double mult){
    this.health = this.maxHealth = health;
    this.dmgMin = dmgMin;
    this.dmgMax = dmgMax;
    this.mult = mult;
    this.speed = ((Math.random() * (1))); // Speed is random number from 0 to 1, with 1 being greatest
  }

  // If health less than or equal to 0 enemy dead
  // Health shouldn't be in negative but accept negative values anyway
  public boolean isAlive(){
    return this.health<=0 ? true : false;
  }

  // If health less than damage taken, health is zero, if not health - dmg
  public void takeDmg(int dmg){
    this.health = (this.health<=dmg) ? 0: this.health-dmg;
  }

  // Returns a random value between dmgMin and dmgMax, value then casted to int as health system being done in 
  // integers for simplicity
  public int doDmg(){
    return (int) ((Math.random() * (this.dmgMax - this.dmgMin)) + this.dmgMin);
  }

  // Return health
  public int getHealth(){
    return this.health;
  }
  public double getSpeed(){
    return this.speed;
  }
}
