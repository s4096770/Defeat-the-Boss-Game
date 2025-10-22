package game.player;

import game.Game;
import game.items.Item;
import game.items.ItemType;
import game.chara.charaInventory;
import java.util.ArrayList;
import java.util.Scanner;


public class Inventory {

    private static ArrayList<Item> inv;
    public static charaInventory charaInv;

    static Scanner itemInput = new Scanner(System.in);


    public Inventory() {

        inv = new ArrayList<>();

        this.charaInv = new charaInventory();
    }

    public Item getItem(int index) {

        return this.inv.get(index);
    }

    public void addItem(ItemType type, int cost, int mod) {

        inv.add(new Item(type, cost, mod));
    }

    
    //search inventory 
    //give item to chara as string
    //else return null
    public String searchInventory (int index) {
        if (inv.get(index)!= null) {
            return inv.get(index).toString();
        }
        return null;
    }

    //move item to charaInventory
    public static void moveItemToCharaInventory(int index) {

        //letting player input what item they want to move to charaInventory
        System.out.println("type the number which is  next to the item you want to move to the character inventory");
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

    //this method gets the item input from charainventory
    public Item get(int iteminput) {
        return this.inv.get(iteminput);
    }

    //this method gets the remove the item that the player input form charainventory
    public void remove(int index) {
        this.inv.remove(index);
    }

}
