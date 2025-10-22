package game.map.maps;

import game.map.Map;
import game.map.room.Room;
import game.map.room.RoomType;

// Helper which predefines our map, including where differant rooms are etc.
public class secondMap {
  private static Map map = new Map(6, 6);
  public static Map loadMap() {

    // Starting coordinates of map
    map.xStart = 2;
    map.yStart = 0;

    map.map[0][0] = new Room(RoomType.EMPTY);
    map.map[1][0] = new Room(RoomType.EMPTY);
    map.map[2][0] = new Room(RoomType.START);map.map[2][0].visible = true;
    map.map[3][0] = new Room(RoomType.EMPTY);
    map.map[4][0] = new Room(RoomType.ENEMY);
    map.map[5][0] = new Room(RoomType.BOSS);
    map.map[0][1] = new Room(RoomType.EMPTY);
    map.map[1][1] = new Room(RoomType.EMPTY);
    map.map[2][1] = new Room(RoomType.ENEMY);
    map.map[3][1] = new Room(RoomType.EMPTY);
    map.map[4][1] = new Room(RoomType.NPC);
    map.map[5][1] = new Room(RoomType.EMPTY);
    map.map[0][2] = new Room(RoomType.ENEMY);
    map.map[1][2] = new Room(RoomType.NPC);
    map.map[2][2] = new Room(RoomType.ENEMY);
    map.map[3][2] = new Room(RoomType.ENEMY);
    map.map[4][2] = new Room(RoomType.ENEMY);
    map.map[5][2] = new Room(RoomType.EMPTY);
    map.map[0][3] = new Room(RoomType.ENEMY);
    map.map[1][3] = new Room(RoomType.EMPTY);
    map.map[2][3] = new Room(RoomType.EMPTY);
    map.map[3][3] = new Room(RoomType.NPC);
    map.map[4][3] = new Room(RoomType.EMPTY);
    map.map[5][3] = new Room(RoomType.EMPTY);
    map.map[0][4] = new Room(RoomType.NPC);
    map.map[1][4] = new Room(RoomType.ENEMY);
    map.map[2][4] = new Room(RoomType.EMPTY);
    map.map[3][4] = new Room(RoomType.ENEMY);
    map.map[4][4] = new Room(RoomType.ENEMY);
    map.map[5][4] = new Room(RoomType.BOSS);
    map.map[0][5] = new Room(RoomType.EMPTY);
    map.map[1][5] = new Room(RoomType.BOSS);
    map.map[2][5] = new Room(RoomType.EMPTY);
    map.map[3][5] = new Room(RoomType.EMPTY);
    map.map[4][5] = new Room(RoomType.EMPTY);
    map.map[5][5] = new Room(RoomType.EMPTY);
    return map;
  }
}
