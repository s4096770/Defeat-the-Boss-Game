package game.map;

import java.util.Scanner;

import game.map.room.Room;
import game.map.room.RoomType;
import game.player.Player;
import game.Game;
import game.chara.Chara;

public class Map {
	// char[][] map;
	public Room[][] map;
	public int length;
	public int height;
	public int xStart;
	public int yStart;

	// Map Constructor, declares a 2d array of rooms of length x and height y
	public Map(int x, int y) {
		this.map = new Room[x][y];
		this.length = x;
		this.height = y;
	}

	// Rooms are set once, and cannot be changed after defined
	public void setRoomType(RoomType type, int x, int y) {
		this.map[x][y] = new Room(type);
	}

	// Function to get a the type of a room
	// public RoomType getRoomType(int x, int y) {
	// return map[x][y].room;
	// }

	// Function to print the map to console
	// Iterates through the 2d array printing the value of each cell
	// The map goes iterates the first array highest to lowest, so that the last
	// point rendered will be index 0 of axis y
	// Then the first point of axis x will be rendered, from left to right

	public void print() {
		System.out.println("▘      ▝");
		for (int y = this.height - 1; y >= 0; y--) {
			System.out.print(' ');
			for (int x = 0; x < this.length; x++) {
				// System.out.println("x: " + x + " y: " + y);
				// If the room is not visible, dont print the room type, instead print a space
				// If the room is empty, print it, empty rooms act as walls
				// If the room is visible, print it
				if (map[x][y].visible || map[x][y].getRoom() == RoomType.EMPTY) {
					System.out.print(map[x][y].roomChar());
				} else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
		System.out.println("▖      ▗");
	}

	// TODO print() function updated so print overload isnt concurrent with print()
	// print() method overload to take in an interger, scale
	// prints the map to the scaleth size
	//public void print(int scale) {
	//	for (int i = 0; i < scale * length; i++) {
	//		for (int j = 0; j < scale * length; j++) {
	//			System.out.print(map[i / scale][j / scale]);
	//		}
	//		System.out.println();
	//	}
	//}

	// Allows player to move around the map
	// Show a blinking block to indicate players location

	public void print(Player player){
		String reset = "\u001B[0m";
		String blue = "\u001b[34m";
		System.out.println("▘      ▝");
		for (int y = this.height - 1; y >= 0; y--) {
			System.out.print(' ');
			for (int x = 0; x < this.length; x++) {
				// System.out.println("x: " + x + " y: " + y);
				// If the room is not visible, dont print the room type, instead print a space
				// If the room is empty, print it, empty rooms act as walls
				// If the room is visible, print it
				if (map[x][y].visible || map[x][y].getRoom() == RoomType.EMPTY) {
					if(x==player.xpos && y==player.ypos){System.out.print(blue+map[x][y].roomChar());} else {
						System.out.print(reset+map[x][y].roomChar());
					}
				} else {
					System.out.print(" ");
				}
			}
			System.out.println();
		}
		System.out.println("▖      ▗");
	}
}
