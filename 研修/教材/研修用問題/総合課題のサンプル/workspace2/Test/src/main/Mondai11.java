/**
 * 
 */
package main;

import java.util.Map.Entry;
import java.util.Scanner;
import java.util.TreeMap;

import bean.mondai11.ProductBean;
import function.mondai11.Mondai11func;

/**
 * @author issadmin
 *
 */
public class Mondai11 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {

		// 既存のファイルがあればコードのリストを取得する
		TreeMap<String, ProductBean> pbs = Mondai11func.getFile();
		String cd;
		try (Scanner stdin = new Scanner(System.in)) {
			while (true) {
				ProductBean pb = new ProductBean();

				// コード入力
				cd = Mondai11func.inputCd(stdin, pbs);
				if (cd == null) {
					// 終了
					break;
				}
				// コード
				pb.setCd(cd);
				// 商品名入力
				pb.setName(Mondai11func.inputName(stdin));
				// 単価入力
				pb.setPrice(Mondai11func.inputPrice(stdin));
				// 1行追加
				pbs.put(cd, pb);
			}
		}

		// 初期化
		Mondai11func.write();
		// すべて出力
		ProductBean pb;
		for (Entry<String, ProductBean> entry : pbs.entrySet()) {
			pb = entry.getValue();
			//結果表示
			Mondai11func.write(pb.getCd() + "," + pb.getName() + "," + String.valueOf(pb.getPrice()));
		}
		// 処理終了
		System.out.println("ファイルに出力しました。");
	}
}
