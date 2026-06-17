/**
 * 
 */
package main;

import java.util.Scanner;

import function.Mondai03func;

/**
 * @author issadmin
 *
 */
public class Mondai03 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {

		int num;
		try (Scanner stdin = new Scanner(System.in)) {
			num = Mondai03func.input(stdin);

			System.out.println("入力した数字は「" + String.valueOf(num) + "」です。");
		}
	}
}
