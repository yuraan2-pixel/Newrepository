/**
 * 
 */
package function.mondai19;

import java.util.ArrayList;

import bean.mondai19.ProductBean;

/**
 * @author issadmin
 *
 */
public class Mondai19func {

	/**
	 * 商品コード入力チェック
	 * @param pb 入力情報
	 * @param pbs 商品情報
	 * @return ArrayList(String) エラーメッセージ
	 */
	public static ArrayList<String> validate(ProductBean pb, ArrayList<ProductBean> pbs) {
		ArrayList<String> msg = new ArrayList<String>();
		String wk = chkCd(pb.getCd(), pbs);
		if (wk != null) {
			msg.add(wk);
		}
		wk = chkName(pb.getName());
		if (wk != null) {
			msg.add(wk);
		}
		wk = chkPrice(pb.getPrice());
		if (wk != null) {
			msg.add(wk);
		}

		return msg;
	}

	/**
	 * 商品コード入力チェック（更新用）
	 * @param pb 入力情報
	 * @return ArrayList(String) エラーメッセージ
	 */
	public static ArrayList<String> validate(ProductBean pb) {
		ArrayList<String> msg = new ArrayList<String>();
		String wk = chkName(pb.getName());
		if (wk != null) {
			msg.add(wk);
		}
		wk = chkPrice(pb.getPrice());
		if (wk != null) {
			msg.add(wk);
		}

		return msg;
	}

	/**
	 * 商品コード入力チェック
	 * @param cd 商品コード
	 * @param pbs 商品情報
	 * @return String エラーメッセージ
	 */
	private static String chkCd(String cd, ArrayList<ProductBean> pbs) {

		String msg = null;
		// 数値3桁か
		if (cd.matches("^\\d{3}$")) {
			// 入力OK
			if (pbs.stream().anyMatch(p -> p.getCd().equals(cd))) {
				msg = "その商品コードは既に登録されています。";
			}
		} else {
			msg = "商品コードは3桁の数字で入力してください。";
		}

		return msg;
	}

	/**
	 * 商品名入力チェック
	 * @param name 商品名
	 * @return String エラーメッセージ
	 */
	private static String chkName(String name) {

		String msg = null;
		// 全角10文字以内か
		if (!name.matches("^[^\\x01-\\x7E]{1,10}$")) {
			msg = "商品名は全角10文字以内で入力してください。";
		}

		return msg;
	}

	/**
	 * 単価入力チェック
	 * @param price 単価
	 * @return String エラーメッセージ
	 */
	private static String chkPrice(String price) {
		String msg = null;
		// 全角10文字以内か
		if (!price.matches("^[0-9]+$")) {
			msg = "価格は数値で入力してください。";
		} else {
			if (Integer.parseInt(price) >= 1000000) {
				msg = "価格は1以上100万未満で入力してください。";
			}
		}

		return msg;
	}
}
