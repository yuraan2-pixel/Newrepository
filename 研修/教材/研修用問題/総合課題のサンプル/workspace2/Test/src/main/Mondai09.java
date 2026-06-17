/**
 * 
 */
package main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import bean.mondai09.ProductBean;
import function.mondai09.Mondai09func;

/**
 * @author issadmin
 *
 */
public class Mondai09 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {

		List<ProductBean> pds = new ArrayList<ProductBean>();
		try (Scanner stdin = new Scanner(System.in)) {
			while (true) {
				ProductBean pd = new ProductBean();

				// コード入力
				pd.setCd(Mondai09func.inputCd(stdin));
				if (pd.getCd() == null) {
					// 終了
					break;
				}
				// 商品名入力
				pd.setName(Mondai09func.inputName(stdin));
				// 単価入力
				pd.setPrice(Mondai09func.inputPrice(stdin));

				pds.add(pd);
			}
		}

		// すべて出力
		for (ProductBean pd : pds) {
			//結果表示
			Mondai09func.write(pd.getCd() + "," + pd.getName() + "," + String.valueOf(pd.getPrice()));
		}
		// 処理終了
		System.out.println("ファイルに出力しました。");
	}
}
