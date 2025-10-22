package game.map.room;

// ***NEEDS EDITING***

public class Npc {
  private String name; // Name of the NPC
  private String dialogue; // Dialogue of the NPC


  public Npc(String name, String dialogue) {
    this.name = name;
    this.dialogue = dialogue;
  }
  
  public Npc(){}
  // Constructor for NPC without a quest
  //public Npc (String name, String dialogue) {
  //  this(name, dialogue, null);
  //}

  public boolean runRoom(){
    return true;
  }

  // Get the name of the NPC
  public String getName() {
    return this.name;
  }

  // Get the dialogue of the NPC
  public String getDialogue() {
    return this.dialogue;
  }
}
