package project1.model;

public class Vec2 {

	public int x;
	public int y;

	public Vec2(int x, int y) {

		this.x = x;
		this.y = y;
	}

	public void translate(int dx, int dy) {

		x += dx;
		y += dy;
	}

	public void translate(Vec2 dv) {

		x += dv.x;
		y += dv.y;
	}

	public boolean equals(Vec2 other) { return other.x == x && other.y == y; }

	public static Vec2 random(int rx, int ry) {

		return new Vec2(
			(int) (Math.random() * rx), (int) (Math.random() * ry)
		);
	}
}
