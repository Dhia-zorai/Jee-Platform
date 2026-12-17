package ctrl;


import mdl.Article;
import mdl.User;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;

@WebServlet("/propose")
public class ProposeServlet extends HttpServlet {

    @Override
    protected void doGet(javax.servlet.http.HttpServletRequest req, javax.servlet.http.HttpServletResponse resp) throws javax.servlet.ServletException, java.io.IOException {
       if(!estConnecte(req)) {
           resp.sendRedirect(req.getContextPath() + "/login");
           return;
       }
        req.getRequestDispatcher("/WEB-INF/vues/propose.jsp").forward(req, resp);
    }

     @Override
    protected void doPost(javax.servlet.http.HttpServletRequest req, javax.servlet.http.HttpServletResponse resp) throws javax.servlet.ServletException, java.io.IOException {
        if(!estConnecte(req)) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }
    req.setCharacterEncoding("UTF-8");
        String desc = req.getParameter("desc");
        String prixStr = req.getParameter("prix");

        double prix;
        try {
            prix = Double.parseDouble(prixStr);
        } catch (NumberFormatException e) {
            req.setAttribute("message", "Le prix doit etre un nombre valide.");
            req.getRequestDispatcher("/WEB-INF/vues/propose.jsp").forward(req, resp);
            return;
        }

        User user = (User) req.getSession().getAttribute("user");
        Article article = new Article(desc, prix);
        user.ajouterArticle(article);

        req.setAttribute("message", "Article proposee avec succes");
        req.getRequestDispatcher("/WEB-INF/vues/propose.jsp").forward(req, resp);


}

    private boolean estConnecte(HttpServletRequest req) {
        return req.getSession().getAttribute("user") != null;
    }
}