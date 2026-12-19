package project1.view.statepattern;

import project1.Main;
import project1.model.Vec2;
import project1.view.AppWindow;

public class GameStateInit implements GameState {

  private final AppWindow context;

  public GameStateInit(AppWindow context) {

    this.context = context;

    context.startPauseButton.setText(AppWindow.START_BUTTON);
    context.startPauseButton.setEnabled(true);
    context.restartButton.setEnabled(false);

    Main.app.game.init();
    Main.app.gameLoopTimer.stop();
    Main.app.window.repaint();

    Main.app.game.snake.translationVector = new Vec2(1, 0);
  }

  @Override
  public void goNext() { context.setGameState(new GameStatePlaying(context)); }

  @Override
  public void animate() {}
}
