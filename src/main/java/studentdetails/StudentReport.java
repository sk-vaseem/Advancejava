package studentdetails;

import java.io.IOException;
import java.util.Date;
import java.util.List;

import javax.servlet.jsp.JspException;
import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.tagext.SimpleTagSupport;

import studentdetails.StudentDAO;
import studentdetails.StudentDTO;

public class StudentReport extends SimpleTagSupport{
	@Override
	public void doTag() throws JspException,IOException{
		JspWriter out=getJspContext().getOut();
		try {
			StudentDAO s=new StudentDAO();
			List<StudentDTO> l1=s.getallstudent();
			System.out.println(l1);
			
			out.print("<h1>All student list</h1>");
			out.print("<table border='1'>");
			out.print("<tr><th>Student rollno</th>");
			out.print("<th>Student Firstname</th>");
			out.print("<th>Student Lname</th>");
			out.print("<th>Student DOB</th>");
			out.print("<th>Student Gender</th></tr>");
			for (int i=0;i<l1.size();i++) {
				out.print("<tr><td>"+l1.get(i).getSroll()+"</td>");
				out.print("<td>"+l1.get(i).getFirstname()+"</td>");
				out.print("<td>"+l1.get(i).getLname()+"</td>");
				out.print("<td>"+l1.get(i).getDob()+"</td>");
				out.print("<td>"+l1.get(i).getGender()+"</td></tr>");
				
				
			}
			out.print("</table>");
			 
		}
		catch(Exception e) {
			out.print(e.getMessage());
		}
	}
}
