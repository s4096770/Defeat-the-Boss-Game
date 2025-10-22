import game.Game;
import game.map.maps.secondMap;

public class App {
  public static void main(String[] args) {
    Game game = new Game(); // Instantiate our game object
    game.map = secondMap.loadMap(); // Load our map
    game.initGame(); // Initialise game giving player name input and option to start game
    game.player.selectTeam(); // Opens dialog to allow player to select their starting team
    game.gameLoop(); // Main game loop which reiterates until end goal met
  }
}
