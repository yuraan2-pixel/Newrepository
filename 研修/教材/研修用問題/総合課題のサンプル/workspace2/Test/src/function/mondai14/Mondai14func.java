/**
 * 
 */
package function.mondai14;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import bean.mondai14.ProductBean;

/**
 * @author issadmin
 *
 */
public class Mondai14func {

	private static Map<String, String> map = null;
	/**
	 * 商品データを取得して返却する
	 * @param DBコネクション
	 * @return ArrayList(ProductBean) 商品情報
	 */
	public static ArrayList<ProductBean> getData(Connection con) {

		ArrayList<ProductBean> ret = new ArrayList<ProductBean>();
		//データが既に登録されているかをチェック
		try (PreparedStatement sql = con.prepareStatement("SELECT CD, NAME, PRICE FROM PRODUCT ORDER By CD");) {
			ResultSet rs = sql.executeQuery();
			//取得データのループ
			while (rs.next()) {
				// データセット
				ProductBean pb = new ProductBean(rs.getString("CD"), rs.getString("NAME"), rs.getString("PRICE"));
				ret.add(pb);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ret;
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
