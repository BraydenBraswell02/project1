package project1.model;

import java.awt.Graphics2D;
import java.util.ArrayList;

import project1.Main;
import project1.model.observerpattern.DirectionEvent;
import project1.model.observerpattern.DirectionObserver;

import project1.model.observerpattern.Subject;
import project1.model.strategypattern.collisionobjects.SnakeBody;
import project1.model.strategypattern.gameobjects.GameObject;
import project1.model.strategypattern.gameobjects.SnakeHead;

public class Snake implements Subject {

	public ArrayList<DirectionObserver> observers = new ArrayList<DirectionObserver>();

	public ArrayList<GameObject> nodes = new ArrayList<GameObject>();

	public Vec2 translationVector = new Vec2(1, 0);

	public Snake() {}

	public void init(int sx, int sy, int length) {

		nodes.clear();

		nodes.add(new SnakeHead(sx, sy));

		for (int i = 1; i < length; i ++) { nodes.add(new SnakeBody(sx - i, sy)); }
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

		head().position.translate(translationVector);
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

	@Override
  public void addObserver(DirectionObserver o) { observers.add(o); }

  @Override
  public void removeObserver(DirectionObserver o) { observers.remove(o); }

  @Override
  public void notifyObserver(DirectionEvent e) {

    for (int i = 0; i < observers.size(); i ++) {

      switch (e) {
        case DirectionEvent.NORTH -> observers.get(i).north();
        case DirectionEvent.EAST  -> observers.get(i).east();
        case DirectionEvent.SOUTH -> observers.get(i).south();
				case DirectionEvent.WEST  -> observers.get(i).west();
      }
    }
  }
}
