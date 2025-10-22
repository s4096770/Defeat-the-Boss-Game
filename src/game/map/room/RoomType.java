package game.map.room;

public enum RoomType {
	START('S'), // Where the character starts
	EMPTY('█'), // Empty Room
	NPC('N'), // Room with Npc
	ENEMY('E'), // Room with enemies
	REST('R'), // Room where the players can rest?
	BOSS('B'); // Boss Room

	public final char roomChar;

	RoomType(char roomChar) {
		this.roomChar = roomChar;
	}

	public char toChar() {
		return roomChar;
	}
}
