package servlet.mondai19;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class ReadUsers
 */
@WebServlet("/ReadProduct")
public class ReadProduct extends ServletBase {

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public ReadProduct() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGetPerform(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		request.setAttribute("productList", pd.getData());
		//JSPにフォワード
		RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/view/mondai19/index.jsp");
		rd.forward(request, response);
	}

	protected void doPostPerform(HttpServletRequest req, HttpServletResponse res)
			throws ServletException, IOException {
	}
}
