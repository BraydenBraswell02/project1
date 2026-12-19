package project1.model.strategypattern.collisionobjects;

import java.awt.Graphics2D;

import project1.Main;
import project1.view.statepattern.GameStateOver;

public class Wall extends CollisionObject {

	public Wall(int x, int y) {

		super(x, y);
	}

	public void performActionOnHit() {

		Main.app.window.setGameState(new GameStateOver(Main.app.window));

		Main.app.game.message = "Hit Wall - Press <Restart>";
	}

	public void draw(Graphics2D g2d) {}
}
