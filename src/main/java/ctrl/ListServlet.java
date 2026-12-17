package ctrl;

import mdl.Users;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Collections;

@WebServlet("/liste")
public class ListServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        Users users = (Users) getServletContext().getAttribute("utilisateurs");

        if (users == null) {
            req.setAttribute("autresUtilisateurs", Collections.emptyList());
        } else {
            req.setAttribute("autresUtilisateurs", users.getListe());
        }

        req.getRequestDispatcher("/WEB-INF/vues/liste.jsp").forward(req, resp);
    }
}