package tn.fsegt.sosintervention;

import java.util.ArrayList;

/**
 * 1 - repository: ye7tafedh bel liste mta3 les experts fil memoire (ArrayList) w yechrikha bin les activities
 */
public final class ExpertRepository {
    private ExpertRepository() {}

    private static ArrayList<Expert> experts;

    /** 2 - n7amlou les 12 experts mara we7da bark (disponibles w mouch disponibles) */
    public static ArrayList<Expert> getAll() {
        if (experts == null) {
            ArrayList<Expert> l = new ArrayList<>();
            l.add(new Expert("Ahmed Ben Salah", "Plombier", 40, "+21620111001", "ahmed.plombier@sos.tn", 36.8065, 10.1815, true, R.drawable.ic_plomberie));
            l.add(new Expert("Karim Trabelsi", "Serrurier", 55, "+21620111002", "karim.serrurier@sos.tn", 36.8190, 10.1658, false, R.drawable.ic_serrurerie));
            l.add(new Expert("Sami Jlassi", "Réparateur de machine à café", 35, "+21620111003", "sami.cafe@sos.tn", 36.7948, 10.1432, true, R.drawable.ic_cafe));
            l.add(new Expert("Nadia Hammami", "Réparateur Telecom", 60, "+21620111004", "nadia.telecom@sos.tn", 36.8442, 10.2751, false, R.drawable.ic_telecom));
            l.add(new Expert("Mohamed Gharbi", "Électricien", 45, "+21620111005", "med.elec@sos.tn", 36.8625, 10.1956, true, R.drawable.ic_electricite));
            l.add(new Expert("Walid Mejri", "Climatisation", 70, "+21620111006", "walid.clim@sos.tn", 36.7300, 10.2000, false, R.drawable.ic_climatisation));
            l.add(new Expert("Leila Bouzid", "Plombier", 50, "+21620111007", "leila.plombier@sos.tn", 36.8010, 10.0900, false, R.drawable.ic_plomberie));
            l.add(new Expert("Hichem Dridi", "Serrurier", 30, "+21620111008", "hichem.serrurier@sos.tn", 36.8530, 10.3080, true, R.drawable.ic_serrurerie));
            l.add(new Expert("Rania Khelifi", "Électricien", 65, "+21620111009", "rania.elec@sos.tn", 36.7620, 10.2230, false, R.drawable.ic_electricite));
            l.add(new Expert("Fares Cherif", "Climatisation", 48, "+21620111010", "fares.clim@sos.tn", 36.8330, 10.1500, true, R.drawable.ic_climatisation));
            l.add(new Expert("Yosra Ayari", "Réparateur de machine à café", 52, "+21620111011", "yosra.cafe@sos.tn", 36.8700, 10.3400, false, R.drawable.ic_cafe));
            l.add(new Expert("Anis Mansour", "Réparateur Telecom", 42, "+21620111012", "anis.telecom@sos.tn", 36.8100, 10.1100, true, R.drawable.ic_telecom));
            experts = l;
        }
        return experts;
    }
}
