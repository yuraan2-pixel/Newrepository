/**
 * 
 */
package main;

import java.util.Scanner;

import function.Mondai04func;

/**
 * @author issadmin
 *
 */
public class Mondai04 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {

		int num1, num2;
		try (Scanner stdin = new Scanner(System.in)) {
			num1 = Mondai04func.input(stdin, "１");
			num2 = Mondai04func.input(stdin, "２");
			System.out.println(conv(num1) + " + " + conv(num2) + " = " + conv(num1 + num2) + "です。");
		}
	}

	// 整数にした結果を文字列にして返却
	private static String conv(double num) {
		return String.valueOf((int) num);
	}
}
