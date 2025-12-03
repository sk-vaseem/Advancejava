package advancejava1;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class Addcontroller
 */
//@WebServlet("/Addcontroller")
public class Addcontroller extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Addcontroller() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		RequestDispatcher rx=request.getRequestDispatcher("addtonum.jsp");
		try {
			AddDTO ob1=new AddDTO();
			ob1.setNum1(Integer.parseInt(request.getParameter("num1")));
			ob1.setNum2(Integer.parseInt(request.getParameter("num2")));
			Addmodel obj2=new Addmodel();
			obj2.add(ob1);
			request.setAttribute("result", ob1);
			rx.forward(request, response);
			
		}
		catch(Exception e) {
			request.setAttribute("msg", e.getMessage());
			rx.forward(request, response);
			
		}
		doGet(request, response);
	}

}
