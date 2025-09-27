package Math;

public class Driver {
	void drive() {
		System.out.println("Driver enter the car");
		Car c = new Car();
		c.start();
		c.changeGear(1);
		c.changeGear(3);
		c.changeGear(5);
		System.out.println("driver drives the car very fast");
		c.changeGear(0);
		
	}

}
