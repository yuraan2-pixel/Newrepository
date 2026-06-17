/**
 * 
 */
package function.mondai06;

import etc.mondai06.Keisan;

/**
 * @author issadmin
 *
 */
public class Genzan implements Keisan {

	/**
	 * 計算結果を文字列で返却
	 * @return String 計算結果
	 */
	public String calc(double num1, double num2) {
		return String.valueOf((int) num1 - (int) num2);
	}

	/**
	 * 計算式を返却
	 * @return String 計算式
	 */
	public String siki(double num1, double num2) {
		return "減算：" + (int) num1 + " - " + (int) num2 + " = " + calc(num1, num2);
	}
}
