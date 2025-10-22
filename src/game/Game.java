package game;

import game.map.Map;
import game.map.room.RoomType;
import game.player.Player;

import java.util.Scanner;

public class Game {
	public Map map;
	public Player player; 
	private boolean roomStatus = false;
	private boolean gameFinished = false;

	// Constructor without character arguments, when called the Player class will
	// randomly generate health, money, mana and dmg
	public Game() {
		map = new Map(6, 6);
		player = new Player(null, 0, 0, 0, 0);
	}

	// Overloaded Constructor with character arguments
	public Game(String name, int health, int money, int mana, int dmg) {
		map = new Map(6, 6);
		player = new Player(name, health, money, mana, dmg);
	}

	// Asks user for name and if they want to start the game
	public void initGame() {
		clearScreen();

		// Set players location to start of map
		this.player.xpos = this.map.xStart;
		this.player.ypos = this.map.yStart;

		Scanner scan = new Scanner(System.in);
		System.out.println("Welcome to Game!\n");

		// If players name null player not initialised
		if (player.getName() == null) {
			System.out.println("What is your name?");
			System.out.print(">");
			player.setName(scan.nextLine());
		}

		// Ask player if they want to start the game, if not exit the program
		System.out.println("\ns) Start Game");
		System.out.println("e) Exit Game\n");
		System.out.print(">");

		// Loop input until valid input
		Boolean valid = false;
		char in = scan.nextLine().charAt(0);
		do {
			switch (in) {
				case 'e':
					valid = true;
					System.exit(0);
				case 's':
					valid = true;
					break;
				default:
					System.out.println("Invalid Input");
					System.out.print(">");
					in = scan.nextLine().charAt(0);
					break;
			}
		} while (!valid);
	}
	//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

	// Main Game Logic Loop
	public void gameLoop() {
		openAdjacentRooms(); // Called once to open the first room for the player
		do {
			if(roomStatus){openAdjacentRooms();roomStatus=false;} // Roomstatus will be set true if the player compeleted succesfully the previous room
			openMap();
			roomStatus = enterRoom();
		} while (!this.gameFinished);
	}

	//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

	// TODO Load Map, map could be exported into a json document and then imported
	// allowing for predefined external maps
	// public void loadMap(String path){
	//
	// }

	// Helper that sends code to clear console screen
	public static void clearScreen() {
		System.out.print("\033[H\033[2J");
	}

	// Attempts to set adjacent rooms to visible, encapsulated in try catch as rooms
	// may be out of bounds, if they are out of bounds able to be ignored as rooms cannot be entered
	public void openAdjacentRooms() {
		try {
			if (!(this.map.map[this.player.xpos + 1][this.player.ypos].room() == RoomType.EMPTY)) {
				this.map.map[this.player.xpos + 1][this.player.ypos].visible = true;
			}
		} catch (Exception e) {
		}
		try {
			if (!(this.map.map[this.player.xpos - 1][this.player.ypos].room() == RoomType.EMPTY)) {
				this.map.map[this.player.xpos - 1][this.player.ypos].visible = true;
			}
		} catch (Exception e) {
		}
		try {
			if (!(this.map.map[this.player.xpos][this.player.ypos + 1].room() == RoomType.EMPTY)) {
				this.map.map[this.player.xpos][this.player.ypos + 1].visible = true;
			}
		} catch (Exception e) {
		}
		try {
			if (!(this.map.map[this.player.xpos][this.player.ypos - 1].room() == RoomType.EMPTY)) {
				this.map.map[this.player.xpos][this.player.ypos - 1].visible = true;
			}
		} catch (Exception e) {
		}
	}

	// Opens a dialog to allow the player to move around the map
	// Loops dialog until room entered
	public void openMap() {
		boolean entered = false;
		do {
			clearScreen();
			char in = 'A';
			Scanner sc = new Scanner(System.in);
			System.out.println("Map!\n");
			map.print(player);
			System.out.println("w) Move Up");
			System.out.println("a) Move Left");
			System.out.println("s) Move Down");
			System.out.println("d) Move Right");
			System.out.println("e) Enter Room\n");
			System.out.print(">");
			in = sc.nextLine().charAt(0);
			switch (Character.toLowerCase(in)) {
				case 'w':
					player.move('u', map);
					break;
				case 'a':
					player.move('l', map);
					break;
				case 's':
					player.move('d', map);
					break;
				case 'd':
					player.move('r', map);
					break;
				case 'e':
					entered = true;
					break;
				default:
					break;
			}
		} while (!entered);
	}

	public boolean enterRoom(){
		// If room completed and boss, game finished
		if (this.map.map[player.xpos][player.ypos].runRoom(this.player) && (this.map.map[player.xpos][player.ypos].getRoom()==RoomType.BOSS)){
			gameFinished = true; return true;
		}
		// else if room not boss, return result of room which will either be complete or not, true / false
		return this.map.map[player.xpos][player.ypos].runRoom(this.player);
	}
}
