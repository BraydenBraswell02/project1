package project1.model.strategypattern.gameobjects;

import java.awt.Color;
import java.awt.Graphics2D;

import project1.model.Vec2;

public abstract class GameObject {

	public Color color;

	public Vec2 position;

	public GameObject(int x, int y) {

		position = new Vec2(x, y);
	}

	public abstract void draw(Graphics2D g2d);
}
