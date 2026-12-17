package mdl;

import java.io.Serializable;
import java.util.ArrayList;

public class User implements Serializable {
    private String login;
    private String mdp;
    private ArrayList<Article> articles;

    public User() {
        this.login="Anonyme";
        this.mdp ="ABC";
        this.articles = new ArrayList<Article>();
    }

    public User(String login, String mdp) {
        this.login = login;
        this.mdp = mdp;
        this.articles = new ArrayList<Article>();
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getMdp() {
        return mdp;
    }

    public void setMdp(String mdp) {
        this.mdp = mdp;
    }

    public ArrayList<Article> getArticles() {
        return articles;
    }

    public void setArticles(ArrayList<Article> articles) {
        this.articles = articles;
    }

    public void ajouterArticle(Article a) {
            articles.add(a);
    }

    public boolean retirerArticle(Article a) {
        return articles.remove(a);
    }

    public Article trouverArticle(Article a) {
        for (Article x : articles) {
            if (x.getDesc().equals(a.getDesc())) {
                return x;
            }
        }
        return null;
    }
}