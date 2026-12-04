package tn.fsegt.sosintervention;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/**
 * 1 - l activity el loula: annuaire mta3 les experts m3a filtre dynamique
 */
public class MainActivity extends AppCompatActivity {

    private ExpertAdapter adapter; // 2 - adapter we7ed bark tawel 7ayet l activity
    private TextView tvCompteur;

    /** na3mlou mise a jour lil compteur mta3 les resultats */
    private void majCompteur() {
        tvCompteur.setText(adapter.getCount() == 0
                ? getString(R.string.aucun_resultat)
                : adapter.getCount() + " intervenant(s)");
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        CheckBox cb = findViewById(R.id.cbDisponibles);
        ListView liste = findViewById(R.id.listExperts);

        // 3 - nasn3ou l adapter mara we7da
        adapter = new ExpertAdapter(this, chargerExperts());
        liste.setAdapter(adapter);

        // 4 - el filtre: nbadlou fil adapter elli mawjoud bla ma nasn3ou we7ed jdid
        cb.setOnCheckedChangeListener((buttonView, isChecked) -> adapter.setSeulementDisponibles(isChecked));

        // 4.1 - bonus: compteur mta3 resultats + message ken ma famma 7atta natija
        tvCompteur = findViewById(R.id.tvCompteur);
        adapter.registerDataSetObserver(new android.database.DataSetObserver() {
            @Override public void onChanged() { majCompteur(); }
        });
        majCompteur();

        // 4.2 - bonus: recherche direct bel esm wala bel specialite
        EditText et = findViewById(R.id.etRecherche);
        et.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
            @Override public void onTextChanged(CharSequence s, int a, int b, int c) { adapter.setRequete(s.toString()); }
            @Override public void afterTextChanged(Editable s) {}
        });

        // 4.3 - bonus: tri (prix / esm)
        Spinner sp = findViewById(R.id.spTri);
        sp.setAdapter(ArrayAdapter.createFromResource(this, R.array.options_tri,
                android.R.layout.simple_spinner_dropdown_item));
        sp.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> p, View v, int pos, long id) { adapter.setTri(pos); }
            @Override public void onNothingSelected(AdapterView<?> p) {}
        });

        // 5 - ki nenzlou 3la ligne: Intent explicite lil DetailActivity m3a kol el data w el position
        liste.setOnItemClickListener((parent, view, position, id) -> {
            DetailActivity.ouvrir(MainActivity.this, adapter.getItem(position), position + 1, adapter.getCount());
        });
    }

    /** 8 - n7amlou les experts men el repository partage */
    private ArrayList<Expert> chargerExperts() {
        return new ArrayList<>(ExpertRepository.getAll());
    }
}
