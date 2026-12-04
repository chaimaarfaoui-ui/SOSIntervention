package tn.fsegt.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * 1 - l accueil: 3 entrees (urgence, annuaire, assistant)
 */
public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // 2 - statistiques men les donnees
        int total = ExpertRepository.getAll().size();
        int dispo = 0;
        for (Expert e : ExpertRepository.getAll()) if (e.isEstDisponible()) dispo++;
        ((TextView) findViewById(R.id.tvStats)).setText(
                total + " intervenants · " + dispo + " disponibles maintenant");

        // 3 - navigation
        findViewById(R.id.btnUrgence).setOnClickListener(v -> startActivity(new Intent(this, ChatActivity.class)));
        findViewById(R.id.carteAssistant).setOnClickListener(v -> startActivity(new Intent(this, ChatActivity.class)));
        findViewById(R.id.carteAnnuaire).setOnClickListener(v -> startActivity(new Intent(this, MainActivity.class)));

        // 4 - animation d entree: les elements yetl3ou wa7da wa7da
        View[] vues = {findViewById(R.id.btnUrgence), findViewById(R.id.carteAnnuaire), findViewById(R.id.carteAssistant)};
        for (int i = 0; i < vues.length; i++) {
            vues[i].setAlpha(0f);
            vues[i].setTranslationY(60f);
            vues[i].animate().alpha(1f).translationY(0f).setStartDelay(150L * i).setDuration(450).start();
        }
    }
}
