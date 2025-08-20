package servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class SampleServlet
 */
@WebServlet("/SampleServlet")
public class SampleServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String html = """
<!DOCTYPE html>
<html lang="ja">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>文字の色</title>
    <style>
        h1 {
            color: rgba(196, 21, 21, 0.586);
        }

        h2 {
            color: rgb(44, 116, 44);
        }

        h3 {
            color: rgb(31, 91, 221);
        }

        p {
            color: black;
        }
    </style>
</head>

<body>
    <h1>見出しはh1で、色はredです。</h1>
    <h2>見出しはh2で、色はgreenです。</h2>
    <h3>見出しはh3で、色はblueです。</h3>

    <p>
        スタイルシートでは、タグに属性を設定することが可能です。<br>
        この例では、<br>
        見出しh1は、color:red;に指定しています。<br>
        見出しh2は、color:green;に指定しています。<br>
        見出しh3は、color:blue;に指定しています。<br>
        段落pは、color:black;に指定しています。<br>
    </p>

</body>

</html>
				""";
		// 返信内容のデータ種類と文字コードを設定
		response.setContentType("text/html; charset=UTF-8");
		// 返信内容オブジェクトを取得
		// ブラウザの画面に書き込みをするオブジェクト
		PrintWriter out = response.getWriter();
		out.println(html);

	}

}
