package servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class IntroductionServlet
 */
@WebServlet("/IntroductionServlet")
public class IntroductionServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub

		String name = "田中 一郎";
		String job = "エンジニア";
		int age = 32;

		response.setContentType("text/html;charset=UTF-8");
		PrintWriter out = response.getWriter();
		out.println("<html>");
		out.println("<head>");
		out.println("<title>自己紹介ページ</title>");
		out.println("</head>");
		out.println("<body>");
		out.println("<h1>自己紹介</h1>");
		out.println("<p> 名前：" + name + "</p>");
		out.println("<p> 職業：" + job + "</p>");
		out.println("<p> 年齢：" + age + "</p>");
		out.println("</body>");
		out.println("</html>");

	}

}
