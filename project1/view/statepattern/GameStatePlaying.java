package project1.view.statepattern;

import project1.Main;
import project1.view.AppWindow;

public class GameStatePlaying implements GameState {

  private final AppWindow context;

  public GameStatePlaying(AppWindow context) {

    this.context = context;

    context.startPauseButton.setText(AppWindow.PAUSE_BUTTON);
    context.startPauseButton.setEnabled(true);
    context.restartButton.setEnabled(false);

    Main.app.game.message = "";

    Main.app.gameLoopTimer.start();
  }

  @Override
  public void goNext() { context.setGameState(new GameStatePaused(context)); }

  @Override
  public void animate() {

    Main.app.game.snake.update();
  }
}
