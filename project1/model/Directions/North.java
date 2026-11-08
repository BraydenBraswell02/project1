package project1.model.Directions;

import project1.model.Vec2;

public class North implements Direction {

	public Vec2 getVector() { return new Vec2(0, -1); }
}
