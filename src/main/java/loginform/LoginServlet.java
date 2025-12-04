package loginform;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class LoginServlet
 */
//@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public LoginServlet() {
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
		String page="loginauform.jsp";
		String msg="invalid user";
		try {
			
			String uName=request.getParameter("a1");
			String password=request.getParameter("a2");
			if(uName.equals("admin")&&password.equals("admin123")) {
				page="home.jsp";
				msg="Login Successful";	
				HttpSession session=request.getSession();
				session.setAttribute("uname",uName);
			}else {
				HttpSession session=request.getSession();
				session.invalidate();
	
			}
			RequestDispatcher rs=request.getRequestDispatcher(page);
			request.setAttribute("msg",msg);
			rs.forward(request, response);
		}catch(Exception e) {
			
		}
		doGet(request, response);
	}
		
		//doGet(request, response);
	}


