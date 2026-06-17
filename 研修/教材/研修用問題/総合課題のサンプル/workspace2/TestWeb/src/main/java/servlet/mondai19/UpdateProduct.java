package servlet.mondai19;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bean.mondai19.ProductBean;
import function.mondai19.Mondai19func;

/**
 * Servlet implementation class UpdateBook
 */
@WebServlet("/UpdateProduct")
public class UpdateProduct extends ServletBase {

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public UpdateProduct() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPostPerform(HttpServletRequest req, HttpServletResponse res)
			throws ServletException, IOException {

		// 入力値取得
		ProductBean pb = new ProductBean(req.getParameter("cd"), req.getParameter("name"),
				req.getParameter("price"));

		// 入力チェック
		ArrayList<String> errMessage = Mondai19func.validate(pb);
		if (errMessage.size() != 0) {
			PrintWriter out = res.getWriter();
			out.println("<html>");
			out.println("<head>");
			out.println("<title>エラー</title>");
			for (String errw : errMessage) {
				out.println(errw);
				out.println("<br>");
			}
			out.println("</body>");
			out.println("</html>");
		} else {
			// 更新
			pd.updData(pb);
			res.sendRedirect("/testWeb/ReadProduct");
		}
	}

	protected void doGetPerform(HttpServletRequest req, HttpServletResponse res)
			throws ServletException, IOException {
	}
}
