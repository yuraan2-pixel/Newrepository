package main;

import java.sql.Connection;
import java.sql.DriverManager;
import java.util.ArrayList;

import bean.mondai14.ProductBean;
import function.mondai14.Mondai14func;

public class Mondai14 {

	public static void main(String[] args) {

		try {
			Class.forName(Mondai14func.getProp("driver"));
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}

		try (Connection con = DriverManager.getConnection(Mondai14func.getProp("url"));) {
			ArrayList<ProductBean> pbs = Mondai14func.getData(con);

			// すべて表示
			for (ProductBean pb : pbs) {
				//結果表示
				System.out.println(pb.getCd() + "," + pb.getName() + "," + String.valueOf(pb.getPrice()));
			}

		} catch (Exception e) {
			System.out.println("エラー発生");
			e.printStackTrace();
		}
	}
}
