

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class UpdateServlet
 */
@WebServlet("/UpdateUser")
public class UpdateUser extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		try {
			String colName = request.getParameter("newdetails");
			Class.forName("org.postgresql.Driver");
			Connection conn = DriverManager.getConnection("jdbc:postgresql:housedesk","postgres", "rushi");
			String query = "update customer set "+colName+" = ? where email = ?";
			PreparedStatement ps1 = conn.prepareStatement(query);
			ps1.setString(1,request.getParameter("newvalue"));
			ps1.setString(2,request.getParameter("email"));
			int rs1 = ps1.executeUpdate();

			if(rs1 == 1)
			{
				
				out.println("<script type=\"text/javascript\">"); 
				out.println("alert('Update Successful');"); 
				out.println("location='adminHomePage.jsp';");
				out.println("</script>"); 
			}
			else
			{
				out.println("<script type=\"text/javascript\">"); 
				out.println("alert('Update Unsuccessful');"); 
				out.println("location='adminHomePage.jsp';");
				out.println("</script>"); 
			}
			conn.close();
		}catch(Exception e)
		{}
	}

}
