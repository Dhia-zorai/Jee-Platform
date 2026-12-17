package mdl;

import java.io.*;
import java.util.ArrayList;

public class Users implements Serializable {
    private ArrayList<User> liste=new ArrayList<>();

    public Users(ArrayList<User> liste) {
        this.liste=liste;
    }

    public ArrayList<User> getListe() {
        return liste;
    }

    public void setListe(ArrayList<User> liste) {
        this.liste = liste;
    }

    public static ArrayList<User> chargerDepuisFichier(String chemin) throws IOException {
        ArrayList<User> resultat = new ArrayList<>();


            try (
                BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(chemin)))) {

            String ligne;
            while ((ligne = br.readLine()) != null) {

                ligne=ligne.trim();

                if (ligne.isEmpty()) {
                    continue;
                }

                String[] parts = ligne.split(";", -1);
                String login = parts[0].trim();
                String mdp = (parts.length > 1) ? parts[1].trim() : "";

                User u = new User(login, mdp);

                if (parts.length > 2 && !parts[2].trim().isEmpty()) {
                    String[] items = parts[2].split("\\|");
                    for (String item : items) {
                        if (item.isBlank()) {
                            continue;
                        }
                        String[] kv = item.split(":", 2);
                        if (kv.length == 2) {
                            String desc = kv[0].trim();
                            double prixMin = Double.parseDouble(kv[1].trim());
                            u.ajouterArticle(new Article(desc, prixMin));
                        }
                    }
                }

                resultat.add(u);
            }
        }

        return resultat;
    }

    public User authentifier(String login, String mdp) {
        if (login == null || mdp == null) {
            return null;
        }
        for (User u : liste) {
            if (login.equals(u.getLogin())) {
                return mdp.equals(u.getMdp()) ? u : null;
            }
        }
        return null;
    }

    public ArrayList<User> getAutresUtilisateurs(User courant) {
        ArrayList<User> autres = new ArrayList<>();

        for (User u : liste) {
            if (!u.getLogin().equals(courant.getLogin())) {
                autres.add(u);
            }
        }
        return autres;
    }
}