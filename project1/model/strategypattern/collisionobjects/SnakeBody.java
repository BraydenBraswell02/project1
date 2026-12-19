package project1.model.strategypattern.collisionobjects;

import java.awt.Color;
import java.awt.Graphics2D;

import project1.Main;
import project1.model.SnakeGame;
import project1.view.statepattern.GameStateOver;

public class SnakeBody extends CollisionObject {

	public SnakeBody(int x, int y) {

		super(x, y);

		color = Color.white;
	}

	@Override
	public void performActionOnHit() {

		Main.app.window.setGameState(new GameStateOver(Main.app.window));

		color = Color.GRAY;

		Main.app.game.message = "Hit Self - Press <Restart>";
	}

	@Override
	public void draw(Graphics2D g2d) {

		g2d.setColor(color);

		g2d.fillRect(position.x * SnakeGame.SCALE, position.y * SnakeGame.SCALE, SnakeGame.SCALE, SnakeGame.SCALE);
	}
}
