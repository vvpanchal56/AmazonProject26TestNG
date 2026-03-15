package StringPrograms;

public class ArmstrongNumber {

	public static void main(String[] args) 
	{
		   int arm = 0, a, d, no;

	        no = 15;   // <-- Hard-coded number (you can change it)

	        d = no;     // store original value

	        while (no > 0) {
	            a = no % 10;          // extract last digit
	            no = no / 10;         // remove last digit
	            arm = arm + a * a * a; // add cube of digit
	        }

	        if (arm == d) {
	            System.out.println("Armstrong number = "+arm);
	        } else {
	            System.out.println("Not Armstrong number = "+arm);
	        }
	}

}
