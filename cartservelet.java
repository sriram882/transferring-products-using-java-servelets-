import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class CartServlet extends HttpServlet {

    public void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {

        String[] products = req.getParameterValues("product");

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        try {
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/test", "root", "password");

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO catalogue VALUES (?, ?, ?)");

            if (products != null) {
                for (String p : products) {
                    String[] data = p.split(",");

                    ps.setInt(1, Integer.parseInt(data[0]));
                    ps.setString(2, data[1]);
                    ps.setInt(3, Integer.parseInt(data[2]));

                    ps.executeUpdate();
                }
                out.println("<h2>Products added to catalogue</h2>");
            } else {
                out.println("<h2>No product selected</h2>");
            }

        } catch (Exception e) {
            out.println("Error");
        }
    }
}