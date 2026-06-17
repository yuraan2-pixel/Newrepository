/**
 * 
 */
package function.mondai17;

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
public class Mondai17func {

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
			System.out.print("削除対象の商品コード（数値3桁）（9999で終了）：");

			try {
				cd = stdin.nextLine();
				// 数値3桁か
				if (cd.matches("^\\d{3}$")) {
					// 入力OK
					if (pbs.get(cd) == null) {
						System.out.println("存在しない商品コードです。");
					} else {
						// 削除確定
						break;
					}
				} else if ("9999".equals(cd)) {
					// 終了
					System.out.println("入力終了");
					cd = null;
					break;
				}

				// 上記以外は入れ直し
				System.out.println("入れ直して下さい。");
			} catch (Exception e) {
				// scnnerクリアして入れ直し
				stdin.next();
			}
		}

		// 入力値を返却
		return cd;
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
	 * 商品データを削除する
	 * @param con DBコネクション
	 * @param cd 商品コード
	 */
	public static void delData(Connection con, String cd) {

		//データを削除
		try (PreparedStatement ps = con.prepareStatement("DELETE FROM PRODUCT WHERE CD = ?");) {
			ps.setString(1, cd);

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
