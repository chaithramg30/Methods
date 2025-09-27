package Math;

public class Circle {
    double calcCircle() {
    double pi,r;
    pi=3.14;
    r=4;
    double res = pi*r*r;
    return res;
}

	public static void main(String[]args) {
		Circle C = new Circle();
		double Circle = C.calcCircle();
		System.out.println(Circle);
	}
}