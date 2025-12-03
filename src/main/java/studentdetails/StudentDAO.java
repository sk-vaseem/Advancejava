package studentdetails;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
	public List<StudentDTO> getallstudent() throws Exception{
		Connection co=Dbconnector.getConnection();
		PreparedStatement ps=co.prepareStatement("select * from student");
		ResultSet rs=ps.executeQuery();	
		List<StudentDTO> l1=new ArrayList<>();
		while(rs.next()) {
			l1.add(new StudentDTO(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getDate(4),rs.getString(5)));
		}
		return l1;
	}

}
