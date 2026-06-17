/**
 * 
 */
package function;

import java.util.Scanner;

/**
 * @author issadmin
 *
 */
public class Mondai02func {

	/**
	 * 入力した名前を返却する
	 * @return String 名前
	 */
	public static String inputName(Scanner stdin) {

		String name = null;
		while (true) {
			System.out.print("あなたの名前は？：");

			try {
				name = stdin.nextLine();
				break;
			} catch (Exception e) {
				// scnnerクリアして入れ直し
				stdin.next();
			}
			System.out.println("入れ直して下さい。");
		}

		// 入力値を返却
		return name;
	}

}
