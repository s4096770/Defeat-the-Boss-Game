package game.map.room;

import game.player.Player;

// INFO This Room.java is a wrapper for Boss/Enemy/Npc/Rest.java allowing them to be stored in the 2d map array

public class Room {
  public RoomType room;
  public Boss boss;
  public Enemy enemy;
  public Npc npc;
  public Rest rest;

  // Has the room been "completed"? if so player can freely move through
  // Is the room visible? If the player is in an adjacent room, allow this room to be visible
  public boolean completed = false;
  public boolean visible = false;

  public Room(RoomType room){
    this.room = room;
    switch (room) {
      case BOSS: this.boss = new Boss();break;
      case ENEMY: this.enemy = new Enemy();break;
      case NPC: this.npc = new Npc();break;
      case REST: this.rest = new Rest();break;
      case EMPTY:break;
      default:break;
    }
  }

  public Object room(){
    switch(this.room){
    case BOSS: return this.boss;
    case ENEMY: return this.enemy;
    case NPC: return this.npc;
    case REST: return this.rest;
    default: return new Room(null); // Returns a null room if no room specified
    }
  }

  public RoomType getRoom(){
    return this.room;
  }

  public char roomChar(){
    return this.room.toChar();
  }

  public boolean runRoom(Player player){
    // Switch statement to run room
    // return yes / no if room "conquered"
    switch(this.room){
      case BOSS: break;
      case ENEMY: this.enemy.runRoom(player); break;
      case NPC: break;
      case REST: break;
      default: break;
    }
    return true;
  }
}
