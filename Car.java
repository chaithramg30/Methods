package Math;

public class Car {
	void start() {
		System.out.println("car starts");
	}
	void changeGear(int gn){
		System.out.println("car gear changed to "+  gn +" gear");
		if(gn==0) {
			stop();
			
		}
	}
	void stop() {
		System.out.println("car stops");
	}
	

}
