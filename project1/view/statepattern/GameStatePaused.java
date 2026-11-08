package project1.view.statepattern;

import project1.Main;
import project1.view.AppWindow;

public class GameStatePaused implements GameState {

  private final AppWindow context;

  public GameStatePaused(AppWindow context) {

    this.context = context;

    context.startPauseButton.setText(AppWindow.START_BUTTON);
    context.startPauseButton.setEnabled(true);
    context.restartButton.setEnabled(true);

    Main.app.game.message = "Paused - Press <Start>";

    Main.app.gameLoopTimer.stop();
    Main.app.window.repaint();
  }

  @Override
  public void goNext() { context.setGameState(new GameStatePlaying(context)); }

  @Override
  public void animate() {}
}
