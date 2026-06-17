package servlet.mondai19;

import java.io.IOException;
import java.sql.Connection;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import dao.mondai19.ProductDAO;

/**
 * 抽象クラス
 * 全サーブレットの基底クラス
 */
public abstract class ServletBase extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected static ProductDAO pd = null;

	/**
	 * Get処理 Get処理（画面表示処理など）を実行する。
	 * @param req リクエスト
	 * @param res レスポンス
	 * @throws ServletException 処理例外
	 * @throws IOException 入出力エラー
	 */
	protected void doGet(HttpServletRequest req, HttpServletResponse res)
			throws ServletException, IOException {
		doPerform(req, res, "get");
	}

	/**
	 * Post処理 Post（登録処理など）処理を実行する。
	 * @param req リクエスト
	 * @param res レスポンス
	 * @throws ServletException 処理例外
	 * @throws IOException 入出力例外
	 */
	protected void doPost(HttpServletRequest req, HttpServletResponse res)
			throws ServletException, IOException {
		doPerform(req, res, "post");
	}

	/**
	 * 主処理を実行する。
	 * @param req リクエスト
	 * @param res レスポンス
	 * @param method GetかPost
	 * @throws ServletException 処理例外
	 * @throws IOException 入出力例外
	 */
	private void doPerform(HttpServletRequest req, HttpServletResponse res, String method)
			throws ServletException, IOException {

		// 受け取る文字設定
		req.setCharacterEncoding("utf-8");
		// 送る文字設定(html文字;文字コード)
		res.setContentType("text/html;charset=utf-8");
		// AutoCommitかどうかをもつフラグ
		boolean autocommit = false;

		pd = new ProductDAO();
		// データベース接続
		try (Connection con = pd.getConnection();) {
			// AutoCommitかどうか
			autocommit = con.getAutoCommit();

			// AutoCommitをはずす
			con.setAutoCommit(false);

			try {

				if ("get".equals(method)) {
					// Get処理
					doGetPerform(req, res);
				} else {
					// Post処理
					doPostPerform(req, res);
				}

			} catch (ServletException e) {
				throw e;
			} finally {
				// ロールバック（正常の場合、コミットされているはず）
				con.rollback();
				// AutoCommitの状態を戻す
				con.setAutoCommit(autocommit);
			}
		} catch (ServletException se) {
			// 想定しているエラー
			se.printStackTrace();
			throw se;
		} catch (Exception e) {
			// その他エラー
			e.printStackTrace();
			// 処理でエラーが発生しました。
			throw new ServletException("", e);
		}
	}

	/**
	 * 抽象メソッド
	 *  主処理（画面表示処理など）
	 * @param req リクエスト
	 * @param res レスポンス
	 * @param con DBコネクション
	 * @throws ServletException 処理例外
	 * @throws IOException 入出力例外
	 */
	protected abstract void doGetPerform(HttpServletRequest req, HttpServletResponse res)
			throws ServletException, IOException;

	/**
	 * 抽象メソッド
	 *  主処理（登録処理など）
	 * @param req リクエスト
	 * @param res レスポンス
	 * @param con DBコネクション
	 * @throws ServletException 処理例外
	 * @throws IOException 入出力例外
	 */
	protected abstract void doPostPerform(HttpServletRequest req, HttpServletResponse res)
			throws ServletException, IOException;
}
