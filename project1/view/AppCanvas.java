package project1.view;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JPanel;

import project1.Main;
import project1.model.SnakeGame;

public class AppCanvas extends JPanel {

  public AppCanvas() {

    setPreferredSize(new java.awt.Dimension(SnakeGame.SCENE_WIDTH * SnakeGame.SCALE, SnakeGame.SCENE_HEIGHT * SnakeGame.SCALE));
    setBackground(Color.BLACK);
  }

  @Override
  public void paintComponent(Graphics g) {

    super.paintComponent(g);

    Graphics2D g2d = (Graphics2D) g;

    for (int i = 0; i < SnakeGame.gameObjects.size(); i ++) {

      SnakeGame.gameObjects.get(i).draw(g2d);
    }

    g2d.setColor(Color.GRAY);
    g2d.setFont(new Font("Courier New", Font.BOLD, 28));

    g2d.drawString(Main.app.game.message, 50, 140);

    g2d.setColor(Color.WHITE);

    g2d.drawString("Score: " + Main.app.game.score, 10, 20);
  }
}
