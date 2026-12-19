package project1.model.observerpattern;

import project1.Main;
import project1.model.Vec2;

public class NorthObserver implements DirectionObserver {

	@Override
	public void north() { Main.app.game.snake.translationVector = new Vec2(0, -1); }

	@Override
	public void east() {}

	@Override
	public void south() {}

	@Override
	public void west() {}
}
