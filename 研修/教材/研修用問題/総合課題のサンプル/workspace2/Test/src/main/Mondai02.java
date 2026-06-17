/**
 * 
 */
package main;

import java.util.Scanner;

import function.Mondai02func;

/**
 * @author issadmin
 *
 */
public class Mondai02 {

	/**
	 * @param args　特になし
	 */
	public static void main(String[] args) {

		String name;
		try (Scanner stdin = new Scanner(System.in)) {
			name = Mondai02func.inputName(stdin);

			System.out.println("こんにちわ" + name + "さん。");
		}
	}
}
