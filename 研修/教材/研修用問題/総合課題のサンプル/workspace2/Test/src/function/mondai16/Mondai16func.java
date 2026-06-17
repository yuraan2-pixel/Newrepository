/**
 * 
 */
package function.mondai16;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

import bean.mondai15.ProductBean;

/**
 * @author issadmin
 *
 */
public class Mondai16func {

	private static Map<String, String> map = null;

	/**
	 * 入力した商品コードを返却する
	 * @param stdin 標準入力
	 * @param pbs 商品情報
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
					}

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
	 * 商品データを取得して返却する
	 * @param DBコネクション
	 * @return TreeMap(String,ProductBean) 商品情報
	 */
	public static TreeMap<String, ProductBean> getData(Connection con) {

		TreeMap<String, ProductBean> ret = new TreeMap<String, ProductBean>();
		//データが取得
		try (PreparedStatement sql = con.prepareStatement("SELECT CD, NAME, PRICE FROM PRODUCT ORDER BY CD");) {
			ResultSet rs = sql.executeQuery();
			//取得データのループ
			while (rs.next()) {
				ProductBean pb = new ProductBean(rs.getString("CD"), rs.getString("NAME"), rs.getString("PRICE"));
				// データセット
				ret.put(rs.getString("CD"), pb);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ret;
	}

	/**
	 * 商品データを登録する
	 * @param con DBコネクション
	 * @param pb 商品情報
	 */
	public static void insData(Connection con, ProductBean pb) {

		//データを登録
		try (PreparedStatement ps = con.prepareStatement("INSERT INTO PRODUCT (CD, NAME, PRICE) VALUES(?, ? ,?)");) {
			ps.setString(1, pb.getCd());
			ps.setString(2, pb.getName());
			ps.setInt(3, pb.getPrice());

			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * 商品データを登録する
	 * @param con DBコネクション
	 * @param pb 商品情報
	 */
	public static void updData(Connection con, ProductBean pb) {

		//データを更新
		try (PreparedStatement ps = con.prepareStatement("UPDATE PRODUCT SET NAME = ?, PRICE = ? WHERE CD = ?");) {
			ps.setString(1, pb.getName());
			ps.setInt(2, pb.getPrice());
			ps.setString(3, pb.getCd());

			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * プロパティファイルを読み込み設定値を返却する
	 * @param key 設定キー
	 * @return String 値
	 */
	public static String getProp(String key) {

		// まだ読み込んでいない場合
		if (map == null) {

			try (BufferedReader br = new BufferedReader(
					new InputStreamReader(new FileInputStream("input\\db.txt"), StandardCharsets.UTF_8))) {
				String line;
				String[] wk;
				map = new HashMap<String, String>();

				// すべて読み込んでコード部分のみを取得する
				while ((line = br.readLine()) != null) {
					// 「=」でsplit
					wk = line.split("=");
					// 1行取得
					map.put(wk[0].trim(), wk[1].trim());
				}
			} catch (IOException e) {
				// 上記以外はエラー
				e.printStackTrace();
			}
		}

		// 値を返却
		return map.get(key);
	}
}
