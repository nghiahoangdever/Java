package lab2;

import java.util.Scanner;

public class Exercise {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int a, b;
		System.out.println("Nhập 2 số a, b:");
		a = scanner.nextInt();
		b = scanner.nextInt();

		if (a == 0 && b == 0) {
			System.out.println("Phương trình vô số nghiệm");
		} else if (a == 0 && b != 0) {
			System.out.println("Phương trình vô nghiệm");
		} else {
			int x = -b / a;
			System.out.println("x = " + x);
		}
		scanner.close();
	}
}
