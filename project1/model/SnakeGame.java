package project1.model;

import java.util.ArrayList;

import project1.Main;
import project1.model.strategypattern.collisionobjects.Apple;
import project1.model.strategypattern.collisionobjects.Wall;
import project1.model.strategypattern.gameobjects.GameObject;

public class SnakeGame {

  public static final int SCALE = 20;

  public static final int SCENE_WIDTH  = 30;
  public static final int SCENE_HEIGHT = 20;

  public static final int PER_FOOD_SCORE = 10;

  public static final int START_LEN = 6;

  public static final Vec2 START_POS = new Vec2(6, 3);

  public static ArrayList<GameObject> gameObjects = new ArrayList<GameObject>();

  public Snake snake = new Snake();

  public Apple apple = new Apple();

  public String message;

  public int score;

  public void init() {

    snake.init(START_POS.x, START_POS.y, START_LEN);

    apple.randomPosition();

    score = 0;

    message = "Press <Start> to play";

    gameObjects.clear();

    gameObjects.add(Main.app.game.apple);

    for (int i = 0; i < Main.app.game.snake.length(); i ++) {

      gameObjects.add(Main.app.game.snake.nodes.get(i));
    }

    for (int i = -1; i <= SCENE_WIDTH; i ++) {

      for (int j = -1; j <= SCENE_HEIGHT; j ++) {

        if (i == -1 || j == -1 || i == SCENE_WIDTH || j == SCENE_HEIGHT) {

          gameObjects.add(new Wall(i, j));
        }
      }
    }
  }
}
