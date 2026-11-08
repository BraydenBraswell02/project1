package project1.model;

import java.awt.Graphics2D;
import java.util.ArrayList;

import project1.Main;
import project1.model.Directions.Direction;
import project1.model.Directions.East;
import project1.model.gameobjects.GameObject;
import project1.model.gameobjects.SnakeHead;
import project1.model.gameobjects.collisionobjects.SnakeBody;

public class Snake {

	public ArrayList<GameObject> nodes = new ArrayList<GameObject>();

	public Direction direction;

	public Snake() {}

	public void init(int sx, int sy, int length) {

		nodes.clear();

		nodes.add(new SnakeHead(sx, sy));

		for (int i = 1; i < length; i ++) { nodes.add(new SnakeBody(sx - i, sy)); }

		direction = new East();
	}

	public void addNode() {

		nodes.add(new SnakeBody(-1, -1));

		SnakeGame.gameObjects.add(Main.app.game.snake.nodes.getLast());
	}

	public void update() {

		for (int i = nodes.size() - 1; i > 0; i --) {

			nodes.get(i).position.x = nodes.get(i - 1).position.x;
			nodes.get(i).position.y = nodes.get(i - 1).position.y;
		}

		head().position.translate(direction.getVector());
	}

	public SnakeHead head() { return (SnakeHead) nodes.get(0); }

	public int length() { return nodes.size(); }

	public void draw(Graphics2D g2d) {

		for (int i = 0; i < nodes.size(); i ++) { nodes.get(i).draw(g2d); }
	}

	public boolean contains(Vec2 v2) {

		for (int i = 0; i < nodes.size(); i ++) {

			if (nodes.get(i).position.equals(v2)) { return true; }
		}

		return false;
	}
}
