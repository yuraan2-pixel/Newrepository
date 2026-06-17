package servlet.mondai19;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/DeleteProduct")
public class DeleteProduct extends ServletBase {

	public DeleteProduct() {
		super();
	}

	protected void doGetPerform(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// 削除
		pd.delData(request.getParameter("cd"));

		response.sendRedirect("/testWeb/ReadProduct");
	}

	protected void doPostPerform(HttpServletRequest req, HttpServletResponse res)
			throws ServletException, IOException {
	}
}
