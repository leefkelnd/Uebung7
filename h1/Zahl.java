package h1;

public class Zahl {

	public boolean even, small, positive;
	public int num;

	public void setEven() {
		even = (Math.abs(num) % 2 == 0);
		System.out.println(even);
	}

	public void setSmall() {
		small = num < 100;
		System.out.println(small);
	}

	public void setPositive() {
		positive = num > 0;
		System.out.println(positive);
	}
}
