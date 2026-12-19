package project1.controller;

import javax.swing.Timer;

import project1.model.SnakeGame;
import project1.model.observerpattern.East;
import project1.model.observerpattern.North;
import project1.model.observerpattern.South;
import project1.model.observerpattern.West;
import project1.view.AppWindow;

public class App implements Runnable {

  public static final int FPS = 10;
  public static final int DELAY = 1000 / FPS;

  public AppWindow window = new AppWindow();

  public SnakeGame game = new SnakeGame();

  public Timer gameLoopTimer = new Timer(DELAY, new GameLoopTimerListener());

  public void init() {

    game.init();

    game.snake.addObserver(new North());
    game.snake.addObserver(new East());
    game.snake.addObserver(new South());
    game.snake.addObserver(new West());

    window.init();

    window.pack();
    window.setLocationRelativeTo(null);
    window.setVisible(true);
  }

  @Override
  public void run() {
  }
}
