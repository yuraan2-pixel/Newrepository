package dao.mondai19;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import bean.mondai19.ProductBean;

public class ProductDAO {
	private String URL = "jdbc:oracle:thin:system/pass@//localhost:1521/kintai";
	//	private String USER = "データベースユーザー名";
	//	private String PASS = "データベースパスワード";
	Connection con = null;

	public ProductDAO() {
		connect();
	}

	/*
	 * DB接続
	 * */
	public void connect() {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			con = DriverManager.getConnection(URL);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/*
	 * DB接続
	 * */
	public Connection getConnection() throws SQLException {
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
		} catch (Exception e) {
			e.printStackTrace();
		}
		return DriverManager.getConnection(URL);
	}

	/**
	 * 商品データを取得して返却する
	 * @param DBコネクション
	 * @return TreeMap(String,ProductBean) 商品情報
	 */
	public ArrayList<ProductBean> getData() {

		ArrayList<ProductBean> ret = new ArrayList< ProductBean>();
		//データが取得
		try (PreparedStatement sql = con.prepareStatement("SELECT CD, NAME, PRICE FROM PRODUCT ORDER BY CD");) {
			ResultSet rs = sql.executeQuery();
			//取得データのループ
			while (rs.next()) {
				ProductBean pb = new ProductBean(rs.getString("CD"), rs.getString("NAME"), rs.getString("PRICE"));
				// データセット
				ret.add( pb);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ret;
	}

	/**
	 * 商品データを登録する
	 * @param DBコネクション
	 */
	public void insData(ProductBean pb) {

		//データを登録
		try (PreparedStatement ps = con.prepareStatement("INSERT INTO PRODUCT (CD, NAME, PRICE) VALUES(?, ? ,?)");) {
			ps.setString(1, pb.getCd());
			ps.setString(2, pb.getName());
			ps.setString(3, pb.getPrice());

			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * 商品データを1件取得して返却する
	 * @param DBコネクション
	 * @param 商品コード
	 * @return ProductBean 商品情報
	 */
	public ProductBean getDatum(String cd) {

		ProductBean ret = new ProductBean();
		//データが取得
		try (PreparedStatement sql = con.prepareStatement("SELECT CD, NAME, PRICE FROM PRODUCT WHERE CD = ?");) {
			sql.setString(1, cd);
			ResultSet rs = sql.executeQuery();
			//取得データのループ
			while (rs.next()) {
				ret = new ProductBean(rs.getString("CD"), rs.getString("NAME"), rs.getString("PRICE"));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return ret;
	}

	/**
	 * 商品データを登録する
	 * @param con DBコネクション
	 * @param pb 商品情報
	 */
	public void updData(ProductBean pb) {

		//データを更新
		try (PreparedStatement ps = con.prepareStatement("UPDATE PRODUCT SET NAME = ?, PRICE = ? WHERE CD = ?");) {
			ps.setString(1, pb.getName());
			ps.setString(2, pb.getPrice());
			ps.setString(3, pb.getCd());

			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * 商品データを削除する
	 * @param con DBコネクション
	 * @param cd 商品コード
	 */
	public void delData(String cd) {

		//データを削除
		try (PreparedStatement ps = con.prepareStatement("DELETE FROM PRODUCT WHERE CD = ?");) {
			ps.setString(1, cd);

			ps.executeUpdate();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
