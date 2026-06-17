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
import function.mondai16.Mondai16func;

/**
 * @author issadmin
 *
 */
public class Mondai16 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {

		try {
			Class.forName(Mondai16func.getProp("driver"));
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

		try (Connection con = DriverManager.getConnection(Mondai16func.getProp("url"));) {
			// AutoCommitをオフ
			boolean auto = con.getAutoCommit();
			con.setAutoCommit(false);

			// 既存のデータを取得する
			TreeMap<String, ProductBean> pbs = Mondai16func.getData(con);

			try (Scanner stdin = new Scanner(System.in)) {
				while (true) {
					ProductBean pb = new ProductBean();

					// コード入力
					pb.setCd(Mondai16func.inputCd(stdin, pbs));
					if (pb.getCd() == null) {
						// 終了
						break;
					}

					// 商品名入力
					pb.setName(Mondai16func.inputName(stdin));
					// 単価入力
					pb.setPrice(Mondai16func.inputPrice(stdin));

					// データ登録
					if (pbs.get(pb.getCd()) != null) {
						// 既に登録されているコードならUPDATE
						Mondai16func.updData(con, pb);
					} else {
						// 登録されていないコードならINSERT
						Mondai16func.insData(con, pb);
					}
					pbs.put(pb.getCd(), pb);
				}
				// コミット
				con.commit();
				// AutoCommitを元の設定値に
				con.setAutoCommit(auto);
			}

			// すべて出力
			ProductBean pb;
			for (Entry<String, ProductBean> entry : pbs.entrySet()) {
				pb = entry.getValue();
				//結果表示
				System.out.println(pb.getCd() + "," + pb.getName() + "," + String.valueOf(pb.getPrice()));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
