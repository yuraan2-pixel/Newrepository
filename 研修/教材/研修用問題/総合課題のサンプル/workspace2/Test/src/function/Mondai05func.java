/**
 * 
 */
package function;

import java.util.Scanner;

/**
 * @author issadmin
 *
 */
public class Mondai05func {

	/**
	 * @return int 入力値
	 */
	public static int input(Scanner stdin, String no) {
		int num = 0;
		while (true) {
			if ("２".equals(no)) {
				System.out.print(no + "つ目の整数を入力してください（0以外、-100超、100未満）：");
			} else {
				System.out.print(no + "つ目の整数を入力してください（-100超、100未満）：");
			}
			try {

				num = stdin.nextInt();
				if (num > -100 && num < 100) {
					if (!("２".equals(no) && num == 0)) {
						break;
					}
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
