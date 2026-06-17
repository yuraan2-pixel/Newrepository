/**
 * 
 */
package main;

import java.util.Scanner;

import function.mondai07.Mondai07func;

/**
 * @author issadmin
 *
 */
public class Mondai07 {
	
	// 入力用素数
	private static final int CNT=3;
	
	/**
	 * @param args
	 */
	public static void main(String[] args) {

		String[] cds = new String[CNT];
		String[] names = new String[CNT];
		int[] prices = new int[CNT];

		try (Scanner stdin = new Scanner(System.in)) {
			for (int i = 0; i < CNT; i++) {

				// コード入力
				cds[i] = Mondai07func.inputCd(stdin);
				// 商品名入力
				names[i] = Mondai07func.inputName(stdin);
				// 単価入力
				prices[i] = Mondai07func.inputPrice(stdin);
			}
		}

		// すべて表示
		for (int i = 0; i < CNT; i++) {
			//結果表示
			System.out.println(cds[i] + "," + names[i] + "," + String.valueOf(prices[i]));
		}

	}
}
