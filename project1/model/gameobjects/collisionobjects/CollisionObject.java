package project1.model.gameobjects.collisionobjects;

import java.awt.Graphics2D;

import project1.model.gameobjects.GameObject;

public abstract class CollisionObject extends GameObject {

	public CollisionObject(int x, int y) {

		super(x, y);
	}

	public abstract void performActionOnHit();

	public abstract void draw(Graphics2D g2d);
}
