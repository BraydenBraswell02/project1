package project1.model.strategypattern.gameobjects;

import java.awt.Color;
import java.awt.Graphics2D;

import project1.model.SnakeGame;
import project1.model.strategypattern.collisionobjects.CollisionObject;

public class SnakeHead extends GameObject {

	public SnakeHead(int x, int y) {

		super(x, y);
	}

	public boolean isTouching(CollisionObject cObj) {

		return cObj.position.x == position.x && cObj.position.y == position.y;
	}

	@Override
	public void draw(Graphics2D g2d) {

		g2d.setColor(Color.WHITE);

		g2d.fillRect(position.x * SnakeGame.SCALE, position.y * SnakeGame.SCALE, SnakeGame.SCALE, SnakeGame.SCALE);
	}
}
