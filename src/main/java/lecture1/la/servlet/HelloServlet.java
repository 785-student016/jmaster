package lecture1.la.servlet;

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
	private static final long serialVersionUID = 1L;//省略可能
       
    /**
     * Javadoc形式のコメント
     * @see HttpServlet#HttpServlet()
     */
	//引数無コンストラクタ
    public HelloServlet() {
        super();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//実際の表示行
//		response.getWriter().append("Served at: ").append(request.getContextPath());
		
		response.setContentType("text/html;charaset=UTF-8");
		PrintWriter out = response.getWriter();
		out.println("<html><head><title>HelloServlet</title></head><body>");
		out.println("<h1>ようこそ！HelloServletへ</h1>");
		out.println("<p>台風直撃するらしく明日が憂鬱</p>");
		out.println("</body></html>");

	}

}
