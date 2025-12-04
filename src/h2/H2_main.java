package h2;

import java.util.Arrays;

public class H2_main {

	public static void main(String[] args) {
		int[] a = {5,9,21,4,5};
		int[] b = {5,9,21,4,5};
		
		int[] c = change(a,b,1,3);
		
		System.out.println("a: "+Arrays.toString(a));
		System.out.println(Arrays.toString(c));
		
	}
	public static int[] change(int[] a, int[] b, int start, int end) {
		boolean istIdentisch = Arrays.equals(a, b);
		if (end > start && !istIdentisch) {
			return Arrays.copyOf(a, a.length);
		}
		if (end > start && istIdentisch) {
			Arrays.sort(a);
			return Arrays.copyOfRange(a, start, end);
		}
		return new int[0];
	}
	
	
}
