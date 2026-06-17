/**
 * 
 */
package main;

import java.util.Scanner;

import etc.mondai06.Keisan;
import function.mondai06.Mondai06func;

/**
 * @author issadmin
 *
 */
public class Mondai06 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {

		try (Scanner stdin = new Scanner(System.in)) {
			while (true) {
				
				// 算術選択
				Keisan cal = Mondai06func.choice(stdin);
				if(cal==null) {
					// 終了を選択
					break;
				}
				
				// 二つの数値を入力
				double num1 = Mondai06func.input(stdin, "一");
				double num2 = Mondai06func.input(stdin, "二");

				// 結果表示
				System.out.println(cal.siki(num1, num2));
			}
		}
		System.out.println("終了");
	}
}
