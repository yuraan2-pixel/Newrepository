package servlet.mondai19;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class ShowBookDetail
 */
@WebServlet("/ShowEditProduct")
public class ShowEdit extends ServletBase {

	public ShowEdit() {
		super();
	}

	protected void doGetPerform(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		request.setAttribute("id", request.getParameter("id"));
		//JSPにフォワード
		RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/view/mondai19/edit.jsp");
		rd.forward(request, response);
	}

	protected void doPostPerform(HttpServletRequest req, HttpServletResponse res)
			throws ServletException, IOException {
	}
}
