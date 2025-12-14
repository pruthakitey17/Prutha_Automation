package array;

public class ArrayString {

	public static void main(String[] args) {

//String D

		String[] emp_name = new String[5];
		emp_name[0] = "Prutha";
		emp_name[1] = "Ashwini";
		emp_name[2] = "Deep";
		emp_name[3] = "Divya";
		emp_name[4] = "Gauri";

		// for each loop

		for (String i : emp_name) {
			System.out.println(i);
			System.out.println("----------------------------------------------------------------");
			
			//for loop
		
		for ( int j=0; j < emp_name.length ; j++) {
			System.out.println(emp_name[j]);
		}
		System.out.println("--------------------");
		}
		System.out.println("The value of index 4 is as : " + emp_name [4]);
		}

	}


