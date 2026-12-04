package tn.fsegt.sosintervention;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

/**
 * 1 - l activity ethenya: fiche mta3 l intervenant m3a 3 boutons (Intents implicites)
 */
public class DetailActivity extends AppCompatActivity {

    /**
     * 0 - methode statique: Intent explicite lil DetailActivity m3a kol les donnees (testa3mlouha Main w Chat)
     */
    public static void ouvrir(Context ctx, Expert e, int position, int total) {
        Intent intent = new Intent(ctx, DetailActivity.class);
        intent.putExtra(Constantes.EXPERT_NOM, e.getNom());
        intent.putExtra(Constantes.EXPERT_SPECIALITE, e.getSpecialite());
        intent.putExtra(Constantes.EXPERT_TARIF, e.getTarifHoraire());
        intent.putExtra(Constantes.EXPERT_TEL, e.getTelephone());
        intent.putExtra(Constantes.EXPERT_EMAIL, e.getEmail());
        intent.putExtra(Constantes.EXPERT_LAT, e.getLatitude());
        intent.putExtra(Constantes.EXPERT_LNG, e.getLongitude());
        intent.putExtra(Constantes.EXPERT_DISPO, e.isEstDisponible());
        intent.putExtra(Constantes.EXPERT_ICONE, e.getIconeResId());
        intent.putExtra(Constantes.POSITION, position);
        intent.putExtra(Constantes.TOTAL, total);
        ctx.startActivity(intent);
    }

    private String nom, specialite, tel, email;
    private double lat, lng;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);
        setTitle(R.string.fiche_titre);

        // 2 - nesta3mlou les donnees elli jew men MainActivity
        Intent in = getIntent();
        if (in == null || !in.hasExtra(Constantes.EXPERT_NOM)) {
            Toast.makeText(this, R.string.erreur_donnees, Toast.LENGTH_LONG).show();
            finish();
            return;
        }
        nom = in.getStringExtra(Constantes.EXPERT_NOM);
        specialite = in.getStringExtra(Constantes.EXPERT_SPECIALITE);
        tel = in.getStringExtra(Constantes.EXPERT_TEL);
        email = in.getStringExtra(Constantes.EXPERT_EMAIL);
        lat = in.getDoubleExtra(Constantes.EXPERT_LAT, 0);
        lng = in.getDoubleExtra(Constantes.EXPERT_LNG, 0);
        double tarif = in.getDoubleExtra(Constantes.EXPERT_TARIF, 0);
        boolean dispo = in.getBooleanExtra(Constantes.EXPERT_DISPO, false);
        int icone = in.getIntExtra(Constantes.EXPERT_ICONE, R.drawable.ic_default);
        int position = in.getIntExtra(Constantes.POSITION, 0);
        int total = in.getIntExtra(Constantes.TOTAL, 0);

        // 3 - na3rdhou el profil el kamel
        ((ImageView) findViewById(R.id.imgIcone)).setImageResource(icone);
        ((TextView) findViewById(R.id.tvNom)).setText(nom);
        ((TextView) findViewById(R.id.tvSpecialite)).setText(specialite);
        ((TextView) findViewById(R.id.tvRang)).setText(
                String.format(Locale.FRANCE, "Intervenant n°%d sur %d", position, total));
        ((TextView) findViewById(R.id.tvTarif)).setText(
                String.format(Locale.FRANCE, "Tarif : %.0f DT/h", tarif));
        ((TextView) findViewById(R.id.tvTelephone)).setText("Tél : " + tel);
        ((TextView) findViewById(R.id.tvEmail)).setText("Email : " + email);
        ((TextView) findViewById(R.id.tvCoord)).setText(
                String.format(Locale.US, "GPS : %.4f, %.4f", lat, lng));
        ((TextView) findViewById(R.id.tvDispo)).setText(dispo ? R.string.disponible : R.string.indisponible);
        findViewById(R.id.viewDispo).setBackgroundResource(
                dispo ? R.drawable.pastille_verte : R.drawable.pastille_rouge);

        // 4 - les 3 boutons
        findViewById(R.id.btnAppeler).setOnClickListener(v -> appeler());
        findViewById(R.id.btnLocaliser).setOnClickListener(v -> localiser());
        findViewById(R.id.btnDevis).setOnClickListener(v -> demanderDevis());
    }

    /** 5 - Appeler: yel7el clavier mta3 tel m3a numero l expert (ACTION_DIAL) */
    private void appeler() {
        Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + tel));
        lancer(intent, R.string.aucune_app_appel);
    }

    /** 6 - Localiser: yel7el l khareta 3la position mta3 l expert */
    private void localiser() {
        Uri uri = Uri.parse(String.format(Locale.US, "geo:%f,%f?q=%f,%f(%s)",
                lat, lng, lat, lng, Uri.encode(nom)));
        lancer(new Intent(Intent.ACTION_VIEW, uri), R.string.aucune_app_carte);
    }

    /** 7 - Devis: message jehez yetkhtem bel imdha2 (esm w la9ab) */
    private void demanderDevis() {
        String objet = "Demande de devis - " + specialite;
        String corps = "Bonjour " + nom + ",\n\n"
                + "Je souhaite obtenir un devis pour une intervention de type « " + specialite + " ».\n"
                + "Pourriez-vous me contacter dès que possible ?\n\n"
                + "Cordialement,\n" + Constantes.SIGNATURE;

        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:")); // 8 - ken les apps mta3 mail
        intent.putExtra(Intent.EXTRA_EMAIL, new String[]{email});
        intent.putExtra(Intent.EXTRA_SUBJECT, objet);
        intent.putExtra(Intent.EXTRA_TEXT, corps);
        lancer(intent, R.string.aucune_app_message);
    }

    /** 9 - nthabtou ken famma app teskhem9 9bal startActivity, sinon n7ottou Toast */
    private void lancer(Intent intent, int messageErreur) {
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, messageErreur, Toast.LENGTH_LONG).show();
        }
    }
}
