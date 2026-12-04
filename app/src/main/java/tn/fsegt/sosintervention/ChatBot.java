package tn.fsegt.sosintervention;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/**
 * 1 - l assistant SOS: bot a base de regles (mots-cles), yekhdem bla internet
 */
public final class ChatBot {
    private ChatBot() {}

    /** 2 - natija mta3 el bot: texte + liste mta3 experts mou9tara7in */
    public static class Reponse {
        public final String texte;
        public final List<Expert> experts;

        Reponse(String texte, List<Expert> experts) {
            this.texte = texte;
            this.experts = experts;
        }
    }

    // 3 - kol specialite (men el 7a9l mta3 specialite) m3a les mots-cles mta3ha (bla accents)
    private static final Map<String, String[]> MOTS = new LinkedHashMap<>();
    static {
        MOTS.put("plombier", new String[]{"fuite", "eau", "robinet", "tuyau", "plomb", "wc", "toilette",
                "canalisation", "evier", "lavabo", "douche", "chauffe", "inond", "sbinet", "ma "});
        MOTS.put("serrurier", new String[]{"cle", "porte", "serrure", "bloque", "verrou", "cadenas",
                "claque", "coffre", "enferme", "bab", "sarout"});
        MOTS.put("electricien", new String[]{"courant", "electri", "prise", "disjoncteur", "lumiere",
                "ampoule", "court-circuit", "court circuit", "fusible", "kahraba", "dhaw", "etincelle"});
        MOTS.put("cafe", new String[]{"cafe", "machine", "expresso", "espresso", "capsule", "nespresso", "9ahwa"});
        MOTS.put("telecom", new String[]{"internet", "wifi", "reseau", "telephone", "box", "connexion",
                "fibre", "adsl", "ligne", "signal", "telecom"});
        MOTS.put("climatisation", new String[]{"clim", "froid", "chaleur", "chauffage", "ventilation", "souffle"});
    }

    private static String normaliser(String s) {
        String n = Normalizer.normalize(s.toLowerCase(Locale.ROOT), Normalizer.Form.NFD);
        return n.replaceAll("\\p{M}", "");
    }

    private static boolean contient(String texte, String... mots) {
        for (String m : mots) if (texte.contains(m)) return true;
        return false;
    }

    /** 4 - el bot ya9ra el message w yraja3 reponse */
    public static Reponse repondre(String message, List<Expert> tous) {
        String t = " " + normaliser(message) + " ";

        // 4.1 - salutations w chokr
        if (contient(t, " salut", "bonjour", "bonsoir", "hello", "slm", "aslema", "ahla", "3aslema")) {
            return new Reponse("Ahla ! Ekteb el problème mta3ek (ex: fuite, clé, courant, internet...) "
                    + "wala ekhtar men el choix lfou9.", new ArrayList<Expert>());
        }
        if (contient(t, "merci", "yaatik", "barak", "thanks")) {
            return new Reponse("Avec plaisir ! Si t7eb 7aja okhra, ana houni.", new ArrayList<Expert>());
        }

        // 4.2 - nectherou el specialite elli 3andha akther mots-cles
        String meilleure = null;
        int max = 0;
        for (Map.Entry<String, String[]> en : MOTS.entrySet()) {
            int score = 0;
            for (String mot : en.getValue()) if (t.contains(mot)) score++;
            if (score > max) { max = score; meilleure = en.getKey(); }
        }

        if (meilleure == null) {
            return new Reponse("Ma fhemtch bien. Jarreb tekteb be kelmet wa7da: fuite, clé, courant, "
                    + "café, internet, clim...", new ArrayList<Expert>());
        }

        // 4.3 - nlawjou 3al experts disponibles mta3 el specialite w nrattbouhom bel prix
        List<Expert> res = new ArrayList<>();
        String nomSpec = null;
        for (Expert e : tous) {
            if (normaliser(e.getSpecialite()).contains(meilleure)) {
                if (nomSpec == null) nomSpec = e.getSpecialite();
                if (e.isEstDisponible()) res.add(e);
            }
        }
        Collections.sort(res, (a, b) -> Double.compare(a.getTarifHoraire(), b.getTarifHoraire()));

        if (res.isEmpty()) {
            return new Reponse("Ça ressemble à un problème de « " + nomSpec + " », mais aucun expert "
                    + "n'est disponible pour le moment. Jarreb ba3d chwaya wala chouf l annuaire.", res);
        }
        return new Reponse("Ça ressemble à un problème de « " + nomSpec + " ». Voici " + res.size()
                + " expert(s) disponible(s), du moins cher au plus cher :", res);
    }
}
