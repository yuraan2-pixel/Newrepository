/**
 * 
 */
package main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import bean.mondai08.ProductBean;
import function.mondai08.Mondai08func;

/**
 * @author issadmin
 *
 */
public class Mondai08 {

	/**
	 * @param args
	 */
	public static void main(String[] args) {

		List<ProductBean> pds = new ArrayList<ProductBean>();
		try (Scanner stdin = new Scanner(System.in)) {
			while (true) {
				ProductBean pd = new ProductBean();

				// コード入力
				pd.setCd(Mondai08func.inputCd(stdin));
				if (pd.getCd() == null) {
					// 終了
					break;
				}
				// 商品名入力
				pd.setName(Mondai08func.inputName(stdin));
				// 単価入力
				pd.setPrice(Mondai08func.inputPrice(stdin));

				pds.add(pd);
			}
		}

		// すべて表示
		for (ProductBean pd : pds) {
			//結果表示
			System.out.println(pd.getCd() + "," + pd.getName() + "," + String.valueOf(pd.getPrice()));
		}
	}
}
