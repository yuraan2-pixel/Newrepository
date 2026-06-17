/**
 * 
 */
package main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import bean.mondai10.ProductBean;
import function.mondai10.Mondai10func;

/**
 * @author issadmin
 *
 */
public class Mondai10 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		
		// 既存のファイルがあればコードのリストを取得する
		ArrayList<String> cds=Mondai10func.getFile();
		
		List<ProductBean> pds = new ArrayList<ProductBean>();
		try (Scanner stdin = new Scanner(System.in)) {
			while (true) {
				ProductBean pd = new ProductBean();

				// コード入力
				pd.setCd(Mondai10func.inputCd(stdin,cds));
				if (pd.getCd() == null) {
					// 終了
					break;
				}
				// コードリストにも足しておく
				cds.add(pd.getCd());
				// 商品名入力
				pd.setName(Mondai10func.inputName(stdin));
				// 単価入力
				pd.setPrice(Mondai10func.inputPrice(stdin));

				pds.add(pd);
			}
		}

		// すべて出力
		for (ProductBean pd : pds) {
			//結果表示
			Mondai10func.write(pd.getCd() + "," + pd.getName() + "," + String.valueOf(pd.getPrice()));
		}
		// 処理終了
		System.out.println("ファイルに出力しました。");
	}
}
