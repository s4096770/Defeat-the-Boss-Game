package game.chara;


// This is the inventory of the individual character
// They will have an arraylist of items similar to the players inventory
// Create functions from the player and acharacters inventory that allows them to move items to and from
    // Ie the player gets a sword, then the player chooses who to give that sword to, if they give it to a character, create the functions to allow that process



import game.Game;
import game.items.Item;
import game.player.Inventory;
import java.util.ArrayList;
import java.util.Scanner;


public class charaInventory {
    //setting up an inventory grid for players which the item would be
    //search through the inventory of the player if it found, remove from player.inventory.java
    //return the item else return null

    private ArrayList<Item> charaInv;
    public Inventory inv;
    Scanner itemInput = new Scanner(System.in);


    public void charaInventory() {

        charaInv = new ArrayList<>();
    }

    //this enable player inventory to add item to chara inventory
    public void add(Item item) {
        charaInv.add(item);
    }

    //move items from character inventory to player inventory
    public void moveItemToInventory(int index) {
        //letting player input what item they want to move to charaInventory
        System.out.println("type the number which is next to the item you want to move to the character inventory");
        System.out.println("1. Bow");
        System.out.println("2. Chestplate");
        System.out.println("3. Helmet");
        System.out.println("4. Shield");
        System.out.println("5. Staff");
        System.out.println("6. Sword");
        System.out.println("7. Null");


        int iteminput = itemInput.nextInt();

        //if the item input from user is included in the item type
        if (iteminput == 1 || iteminput == 2 || iteminput == 3 || iteminput == 4 || iteminput == 5 || iteminput == 6) {
            charaInv.add(inv.get(iteminput));
            inv.remove(index);
        }
        else if (iteminput == 7) {
            //return to homepage
            Game.clearScreen();
        }


    }
}
