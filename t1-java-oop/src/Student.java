public class Student extends Human {
	String degree;
	
	public Student(String name, int age, String degree) {
		super(name, age);
		this.degree = degree;
	}
	
	public void doHomework() {
		System.out.println("I need more coffee! Then I can do my homework from " + degree);
	}
}
