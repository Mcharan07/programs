/*abstract class Shape
{
	String shapetype;

	Shape(String shapetype)
	{
		this.shapetype = shapetype;
	}

	String dispShape()
	{
		return shapetype;
	}

	abstract double area();
}*/

/*class Shape
{
	String shapetype;

	Shape(String shapetype)
	{
		this.shapetype = shapetype;
	}

	String dispShape()
	{
		return shapetype;
	}

	double area()
	{
		return 0.0;
	}
}*/

interface Shape
{
	//String SHAPETYPE = "";

	/*Shape(String shapetype)
	{
		SHAPETYPE = shapetype;
	}*/

	String dispShape();

	double area();
}

class Square implements Shape
{
	String shapetype;
	double side;

	Square(String shapetype, double side)
	{
		this.shapetype = shapetype;
		this.side = side;
	}

	public String dispShape()
	{
		return shapetype;
	}

	public double area()
	{
		return side * side;
	}	
}

/*class Rectangle extends Shape
{
	double length, breadth;

	Rectangle(String shapetype, double length, double breadth)
	{
		super(shapetype);
		this.length = length;
		this.breadth = breadth;
	}

	double area()
	{
		return length * breadth;
	}	
}

class Circle extends Shape
{
	double radius;

	Circle(String shapetype, double radius)
	{
		super(shapetype);
		this.radius = radius;
	}

	double area()
	{
		return Math.PI * radius * radius;
	}
}

class Triangle extends Shape
{
	double base, height;

	Triangle(String shapetype, double base, double height)
	{
		super(shapetype);
		this.base = base;
		this.height = height;
	}

	double area()
	{
		return 0.5 * base * height;
	}
}*/

class ShapesDemoInterface
{
	public static void main(String[] args)
	{
		//Shape shp = new Shape("No Shape");

		Square s = new Square("SQUARE", 25.4);

		System.out.println(s.dispShape() + " : " + s.area());

		/*Rectangle r = new Rectangle("RECTANGLE", 12.3, 45.6);

		Circle c = new Circle("CIRCLE", 10.4);

		Triangle t = new Triangle("TRIANGLE", 12.5, 25.4);

		System.out.println(s.dispShape() + " : " + s.area());

		System.out.println(r.dispShape() + " : " + r.area());

		System.out.println(c.dispShape() + " : " + c.area());

		System.out.println(t.dispShape() + " : " + t.area());

		Shape[] sharr = {shp, s, r, c, t};

		for(Shape sh : sharr)
		{
			System.out.println(sh.dispShape() + " : " + sh.area());
		}*/

		
	}
}