package servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class HelloServlet
 */
@WebServlet("/HelloServlet")
public class HelloServlet extends HttpServlet {
	// eclipse用の自動挿入される管理番号。削除しても影響はない。
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {
		// 計算
		int x = 10;
		int y = 3;
		int answer = x * y;
		
		// 返信内容のデータ種類と文字コードを設定
		response.setContentType("text/html; charset=UTF-8");
		// 返信内容オブジェクトを取得
		// ブラウザの画面に書き込みをするオブジェクト
		PrintWriter out = response.getWriter();
		out.println("<h2>Hello</h2><h2>サーブレットだよ</h2>" + answer);
	}

}
