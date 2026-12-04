package tn.fsegt.sosintervention;

/**
 * 1 - message fil chat: bot, utilisateur wala expert (carte)
 */
public class ChatMessage {
    public static final int TYPE_BOT = 0;
    public static final int TYPE_USER = 1;
    public static final int TYPE_EXPERT = 2;

    private final int type;
    private final String texte;
    private final Expert expert; // 2 - ken TYPE_EXPERT bark
    private final int rang;
    private final int total;

    public ChatMessage(int type, String texte) {
        this(type, texte, null, 0, 0);
    }

    public ChatMessage(int type, String texte, Expert expert, int rang, int total) {
        this.type = type;
        this.texte = texte;
        this.expert = expert;
        this.rang = rang;
        this.total = total;
    }

    public int getType() { return type; }
    public String getTexte() { return texte; }
    public Expert getExpert() { return expert; }
    public int getRang() { return rang; }
    public int getTotal() { return total; }
}
