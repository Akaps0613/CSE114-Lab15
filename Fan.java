package Lab15;

public class Fan {
	public static final int SLOW = 1;
	public static final int MEDIUM = 2;
	public static final int FAST = 3;

	private int speed;
	private boolean isOn;
	private double radius;
	private String color;

	public Fan() {
		this.speed = SLOW;
		this.isOn = false;
		this.radius = 5.0;
		this.color = "blue";
	}

	public int getSpeed() {
		return speed;
	}

	public void setSpeed(int speed) {
		this.speed = speed;
	}

	public boolean isOn() {
		return isOn;
	}

	public void setOn(boolean isOn) {
		this.isOn = isOn;
	}

	public double getRadius() {
		return radius;
	}

	public void setRadius(double radius) {
		this.radius = radius;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public String toString() {
		if (isOn) {
			return "Fan speed: " + speed + ", color: " + color + ", radius: " + radius;
		} else {
			return "Fan color: " + color + ", radius: " + radius + ", fan is off";
		}
	}
}
