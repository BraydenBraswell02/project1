package project1.controller;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import project1.Main;
import project1.model.Snake;
import project1.model.Directions.East;
import project1.model.Directions.North;
import project1.model.Directions.South;
import project1.model.Directions.West;

public class KeyPressedListener extends KeyAdapter {

  public void keyPressed(KeyEvent e) {

    Snake snake = Main.app.game.snake;

    switch (e.getKeyCode()) {
      case KeyEvent.VK_UP    -> { if (!(snake.direction instanceof South))  snake.direction = new North(); }
      case KeyEvent.VK_DOWN  -> { if (!(snake.direction instanceof North))  snake.direction = new South(); }
      case KeyEvent.VK_LEFT  -> { if (!(snake.direction instanceof East))   snake.direction = new West();  }
      case KeyEvent.VK_RIGHT -> { if (!(snake.direction instanceof West))   snake.direction = new East();  }
    }
  }
}
