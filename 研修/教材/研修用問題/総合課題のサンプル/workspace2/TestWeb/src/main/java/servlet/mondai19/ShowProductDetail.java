package servlet.mondai19;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import bean.mondai19.ProductBean;

/**
 * Servlet implementation class ShowBookDetail
 */
@WebServlet("/ShowProductDetail")
public class ShowProductDetail extends ServletBase {

	public ShowProductDetail() {
		super();
	}

	protected void doGetPerform(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		List<ProductBean> pbs = new ArrayList<ProductBean>();
		pbs.add(pd.getDatum(request.getParameter("cd")));
		request.setAttribute("productList", pbs);

		//JSPにフォワード
		RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/view/mondai19/productDetail.jsp");
		rd.forward(request, response);
	}

	protected void doPostPerform(HttpServletRequest req, HttpServletResponse res)
			throws ServletException, IOException {
	}
}
