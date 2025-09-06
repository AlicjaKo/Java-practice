public class Laptop implements Device{
	int serialNumber;
	
	public Laptop(int number) {
		this.serialNumber = number;
	}
	
	public String functionality() {
		return "I give you access to internet and to my computing power!";
	}
	
	public String turnOn() {
	 return "I turn on!";
	}
	
	public int getSerialNumber() {
		return this.serialNumber;
	}
}
