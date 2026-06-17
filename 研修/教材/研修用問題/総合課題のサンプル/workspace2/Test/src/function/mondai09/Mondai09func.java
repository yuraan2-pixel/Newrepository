/**
 * 
 */
package function.mondai09;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

/**
 * @author issadmin
 *
 */
public class Mondai09func {

	/**
	 * 入力した商品コードを返却する
	 * @return String 商品コード
	 */
	public static String inputCd(Scanner stdin) {

		String cd = null;
		while (true) {
			System.out.print("商品コード（数値3桁）（9999で終了）：");

			try {
				cd = stdin.nextLine();
				// 数値3桁か
				if (cd.matches("^\\d{3}$")) {
					// 入力OK
					break;
				} else if ("9999".equals(cd)) {
					// 終了
					System.out.println("入力終了");
					cd = null;
					break;
				} else {
					System.out.println("入れ直して下さい。");
				}
				// 上記以外は入れ直し
			} catch (Exception e) {
				// scnnerクリアして入れ直し
				stdin.next();
			}
		}

		// 入力値を返却
		return cd;
	}

	/**
	 * 入力した商品名を返却する
	 * @return String 商品名
	 */
	public static String inputName(Scanner stdin) {

		String name = null;
		while (true) {
			System.out.print("商品名（全角10文字以内）：");

			try {
				name = stdin.nextLine();
				// 全角10文字以内か
				if (name.matches("^[^\\x01-\\x7E]{1,10}$")) {
					// 入力OK
					break;
				} else {
					System.out.println("入れ直して下さい。");
				}
				// 上記以外は入れ直し
			} catch (Exception e) {
				// scnnerクリアして入れ直し
				stdin.next();
			}
		}

		// 入力値を返却
		return name;
	}

	/**
	 * 単価を入力する
	 * @return int 単価
	 */
	public static int inputPrice(Scanner stdin) {
		int price = 0;
		while (true) {
			System.out.print("単価（1,000,000未満）：");
			try {

				price = stdin.nextInt();
				if (price > 0 && price < 1000000) {
					break;
				} else {
					System.out.println("入れ直して下さい。");
				}
			} catch (Exception e) {
				// scnnerクリア
				stdin.next();
				System.out.println("入れ直して下さい。");
			}
		}
		stdin.nextLine();
		return price;
	}

	/**
	 * ファイル出力を行う
	 * @param contents 出力文字
	 */
	public static void write(String contents) {

		// 上書きモードで開く
		try (BufferedWriter writer = new BufferedWriter(
				new FileWriter("output\\output.txt", StandardCharsets.UTF_8, false))) {
			// 書き込み
			writer.write(contents);
			// 改行
			writer.newLine();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

}
