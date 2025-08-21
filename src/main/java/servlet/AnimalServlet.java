package servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class AnimalServlet
 */
@WebServlet("/AnimalServlet")
public class AnimalServlet extends HttpServlet {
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
		String area = request.getParameter("area");
		String weight = request.getParameter("weight");
		
		// 返信内容のデータ種類と文字コードを設定
		response.setContentType("text/html; charset=UTF-8");
		// 返信内容オブジェクトを取得
		// ブラウザの画面に書き込みをするオブジェクト
		PrintWriter out = response.getWriter();
		out.println("なまえ：" + name + "<br>");
		out.println("すんでるところ：" + area + "<br>");
		out.println("おもさ：" + weight);

	}

}
