package ctrl;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/logout")
public class LogoutServlet  extends HttpServlet
 {
     public void doGet(HttpServletRequest req, HttpServletResponse resp) throws javax.servlet.ServletException, java.io.IOException {
         req.getSession().invalidate();
         req.getRequestDispatcher("/WEB-INF/vues/login.jsp").forward(req, resp);
     }
}
