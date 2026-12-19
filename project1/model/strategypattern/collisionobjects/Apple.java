package project1.model.strategypattern.collisionobjects;

import java.awt.Color;
import java.awt.Graphics2D;

import project1.Main;
import project1.model.SnakeGame;
import project1.model.Vec2;

public class Apple extends CollisionObject {

	public Apple() {

		super(-1, -1);
	}

	@Override
	public void performActionOnHit() {

		Main.app.game.snake.addNode();

    randomPosition();

		Main.app.game.score += SnakeGame.PER_FOOD_SCORE;
	}

	@Override
	public void draw(Graphics2D g2d) {

		g2d.setColor(Color.RED);

		g2d.fillRect(position.x * SnakeGame.SCALE, position.y * SnakeGame.SCALE, SnakeGame.SCALE, SnakeGame.SCALE);
	}

	public void randomPosition() {

		do {

			position = Vec2.random(SnakeGame.SCENE_WIDTH, SnakeGame.SCENE_HEIGHT);

		} while (Main.app.game.snake.contains(position));
	}
}
