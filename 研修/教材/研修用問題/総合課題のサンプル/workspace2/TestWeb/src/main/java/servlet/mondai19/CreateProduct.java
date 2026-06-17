package servlet.mondai19;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bean.mondai19.ProductBean;
import function.mondai19.Mondai19func;

/**
 * Servlet implementation class CreateBook
 */
@WebServlet("/CreateProduct")
public class CreateProduct extends ServletBase {

	public CreateProduct() {
		super();
	}

	protected void doGetPerform(HttpServletRequest req, HttpServletResponse res)
			throws ServletException, IOException {
	}

	protected void doPostPerform(HttpServletRequest req, HttpServletResponse res)
			throws ServletException, IOException {

		// 入力値取得
		ProductBean pb = new ProductBean(req.getParameter("cd"), req.getParameter("name"),
				req.getParameter("price"));

		// 既存データ取得
		ArrayList<ProductBean> pbs = pd.getData();

		// 入力チェック
		ArrayList<String> errMessage = Mondai19func.validate(pb, pbs);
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
			pd.insData(pb);
			res.sendRedirect("/testWeb/ReadProduct");
		}
	}
}
