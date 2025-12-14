package array;

public class Array_intro {

	public static void main(String[] args) {

		// Array index start from zero

		// integer

		int[] a = new int[5];

		// memory allocation :for int- 4 byte*5 = 20
		// for long 8 byte *5 = 40

		a[0] = 80;
		a[1] = 50;
		a[2] = 60;
		a[3] = 70;
		a[4] = 40;
		// array exception index out of bound - error we get when we exceed the length
		// of array

		// for each loop / enhance loop

		for (int i : a) {
			System.out.println(i);
		}
		System.out.println("lenght of the array is as:" + a.length);

		System.out.println("Value at index is:" + a[3]);

		System.out.println("-----------------------------------");

		// for loop

		for (int j = 0; j < 5; j++) {
			System.out.println(a[j]);
			// or for (int j=0; j<5 or j <= a.length- 1 or j<=4 ;j++);

		}
	}
}
