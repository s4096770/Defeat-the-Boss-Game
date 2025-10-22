package game.map.room;

import java.util.ArrayList;
import java.util.Scanner;

import game.Game;
import game.entity.EnemyEntity;
import game.player.Player;

public class Enemy {
  private ArrayList<EnemyEntity> enemies;
  private boolean turn;

  // Single function will handle room, that when this is called, the end result
  // will either the room be compelted or not, return a boolean representation
  // Take in enemies, take in Player object
  // Loop
  // Random speed stat of first enemy, from 0 to 1, random double, if double
  // greater than speed stat, player goes first
  // Allow Player to choose their character, to attack which enemy
  // When enemies turn Choose the character of greatest damage, and attack the
  // players character of lowest health
  // Repeat until Either enemies defeated or player defeated
  public Enemy() {
  }

  public boolean runRoom(Player player) {
    Scanner scan = new Scanner(System.in);
    boolean result = false;
    boolean finished = false;
    char c;
    char e;
    int a = 0;
    int b = 0;
    do {
      this.turn = (Math.random() > enemies.get(0).speed) ? true : false;
      if (turn) {
        Game.clearScreen();
        System.out.println("Your turn!\n");
        player.printTeam();
        System.out.println("Choose your attacker (0,1...)");
        System.out.print(">");
        c = scan.nextLine().charAt(0);
        printEnemies();
        System.out.println("Who do you attack?");
        System.out.print(">");
        e = scan.nextLine().charAt(0);
        enemies.get(e).takeDmg(player.team.get(c).doDmg());
      } else {
        for (int i = 1; i < this.enemies.size(); i++) {
          if (enemies.get(i - 1).dmgMax > enemies.get(i).dmgMax) {
            a = i;
          }
        } // Gets attacker of greatest damage
        for (int i = 1; i < this.enemies.size(); i++) {
          if (player.team.get(i - 1).getHealth() < player.team.get(i).getHealth()) {
            b = i;
          }
        } // Gets player character of lowest health
        player.team.get(b).takeDmg(enemies.get(a).doDmg());
      }
      // Loop over both teams, if any dead, remove them
      for (int i = 0; i < this.enemies.size(); i++) {
        if (!this.enemies.get(i).isAlive()) {
          this.enemies.remove(i);
        }
      }
      for (int i = 0; i < player.team.size(); i++) {
        if (!player.team.get(i).isAlive()) {
          player.team.remove(i);
        }
      }
      if (this.enemies.isEmpty()) {
        result = true;
        finished = true;
      } else if (player.team.isEmpty()) {
        result = false;
        finished = true;
      }
    } while (!finished);
    return result;
  }

  public void printEnemies() {
    for (int i = 0; i < this.enemies.size(); i++) {
      System.out.println(i + ") " + this.enemies.get(i).getHealth());
    }
  }
}
