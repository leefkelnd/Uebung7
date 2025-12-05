package h2;

import java.util.Arrays;

public class H2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] a = { 3,2,5 }, b = { 3,2,5 };
		int start = 6, end = 5;
		System.out.println(Arrays.toString(change(a, b, start, end)));
		
	}

	static public int[] change(int[] a, int[] b, int start, int end) {
		if (end > start && Arrays.compare(a, b) != 0) {
			int[] a2 = Arrays.copyOf(a, a.length);
			return a2;
		}
		if (end > start && Arrays.compare(a, b) == 0) {
			Arrays.sort(a);
			int[] a3 = Arrays.copyOfRange(a, start, end);
			return a3;
		}
		if (end <= start) {
			int[] a0 = {};
			return a0;
		}
		else return a;
	}
}
