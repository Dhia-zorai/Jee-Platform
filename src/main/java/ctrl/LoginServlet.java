package ctrl;


import mdl.User;
import mdl.Users;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.ArrayList;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse rep) throws ServletException, IOException {
        req.getRequestDispatcher("WEB-INF/vues/login.jsp").forward(req,rep);
    }
    @Override
    public void init() throws ServletException {
        if (getServletContext().getAttribute("utilisateurs") == null) {
            String path = getServletContext().getRealPath("/WEB-INF/Users.txt");
            try {
                ArrayList<User> liste = Users.chargerDepuisFichier(path);
                getServletContext().setAttribute("utilisateurs", new Users(liste));
            } catch (IOException e) {
                throw new ServletException("Impossible de charger users.txt", e);
            }
        }
    }
    @Override
    protected void doPost(HttpServletRequest req,HttpServletResponse rep) throws ServletException,IOException{
        String login=req.getParameter("login").trim();
        String mdp=req.getParameter("mdp").trim();

        Users utilisateurs = (Users) getServletContext().getAttribute("utilisateurs");
        User user = (utilisateurs != null) ? utilisateurs.authentifier(login, mdp) : null;

        if (user != null) {
            HttpSession session = req.getSession();
            session.setAttribute("user", user);
            req.getRequestDispatcher("/WEB-INF/vues/acceuil.jsp").forward(req, rep);
        } else {
            req.setAttribute("message", "Login ou mot de passe incorrecte.");
            req.getRequestDispatcher("/WEB-INF/vues/login.jsp").forward(req, rep);
        }

    }
}

