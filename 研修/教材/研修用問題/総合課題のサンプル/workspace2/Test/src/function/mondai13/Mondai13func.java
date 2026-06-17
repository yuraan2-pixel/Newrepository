/**
 * 
 */
package function.mondai13;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/**
 * @author issadmin
 *
 */
public class Mondai13func {

	private static Map<String, String> map = null;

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
