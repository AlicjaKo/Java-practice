public class Main {
	public static void main(String[] args) {
		Student Alicja = new Student("Alicja", 21, "Software Engineering");
		Laptop laptop = new Laptop(1234);
		
		System.out.println(Alicja.sayHi());
		Alicja.doHomework();
		System.out.println(laptop.turnOn());
		System.out.println(laptop.getSerialNumber());
		System.out.println(laptop.functionality());
	}
}
