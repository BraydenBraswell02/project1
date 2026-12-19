package project1.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import project1.Main;
import project1.model.SnakeGame;
import project1.model.strategypattern.collisionobjects.CollisionObject;
import project1.model.strategypattern.gameobjects.GameObject;
import project1.view.statepattern.GameStatePlaying;

public class GameLoopTimerListener implements ActionListener {

  @Override
  public void actionPerformed(ActionEvent e) {

    Main.app.window.getGameState().animate();

    if (Main.app.window.getGameState() instanceof GameStatePlaying) { detectCollision(); }

    Main.app.window.repaint();
  }

  private void detectCollision() {

    for (int i = 0; i < SnakeGame.gameObjects.size(); i ++) {

      GameObject gameObject = SnakeGame.gameObjects.get(i);

      if (gameObject instanceof CollisionObject) {

        CollisionObject collisionObject = (CollisionObject) gameObject;

        if (Main.app.game.snake.head().isTouching(collisionObject)) { collisionObject.performActionOnHit(); }
      }
    }
  }
}
