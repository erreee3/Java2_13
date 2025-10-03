public class Calculator {
	void squareNumber(double decimal) {
		double answer = decimal * decimal;
		System.out.println(answer);
	}

	void factorial(int number) {
		int answer = 1;
		while (number != 1) {
			answer *= number;
			number--;
		}

		System.out.println(answer);
	}

	void add (double decimalAdd1, double decimalAdd2) {
		double answer = decimalAdd1 + decimalAdd2;
		System.out.println(answer);
	}
	
	void sub (double decimalSub1, double decimalSub2) {
		double answer = decimalSub1 - decimalSub2;
		System.out.println(answer);
	}
	
	void mul (double decimalMul1, double decimalMul2) {
		double answer = decimalMul1 * decimalMul2;
		System.out.println(answer);
	}
	
	void div ( double decimalDiv1, double decimalDiv2) {
		double answer = decimalDiv1 / decimalDiv2;
		System.out.println(answer);
	}
}