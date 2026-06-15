package java_programs;
abstract class Shape{
	abstract void draw();
}
class Rectangle extends Shape{
	void draw()
	{
		System.out.println("drawing rectangle");
	}
}
class circle1 extends Shape{
	void draw()
	{
		System.out.println("drawing circle");
	}
}
public class abstraction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Shape s=new circle1();
s.draw();
	}

}
