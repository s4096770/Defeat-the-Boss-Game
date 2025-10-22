package game.chara;

import java.util.Random;
public class Chara {
	private String name;

	private int health;
	private int dmg;
	private int mana;
	private int speed;

	public Chara(String name, int health, int dmg, int mana, int speed) {
		this.name = name;
		this.health = health;
		this.dmg = dmg;
		this.mana = mana;
		this.speed = speed;
	}

	// Health getter and setter
	public int getHealth() {
		return this.health;
	}

	public void setHealth(int health) {
		this.health = health;
	}

	// Dmg getter and setter
	public int getDmg() {
		return this.dmg;
	}

	public void setDmg(int dmg) {
		this.dmg = dmg;
	}

	// Mana getter and setter
	public int getMana() {
		return this.mana;
	}

	public void setMana(int mana) {
		this.mana = mana;
	}

	// Speed getter and setter
	public int getSpeed() {
		return this.speed;
	}

	public void setSpeed(int speed) {
		this.speed = speed;
	}

	// Speed getter and setter
	public String getName() {
		return this.name;
	}

	public void setName(String name) {
		this.name = name;
	}

	// Generates a character with random values between an scale of min and max
	// The idea is that in later stages of the level, you can generate stronger
	// potential characters for your team, you dont want early game an op character
	// or underpowered in late game
	public static Chara randomChara(int l, int h) {
		Random r = new Random();
		Chara t = new Chara(

		"Name: ", // TODO Generate Random Names

				r.nextInt(h - l) + l,
				r.nextInt(h - l) + l,
				r.nextInt(h - l) + l,
				r.nextInt(h - l) + l);

		return t;
	}

	public String toString() {
		return "Name: " + this.name + "\n" +
				"Health: " + this.health + "\n" +
				"Damage: " + this.dmg + "\n" +
				"Mana: " + this.mana + "\n" +
				"Speed: " + this.speed + "\n";
	}

	public int doDmg(){
    return (int) ((Math.random() * ((this.dmg+5) - (this.dmg-5))) + (this.dmg-5));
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


  public void equipItem(){
//We need a way for characters to "equip" an item, maybe you can have a property in the Chara of this.sword; and when the player wants to assign
// a new item, you can set the sword to that value, then in the Chara you can modify the doDmg to take in the swords value


  }
}
