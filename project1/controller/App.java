package project1.controller;

import javax.swing.Timer;

import project1.model.SnakeGame;
import project1.model.observerpattern.EastObserver;
import project1.model.observerpattern.NorthObserver;
import project1.model.observerpattern.SouthObserver;
import project1.model.observerpattern.WestObserver;
import project1.view.AppWindow;

public class App implements Runnable {

  public static final int FPS = 10;
  public static final int DELAY = 1000 / FPS;

  public AppWindow window = new AppWindow();

  public SnakeGame game = new SnakeGame();

  public Timer gameLoopTimer = new Timer(DELAY, new GameLoopTimerListener());

  public void init() {

    game.init();

    game.snake.addObserver(new NorthObserver());
    game.snake.addObserver(new EastObserver());
    game.snake.addObserver(new SouthObserver());
    game.snake.addObserver(new WestObserver());

    window.init();

    window.pack();
    window.setLocationRelativeTo(null);
    window.setVisible(true);
  }

  @Override
  public void run() {
  }
}
