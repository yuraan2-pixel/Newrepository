/**
 * 
 */
package bean.mondai11;

/**
 * 商品情報Bean
 * @author issadmin
 *
 */
public class ProductBean {

	// 商品コード
	private String cd = null;
	// 商品名
	private String name = null;
	// 単価
	private int price = 0;

	// コンストラクタ
	public ProductBean() {
	}

	public ProductBean(String cd, String name, String price) {
		this.cd = cd;
		this.name = name;
		this.price = Integer.parseInt(price);
	}

	// 商品コード getter
	public String getCd() {
		return this.cd;
	}

	// 商品コードsetter
	public void setCd(String cd) {
		this.cd = cd;
	}

	// 商品名 getter
	public String getName() {
		return this.name;
	}

	// 商品名 setter
	public void setName(String name) {
		this.name = name;
	}

	// 単価 getter
	public int getPrice() {
		return this.price;
	}

	// 単価 setter
	public void setPrice(int price) {
		this.price = price;
	}
}
