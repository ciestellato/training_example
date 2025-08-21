package servlet;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.Human;

/**
 * Servlet implementation class ForwardServlet
 */
@WebServlet("/ForwardServlet")
public class ForwardServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request,
			HttpServletResponse response)
			throws ServletException, IOException {
		// リクエストスコープに保存するインスタンスの生成
		Human human = new Human("湊雄輔", 23);
		
		// リクエストスコープにインスタンスを保存 setAttribute("属性名", インスタンス)
		request.setAttribute("human", human);
		
		// フォワード
		RequestDispatcher dispatcher =
			request.getRequestDispatcher("WEB-INF/jsp/forward.jsp");
		dispatcher.forward(request, response);
	}

}
