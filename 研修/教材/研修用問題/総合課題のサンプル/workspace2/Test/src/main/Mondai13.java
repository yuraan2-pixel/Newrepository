package main;

import java.sql.Connection;
import java.sql.DriverManager;

import function.mondai13.Mondai13func;

public class Mondai13 {

	public static void main(String[] args) {
		// TODO 自動生成されたメソッド・スタブ

		try {
			Class.forName(Mondai13func.getProp("driver"));
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

		Connection con = null;

		try {
			con = DriverManager.getConnection(Mondai13func.getProp("url"));
			System.out.println("成功");
			con.close();

		} catch (Exception e) {
			System.out.println("エラー発生");
			e.printStackTrace();
		}

	}

}
