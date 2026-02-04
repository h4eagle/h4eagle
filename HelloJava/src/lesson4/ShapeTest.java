package lesson4;

public class ShapeTest {

	public static void main(String[] args) {

		Shape shape = new Circle(5);
		shape.showArea();

		shape = new Rectangle(5,10);
		shape.showArea();

		Circle c = new Circle(10);
		Rectangle r = new Rectangle(3,4);

		shape = r;

		if(shape instanceof Rectangle) {
			r.showArea();
		}
		else if(shape instanceof Circle) {
			c.showArea();
		}

		/*r= (Rectangle)shape;
		r.showArea();

		c= (Circle)shape;
		c.showArea();*/


	}

}
