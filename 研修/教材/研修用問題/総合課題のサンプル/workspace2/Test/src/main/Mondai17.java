/**
 * 
 */
package main;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.TreeMap;

import bean.mondai15.ProductBean;
import function.mondai17.Mondai17func;

/**
 * @author issadmin
 *
 */
public class Mondai17 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {

		try {
			Class.forName(Mondai17func.getProp("driver"));
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

		try (Connection con = DriverManager.getConnection(Mondai17func.getProp("url"));) {
			// AutoCommitをオフ
			boolean auto = con.getAutoCommit();
			con.setAutoCommit(false);

			// 既存のデータを取得する
			TreeMap<String, ProductBean> pbs = Mondai17func.getData(con);

			// すべて出力
			allOut(pbs);

			try (Scanner stdin = new Scanner(System.in)) {
				String cd;
				while (true) {
					// コード入力
					cd = Mondai17func.inputCd(stdin, pbs);
					if (cd == null) {
						// 終了
						break;
					}

					// データ削除
					Mondai17func.delData(con, cd);
					pbs.remove(cd);
				}
				// コミット
				con.commit();
				// AutoCommitを元の設定値に
				con.setAutoCommit(auto);
			}

			// すべて出力
			allOut(pbs);
			System.out.println("削除終了");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * 商品情報をすべて表示する
	 * @param pbs 商品情報
	 */
	private static void allOut(TreeMap<String, ProductBean> pbs) {
		// すべて出力
		ProductBean pb;
		for (Entry<String, ProductBean> entry : pbs.entrySet()) {
			pb = entry.getValue();
			//結果表示
			System.out.println(pb.getCd() + "," + pb.getName() + "," + String.valueOf(pb.getPrice()));
		}
	}
}
