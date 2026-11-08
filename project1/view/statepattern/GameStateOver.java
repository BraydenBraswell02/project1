package project1.view.statepattern;

import project1.view.AppWindow;

public class GameStateOver implements GameState {

  private final AppWindow context;

  public GameStateOver(AppWindow context) {

    this.context = context;

    context.startPauseButton.setEnabled(false);
    context.restartButton.setEnabled(true);
  }

  @Override
  public void goNext() { context.setGameState(new GameStateInit(context)); }

  @Override
  public void animate() {}
}
