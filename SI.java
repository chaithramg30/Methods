package Math;

public class SI {
	 double calSI(){
		double p,t,r;
		p = 50000.0;
		t = 6.0;
		r = 3.5;
		double res =(p*r*t)/100;
		return res;
	}
	 public static void main(String[] args) {
		SI s =new SI();
		double SI = s.calSI();
		System.out.println(SI);
	}

}
