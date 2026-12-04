package tn.fsegt.sosintervention;

/**
 * 1 - les cles mta3 putExtra lazem yebdew bel initiales mta3 esmek (majuscules)
 * TODO: badel "XX" bel initiales mta3ek (ex: AB) w 7ot esmek w la9abek el kamel fil SIGNATURE
 */
public final class Constantes {
    private Constantes() {}

    public static final String PREFIXE = "XX_";

    public static final String EXPERT_NOM = PREFIXE + "EXPERT_NOM";
    public static final String EXPERT_SPECIALITE = PREFIXE + "EXPERT_SPECIALITE";
    public static final String EXPERT_TARIF = PREFIXE + "EXPERT_TARIF";
    public static final String EXPERT_TEL = PREFIXE + "EXPERT_TEL";
    public static final String EXPERT_EMAIL = PREFIXE + "EXPERT_EMAIL";
    public static final String EXPERT_LAT = PREFIXE + "EXPERT_LAT";
    public static final String EXPERT_LNG = PREFIXE + "EXPERT_LNG";
    public static final String EXPERT_DISPO = PREFIXE + "EXPERT_DISPO";
    public static final String EXPERT_ICONE = PREFIXE + "EXPERT_ICONE";
    public static final String POSITION = PREFIXE + "POSITION";
    public static final String TOTAL = PREFIXE + "TOTAL";

    /** 2 - l imdha2: esm w la9ab kamlin (TODO) */
    public static final String SIGNATURE = "Prénom NOM";
}
