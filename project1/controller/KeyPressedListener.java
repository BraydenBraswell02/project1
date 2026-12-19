package project1.controller;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import project1.Main;
import project1.model.Snake;
import project1.model.observerpattern.DirectionEvent;

public class KeyPressedListener extends KeyAdapter {

  public void keyPressed(KeyEvent e) {

    Snake snake = Main.app.game.snake;

    switch (e.getKeyCode()) {
      case KeyEvent.VK_UP    -> { snake.notifyObserver(DirectionEvent.NORTH); }
      case KeyEvent.VK_DOWN  -> { snake.notifyObserver(DirectionEvent.SOUTH); }
      case KeyEvent.VK_LEFT  -> { snake.notifyObserver(DirectionEvent.WEST); }
      case KeyEvent.VK_RIGHT -> { snake.notifyObserver(DirectionEvent.EAST); }
    }
  }
}
