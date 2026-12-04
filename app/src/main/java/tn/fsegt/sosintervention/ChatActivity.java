package tn.fsegt.sosintervention;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

/**
 * 1 - l activity mta3 l assistant SOS (chatbot a base de regles)
 */
public class ChatActivity extends AppCompatActivity {

    private ChatAdapter adapter;
    private ListView liste;
    private EditText champ;
    private final Handler handler = new Handler(Looper.getMainLooper());

    // 2 - les reponses rapides (chips)
    private static final String[] CHIPS = {
            "💧 Fuite d'eau", "🔑 Porte bloquée", "⚡ Panne de courant",
            "☕ Machine à café", "📶 Pas d'internet", "❄️ Clim en panne"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);
        setTitle(R.string.assistant_titre);
        if (getSupportActionBar() != null) getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        liste = findViewById(R.id.listChat);
        champ = findViewById(R.id.etMessage);

        // 3 - adapter we7ed lil chat kemel
        adapter = new ChatAdapter(this);
        liste.setAdapter(adapter);

        // 4 - ki nenzlou 3la carte expert: nel7ou l fiche (Intent explicite)
        liste.setOnItemClickListener((parent, view, position, id) -> {
            ChatMessage m = adapter.getItem(position);
            if (m.getType() == ChatMessage.TYPE_EXPERT) {
                DetailActivity.ouvrir(ChatActivity.this, m.getExpert(), m.getRang(), m.getTotal());
            }
        });

        // 5 - les chips
        LinearLayout conteneur = findViewById(R.id.chips);
        for (String c : CHIPS) {
            TextView chip = new TextView(this);
            chip.setText(c);
            chip.setBackgroundResource(R.drawable.bg_chip);
            chip.setTextColor(getResources().getColor(R.color.primaire_fonce));
            chip.setGravity(Gravity.CENTER);
            chip.setPadding(36, 20, 36, 20);
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            lp.setMarginEnd(16);
            chip.setLayoutParams(lp);
            chip.setOnClickListener(v -> envoyer(c));
            conteneur.addView(chip);
        }

        // 6 - bouton envoyer + touche Entree
        findViewById(R.id.btnEnvoyer).setOnClickListener(v -> envoyer(champ.getText().toString()));
        champ.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEND) {
                envoyer(champ.getText().toString());
                return true;
            }
            return false;
        });

        // 7 - message de bienvenue
        adapter.add(new ChatMessage(ChatMessage.TYPE_BOT,
                "Salut ! Ana l assistant SOS 👋\nEkteb el problème mta3ek wala ekhtar men el choix lta7t, "
                        + "w nlawwejlek 3al expert el mounaseb."));
    }

    /** 8 - nab3thou message el user w baad el bot yjewb (b delai 9sir bech ykoun smooth) */
    private void envoyer(String texte) {
        final String t = texte == null ? "" : texte.trim();
        if (t.isEmpty()) return;
        adapter.add(new ChatMessage(ChatMessage.TYPE_USER, t));
        champ.setText("");
        defiler();

        handler.postDelayed(() -> {
            ChatBot.Reponse r = ChatBot.repondre(t, ExpertRepository.getAll());
            adapter.add(new ChatMessage(ChatMessage.TYPE_BOT, r.texte));
            List<Expert> l = r.experts;
            for (int i = 0; i < l.size(); i++) {
                adapter.add(new ChatMessage(ChatMessage.TYPE_EXPERT, null, l.get(i), i + 1, l.size()));
            }
            defiler();
        }, 700);
    }

    /** 9 - nenzlou lil akher el liste */
    private void defiler() {
        liste.post(() -> liste.smoothScrollToPosition(adapter.getCount() - 1));
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }

    @Override
    protected void onDestroy() {
        handler.removeCallbacksAndMessages(null); // 10 - nna99fou el delais ki nsakrou l ecran
        super.onDestroy();
    }
}
