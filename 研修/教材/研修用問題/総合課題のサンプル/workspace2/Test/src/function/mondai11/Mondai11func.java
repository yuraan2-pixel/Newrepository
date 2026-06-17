/**
 * 
 */
package function.mondai11;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;
import java.util.TreeMap;

import bean.mondai11.ProductBean;

/**
 * @author issadmin
 *
 */
public class Mondai11func {

	/**
	 * 入力した商品コードを返却する
	 * @param stdin 標準入力
	 * @param cds 商品コードリスト
	 * @return String 商品コード
	 */
	public static String inputCd(Scanner stdin, TreeMap<String, ProductBean> pbs) {

		String cd = null;
		while (true) {
			System.out.print("商品コード（数値3桁）（9999で終了）：");

			try {
				cd = stdin.nextLine();
				// 数値3桁か
				if (cd.matches("^\\d{3}$")) {
					// 入力OK
					if (pbs.get(cd) != null) {
						System.out.println("既に登録されています。上書きします。");
						break;
					} else {
						// コードも被っていない
						break;
					}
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
	 * ファイルを空にする
	 * @param なし
	 */
	public static void write() {

		// 上書きモードで開く
		try (BufferedWriter writer = new BufferedWriter(
				new FileWriter("output\\output.txt", StandardCharsets.UTF_8, false))) {
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	/**
	 * ファイル出力を行う
	 * @param contents 出力文字
	 */
	public static void write(String contents) {

		// 追記モードで開く
		try (BufferedWriter writer = new BufferedWriter(
				new FileWriter("output\\output.txt", StandardCharsets.UTF_8, true))) {
			// 書き込み
			writer.write(contents);
			// 改行
			writer.newLine();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	/**
	 * ファイルを読み込みコードのリストを返却
	 * @return TreeMap(String,ProductBean) ファイル内容
	 */
	public static TreeMap<String, ProductBean> getFile() {
		// コードリスト
		TreeMap<String, ProductBean> ret = new TreeMap<String, ProductBean>();

		try (BufferedReader br = new BufferedReader(
				new InputStreamReader(new FileInputStream("output\\output.txt"), StandardCharsets.UTF_8))) {
			String line;
			String[] wk;

			// すべて読み込んでコード部分のみを取得する
			while ((line = br.readLine()) != null) {
				// CSVのためsplit
				wk = line.split(",");
				// 1行取得
				ProductBean pb = new ProductBean(wk[0], wk[1], wk[2]);
				// TreeMapに保存
				ret.put(wk[0], pb);
			}
		} catch (FileNotFoundException e) {
			// ファイルがない場合をエラーとしない
		} catch (IOException e) {
			// 上記以外はエラー
			e.printStackTrace();
		}
		return ret;
	}
}
