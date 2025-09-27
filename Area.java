package Math;

public class Area {
	double calArea() {
		double b,h;
		b = 30.0;
		h = 80.0;
		double res =(b*h)*1/2;
		return res;
	}
	public static void main(String[] args) {
		Area A = new Area();
		double Area = A.calArea();
		System.out.println(Area);
		}
}
