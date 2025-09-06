public abstract class Human {
	int age;
	String name;
	
	public Human(String myName, int myAge) {
		this.name = myName;
		this.age = myAge;
	}
	
	public String sayHi() {
		return "Hi, my name is " + this.name + ", it's nice to meet you!";
	}
}
