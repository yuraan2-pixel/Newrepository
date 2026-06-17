/**
 * 
 */
package main;

import java.util.Scanner;

import function.Mondai05func;

/**
 * @author issadmin
 *
 */
public class Mondai05 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {

		double num1;
		double num2 = 0;
		try (Scanner stdin = new Scanner(System.in)) {
			num1 = Mondai05func.input(stdin, "１");
			num2 = Mondai05func.input(stdin, "２");

			System.out.println("加算：" + conv(num1) + " + " + conv(num2) + " = " + conv(num1 + num2));
			System.out.println("減算：" + conv(num1) + " - " + conv(num2) + " = " + conv(num1 - num2));
			System.out.println("乗算：" + conv(num1) + " * " + conv(num2) + " = " + conv(num1 * num2));
			System.out.println("除算：" + conv(num1) + " / " + conv(num2) + " = " + conv2(num1 / num2, 3));
			System.out.println("剰余：" + conv(num1) + " % " + conv(num2) + " = " + conv(num1 % num2));
		}
	}

	// 整数にした結果を文字列にして返却
	private static String conv(double num) {
		return String.valueOf((int) num);
	}

	// 少数以下を指定桁までにした文字列を返却
	private static String conv2(double num, int jou) {

		long wk = (long) Math.pow(10, jou);
		return String.valueOf(Math.floor(num * wk) / wk);
	}
}
