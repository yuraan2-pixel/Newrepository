/**
 * 
 */
package function;

import java.util.Scanner;

/**
 * @author issadmin
 *
 */
public class Mondai03func {

	/**
	 * @return int 入力値
	 */
	public static int input(Scanner stdin) {
		int num = 0;
		while (true) {
			System.out.print("整数を入力してください（-100超、100未満）：");
			try {

				num = stdin.nextInt();
				if (num > -100 && num < 100) {
					break;
				}
			} catch (Exception e) {
				// scnnerクリア
				stdin.next();
			}
			System.out.println("入れ直して下さい。");
		}
		stdin.nextLine();
		return num;
	}
}
