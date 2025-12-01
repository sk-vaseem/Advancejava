//package advancejava;
//
//import java.io.IOException;
//import javax.servlet.ServletException;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//
///**
// * Servlet implementation class Addtonum
// */
//
//public class Addtonum extends HttpServlet {
//	private static final long serialVersionUID = 1L;
//       
//    /**
//     * @see HttpServlet#HttpServlet()
//     */
//    public Addtonum() {
//        super();
//        // TODO Auto-generated constructor stub
//    }
//
//	/**
//	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
//	 */
//	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		// TODO Auto-generated method stub
//		response.getWriter().append("Served at: ").append(request.getContextPath());
//	}
//
//	/**
//	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
//	 */
//	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		// TODO Auto-generated method stub
//		doGet(request, response);
//	}
//
//}
package advancejava;
 
import java.io.IOException;
import java.io.PrintWriter;
 
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
 
/**
* Servlet implementation class Addtwonum
*/
//@WebServlet("/Addtonum")
public class Addtonum extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Addtonum() {
        super();
        // TODO Auto-generated constructor stub
    }
 
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out=response.getWriter();
		try {
			out.print("<html><body>");
			out.print("<form action='Addtonum' method='post'>");
			out.print("<br><h1> Add Two Numbers</h1></br>");
			out.print("<br> enter number 1:<input type='text' name='a1' value='0'> ");
			out.print("<br> enter number 2:<input type='text' name='a2' value='0'> ");
			out.print("<br> result:<input type='text' name='a3' value='0'> ");
			out.print("<br><input type='submit'  value='Click To Add'> ");
			out.print("</form>");
			out.print("</body></html>");
		}catch(Exception e) {
			out.print("there is an exception"+e.getMessage());
			
		}
	}
 
	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		PrintWriter out=response.getWriter();
		try {
			int a=Integer.parseInt(request.getParameter("a1"));
			int b=Integer.parseInt(request.getParameter("a2"));
			int c= a+b;
			
			out.print("<html><body>");
			out.print("<form action='Addtonum' method='post'>");
			out.print("<br><h1> Add Two Numbers</h1></br>");
			out.print("<br> enter number 1:<input type='text' name='a1' value='"+a+"'> ");
			out.print("<br> enter number 2:<input type='text' name='a2' value='"+b+"'> ");
			out.print("<br> result:<input type='text' name='a3' value='"+c+"'> ");
			out.print("<br><input type='submit'  value='Click To Add'> ");
			out.print("</form>");
			out.print("</body></html>");
		}catch(Exception e) {
			out.print("there is an exception"+e.getMessage());
			
		}
	}
 
}
 
 
