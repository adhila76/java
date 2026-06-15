package java_programs;
class person{
	private int age;
	public int getAge() {
		return age;
	}
	
	public void setAge(int age) {
		this.age=age;
	}
}
public class encapsulation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
person p1=new person();
p1.setAge(21);
System.out.println("My age is "+p1.getAge());
	}

}
