package game.player;
// Defines the player class

import game.Game;
import game.chara.Chara;
import game.map.Map;
import game.map.room.RoomType;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Player {
	public game.chara.charaInventory charaInventory;
	private int teamSize = 3; // Team cannot exceed given number of members
	private int teamRolls = 3; // The ammount of times the character can reroll the random character generator
	public ArrayList<Chara> team = new ArrayList<Chara>();
	ArrayList<Chara> poten = new ArrayList<Chara>();

	Random r = new Random();

	private String name;
	private int health;
	private int money;
	private int mana;
	private int baseDmg;

	private char in;

	public int xpos;
	public int ypos;


	public Inventory inv;

	public Player(String name, int health, int money, int mana, int dmg) {
		this.name = name;
		this.health = health;
		this.money = money;
		this.mana = mana;
		this.baseDmg = dmg;

		this.inv = new Inventory();
	}

	// Expects the team to be empty, used to initialise team at start of game
	// Uses the randomChara() from Chara.java to generate a set of
	// random characters as potential characters for the player
	// The player is able to choose up to 4
	public void selectTeam() {
		Scanner scan = new Scanner(System.in);
		int rolls = teamRolls - 1;
		boolean teamSelected = false;
		Game.clearScreen();

		genPoten();

		while (!teamSelected) {
			// Print 3 potential characters to choose from
			// Player either, select character, reroll or exit
			// reroll only when explicetly said, not on each character selection

			System.out.println("\033[0;1m" + "Select Your Team!\n");
			System.out.println("Your Current Team:");

			// If team empty, print "Team Empty", if not print team.toString()
			if (this.team.isEmpty()) {
				System.out.println("Team Empty\n");
			} else {
				printTeam();
				System.out.print("\n");
			}

			System.out.println("Charas to Choose:");
			printPoten();

			System.out.println("\ne) Save and exit");
			System.out.println("r) Reroll (" + rolls + ")");
			System.out.println("t) Remove a character from team\n");
			System.out.print("Select an Option: \n>");
			in = scan.nextLine().charAt(0);
			Game.clearScreen();

			switch (in) {
				case '0':
					addChar(poten.get(0));
					remPoten(0);
					break;
				case '1':
					addChar(poten.get(1));
					remPoten(1);
					break;
				case '2':
					addChar(poten.get(2));
					remPoten(2);
					break;
				case 't':
					// Remove a character from team
					Game.clearScreen();
					System.out.println("Which character to remove?");
					printTeam();

					// Try catch block here because if we try to modify an elemnt of an array out of
					// bounds, java will crash, however with the switch statement if the user inputs
					// a value not expected, nothing will happen.
					try {
						System.out.print(">");
						in = scan.nextLine().charAt(0);
						if (in >= 0 && in < this.team.size()) {
							throw new Exception("Input out of bounds for team");
						}
					} catch (Exception e) {
						System.out.println(e);
						System.out.print(">");
					}
					remChar(Character.getNumericValue(in));
					Game.clearScreen();
					break;
				case 'e':
					// If team has 1 or more memebers, allow the player to exit
					if (this.team.size() > 0) {
						teamSelected = true;
					} else {
						System.out.println("Team cannot be empty!");
					}
					break;
				case 'r':
					// Give the player an extra 2 rolls, giving 3 total "refreshes" of poten[]
					if (rolls <= 0) {
						System.out.println("Out of rerolls!");
					} else {
						rolls--;
						genPoten();
					}
					break;
			}
		}
	}

	// Adds a given character instance to the team
	public void addChar(Chara newChar) {
		if (this.team.size() >= 0 && this.team.size() <= 2) {
			this.team.add(newChar);
			System.out.println("Added Chara to team!");
		} else {
			System.out.println("Team is full!");
		}
	}

	// Removes a given index from team
	public void remChar(int i) {
		if (this.team.size() > 0) {
			System.out.println("Removingh index" + i);
			this.team.remove(i);
		} else {
			System.out.println("Cannot have no characters in your team!");
		}
	}

	// Removes character from potential list of characters
	private void remPoten(int index) {
		this.poten.remove(index);
	}

	// Generates arraylist of potential characters
	private void genPoten() {
		poten.clear();
		for (int i = 0; i < 3; i++) {
			poten.add(Chara.randomChara(5, 10));
		}
	}

	// Prints list of potential characters to console
	private void printPoten() {
		for (int i = 0; i < this.poten.size(); i++) {
			System.out.println(i + ") " + this.poten.get(i).getName() +
					" Damage: " + this.poten.get(i).getDmg() +
					" Health: " + this.poten.get(i).getHealth() +
					" Mana: " + this.poten.get(i).getMana() +
					" Speed: " + this.poten.get(i).getSpeed());
		}
	}

	// Prints team of characters to console
	public void printTeam() {
		for (int i = 0; i < this.team.size(); i++) {
			System.out.println(i + ") " + this.team.get(i).getName() +
					" Damage: " + this.team.get(i).getDmg() +
					" Health: " + this.team.get(i).getHealth() +
					" Mana: " + this.team.get(i).getMana() +
					" Speed: " + this.team.get(i).getSpeed());
		}
	}

	public String getName(){
		return this.name;
	}

	public void setName(String name){
		this.name = name;
	}

	// Ensures that movements are within bounds and are not moving onto an empty room
	public void move(char move, Map map){
		switch (move) {
			case 'u': if((this.ypos+1<map.height && this.ypos+1 >= 0) && !(map.map[this.xpos][this.ypos+1].getRoom()==RoomType.EMPTY) && (map.map[this.xpos][this.ypos+1].visible)){this.ypos++;}break;
			case 'd': if((this.ypos-1<map.height && this.ypos-1 >= 0) && !(map.map[this.xpos][this.ypos-1].getRoom()==RoomType.EMPTY) && (map.map[this.xpos][this.ypos-1].visible)){this.ypos--;}break;
			case 'l': if((this.xpos<map.length && this.xpos-1 >= 0) && !(map.map[this.xpos-1][this.ypos].getRoom()==RoomType.EMPTY) && (map.map[this.xpos-1][this.ypos].visible)){this.xpos--;}break;
			case 'r': if((this.xpos+1<map.length && this.xpos+1 >= 0) && !(map.map[this.xpos+1][this.ypos].getRoom()==RoomType.EMPTY) && (map.map[this.xpos+1][this.ypos].visible)){this.xpos++;}break;
		
			default: System.out.println("invalid");;break;
		}
	}
	//player move item from inventory to character inventory
	public void enablemovingItem () {
		Inventory.moveItemToCharaInventory();
	}

}
