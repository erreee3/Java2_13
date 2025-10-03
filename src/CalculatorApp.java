import java.util.Scanner;

public class CalculatorApp {
	public static void main(String[] args) {
		Calculator calc = new Calculator();
		Scanner scanner = new Scanner(System.in);

		System.out.println("----------------------");
		System.out.println("-電卓アプリケーション-");
		System.out.println("----------------------");

		System.out.println("\n 実行する計算を 1 つ選んで数字で答えてください。");
		System.out.println("1: 足し算");
		System.out.println("2: 引き算");
		System.out.println("3: 掛け算");
		System.out.println("4: 割り算");
		System.out.println("5: 平方数を決める");
		System.out.println("6: 階乗");

		int input = 1;
		if (input == 1) {
			System.out.println("数字をひとつ入力してください");
			double argument = scanner.nextDouble();
			calc.squareNumber(argument);
		} else {
			System.out.println("正の整数をひとつ入力してください");
			int argument2 = scanner.nextInt();
			calc.factorial(argument2);
		}

		System.out.println("1 つ目の数字を入力してください");
		double argument1 = scanner.nextDouble();
		System.out.println("2 つ目の数字を入力してください");
		double argument2 = scanner.nextDouble();
		calc.add(argument1, argument2);
		
		System.out.println("1 つ目の数字を入力してください"); 
		double argument3 = scanner.nextDouble();  
		System.out.println("2 つ目の数字を入力してください");  
		double argument4 = scanner.nextDouble();  
		calc.sub(argument3, argument4); 

		 

		System.out.println("1 つ目の数字を入力してください");  
		double argument5 = scanner.nextDouble();  
		System.out.println("2 つ目の数字を入力してください");  
		double argument6 = scanner.nextDouble();  
		calc.mul(argument5, argument6); 

		 

		      System.out.println("1 つ目の数字を入力してください"); 
		double argument7 = scanner.nextDouble();  
		System.out.println("2 つ目の数字を入力してください");  
		double argument8 = scanner.nextDouble();  
		calc.div(argument7, argument8); 

		scanner.close();
	}
}