package project1.model.observerpattern;

import project1.Main;
import project1.model.Vec2;

public class WestObserver implements DirectionObserver {

	@Override
	public void north() {}

	@Override
	public void east() {}

	@Override
	public void south() {}

	@Override
	public void west() { Main.app.game.snake.translationVector = new Vec2(-1, 0); }
}
