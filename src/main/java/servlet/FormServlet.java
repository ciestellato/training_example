package servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class FormServlet
 */
@WebServlet("/FormServlet")
public class FormServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {
		// 文字化け防止のため必ず文字コードを指定する
		request.setCharacterEncoding("UTF-8");
		
		// 送信データの取得
		String name = request.getParameter("name");
		String email = request.getParameter("email");
		String gender = request.getParameter("gender");

		// 返信内容のデータ種類と文字コードを設定
		response.setContentType("text/html; charset=UTF-8");
		// 返信内容オブジェクトを取得
		// ブラウザの画面に書き込みをするオブジェクト
		PrintWriter out = response.getWriter();
		out.println(
				"氏名：" + name + 
				"<br>メールアドレス：" + email +
				"<br>性別：" + gender);
	}

}
