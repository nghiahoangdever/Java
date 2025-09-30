package lab2;

import java.util.Scanner;

public class ex2 {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		double a, b, c, delta, x;
		System.out.println("Nhập 3 số a, b, c:");
		a = scanner.nextDouble();
		b = scanner.nextDouble();
		c = scanner.nextDouble();

		if (a == 0) {
			if (b == 0 && c == 0) {
				System.out.println("Phương trình vô số nghiệm");
			} else if (b == 0 && c != 0) {
				System.out.println("Phương trình vô nghiệm");
			} else {
				x = -c / b;
				System.out.println("x = " + x);
			}
			scanner.close();
		}

		else {
			delta = b * b - 4 * a * c;
			if (delta < 0) {
				System.out.println("Phương trình vô nghiệm");
			} else if (delta == 0) {
				x = -b / (2 * a);
				System.out.println("Phương trình có nghiệm kép " + x);
			} else {
				double x1 = (-b + Math.sqrt(delta)) / (2 * a);
				double x2 = (-b - Math.sqrt(delta)) / (2 * a);
				System.out.println("Phương trình có 2 nghiệm riêng biệt");
				System.out.println("x1 = " + x1);
				System.out.println("x2 = " + x2);
			}
			scanner.close();
		}
	}
}
