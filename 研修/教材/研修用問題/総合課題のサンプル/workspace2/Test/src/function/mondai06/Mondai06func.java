/**
 * 
 */
package function.mondai06;

import java.util.Scanner;

import etc.mondai06.Keisan;

/**
 * @author issadmin
 *
 */
public class Mondai06func {

	/**
	 * 選択した算術のクラスを返却する
	 * @return Kisan 算術クラス
	 */
	public static Keisan choice(Scanner stdin) {

		int num = 0;
		while (true) {
			System.out.println("算術を選択してください。");
			System.out.println("1:加算、2：減算、3：乗算、4：除算、5：終了");

			try {
				num = stdin.nextInt();
				if (num >= 1 && num <= 5) {
					// 入力OK
					break;
				}
				// 上記以外は入れ直し
			} catch (Exception e) {
				// scnnerクリアして入れ直し
				stdin.next();
			}
		}
		// scanner初期化
		stdin.nextLine();

		// 算術クラスを返却
		return retSanjutu(num);
	}

	/**
	 * 計算用の数値（整数）を入力する
	 * @return int 入力数値
	 */
	public static int input(Scanner stdin, String no) {
		int num = 0;
		while (true) {
			System.out.println(no + "つ目の数字を入力してください");
			try {

				num = stdin.nextInt();
				break;
			} catch (Exception e) {
				// scnnerクリア
				stdin.next();
			}
		}
		stdin.nextLine();
		return num;
	}

	/**
	 * 計算クラスを判断して返却する
	 * @return Keisan 算術クラス
	 */
	private static Keisan retSanjutu(int sanjutu) {

		Keisan cal;
		// 計算クラスの取得
		switch (sanjutu) {
		case 1:
			// 加算
			cal = new Kasan();
			break;
		case 2:
			// 減算
			cal = new Genzan();
			break;
		case 3:
			// 乗算
			cal = new Jouzan();
			break;
		case 4:
			// 除算
			cal = new Jozan();
			break;
		default:
			// 終了の場合
			cal = null;
		}

		return cal;
	}
}
