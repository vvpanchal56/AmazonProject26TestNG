package StringPrograms;

public class CountDigit {

	public static void main(String[] args)
	{
		/*int number = 987654;  // <-- you can change the number
        int count = 0;
        int temp = number;    // store original value

        while (temp > 0) 
        {
            temp = temp / 10;  // remove last digit
            count++;           // increase digit count
        }

        System.out.println("Number of digits in " + number + " = " + count);
        */
        System.out.println(sumOfDig(12345));
	}
	
	/////////  sum of dig  //////////////////

	//double num=12345;
	public static int sumOfDig(int num)
	{
	
	int sum = 0;
	{
	while (num > 0) {
	int digit = num % 10; // Extract the last digit
	sum = sum + digit; // Add the digit to sum
	num = num / 10; // Remove the last digit from number
	}
	return sum;
	
	}
	}
}
/* sum of didgit
public static int calculateSumOfDigits(int number) {
int sum = 0;
while (number > 0) {
int digit = number % 10; // Extract the last digit
sum = sum + digit; // Add the digit to sum
number = number / 10; // Remove the last digit from number
}
return sum;
*/