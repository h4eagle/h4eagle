package lesson4;

public final class Rectangle extends Shape{

	private double w;
	private double h;

	public Rectangle (double w, double h) {
		this.w =w;
		this.h =h;
	}

	public void showArea() {
		double area = w*h;
		System.out.println("사각형의 면적: "+ area);
	}

	/*public static void main(String args[]) {
		Rectangle rec = new Rectangle(2.0, 3.0);
		rec.showArea();
	}*/
}
