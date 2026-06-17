package main;

import java.sql.Connection;
import java.sql.DriverManager;

public class Mondai12 {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ

		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

		Connection con = null;

		try {
			con = DriverManager.getConnection("jdbc:oracle:thin:system/pass@//localhost:1521/kintai");
			System.out.println("成功");
			con.close();

		} catch (Exception e) {
			System.out.println("エラー発生");
			e.printStackTrace();
		}

	}

}
