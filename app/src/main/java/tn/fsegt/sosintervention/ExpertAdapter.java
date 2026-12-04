package tn.fsegt.sosintervention;

import android.content.Context;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/**
 * 1 - l adapter mta3na: yewrith men ArrayAdapter<Expert> (lazem)
 * 2 - ye7tafedh bel liste el kamla w ya3redh ya kol chay wala ken el disponibles bla ma ne3mlou adapter jdid
 */
public class ExpertAdapter extends ArrayAdapter<Expert> {

    private final List<Expert> tous; // 3 - el liste el kamla (el source)

    public ExpertAdapter(@NonNull Context context, @NonNull List<Expert> experts) {
        super(context, 0, new ArrayList<>(experts));
        this.tous = new ArrayList<>(experts);
    }

    // 4 - 7alet les filtres el 7alyin (yekhdmou m3a ba3dhhom: disponible + recherche + tri)
    private boolean seulementDisponibles = false;
    private String requete = "";
    private int tri = 0; // 0 par defaut, 1 prix mn l a9al lel akther, 2 prix mn l akther lel a9al, 3 esm A-Z

    public void setSeulementDisponibles(boolean v) { seulementDisponibles = v; appliquer(); }
    public void setRequete(String q) { requete = q == null ? "" : q.trim().toLowerCase(Locale.ROOT); appliquer(); }
    public void setTri(int t) { tri = t; appliquer(); }

    /**
     * 5 - n7adhrou el liste 3al adapter nafsou: clear + addAll + notifyDataSetChanged
     */
    private void appliquer() {
        List<Expert> res = new ArrayList<>();
        for (Expert e : tous) {
            boolean okDispo = !seulementDisponibles || e.isEstDisponible();
            boolean okRecherche = requete.isEmpty()
                    || e.getNom().toLowerCase(Locale.ROOT).contains(requete)
                    || e.getSpecialite().toLowerCase(Locale.ROOT).contains(requete);
            if (okDispo && okRecherche) res.add(e);
        }
        // 6 - el tri
        if (tri == 1) Collections.sort(res, (x, y) -> Double.compare(x.getTarifHoraire(), y.getTarifHoraire()));
        else if (tri == 2) Collections.sort(res, (x, y) -> Double.compare(y.getTarifHoraire(), x.getTarifHoraire()));
        else if (tri == 3) Collections.sort(res, (x, y) -> x.getNom().compareToIgnoreCase(y.getNom()));
        clear();
        addAll(res);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        // 5 - n3awdou nesta3mlou el ligne (ViewHolder bseet bel findViewById)
        View ligne = convertView;
        if (ligne == null) {
            ligne = LayoutInflater.from(getContext()).inflate(R.layout.item_expert, parent, false);
        }

        Expert e = getItem(position);
        ImageView img = ligne.findViewById(R.id.imgIcone);
        TextView tvNom = ligne.findViewById(R.id.tvNom);
        TextView tvSpec = ligne.findViewById(R.id.tvSpecialite);
        TextView tvTarif = ligne.findViewById(R.id.tvTarif);
        View pastille = ligne.findViewById(R.id.viewDispo);
        View carte = ligne.findViewById(R.id.carte);

        img.setImageResource(e.getIconeResId());
        tvNom.setText(e.getNom());
        tvSpec.setText(e.getSpecialite());
        tvTarif.setText(String.format(Locale.FRANCE, "%.0f DT/h", e.getTarifHoraire()));
        pastille.setBackgroundResource(e.isEstDisponible()
                ? R.drawable.pastille_verte : R.drawable.pastille_rouge);

        // 6 - el 9a3da: ken mouch disponible W prix > 50 → fond gris + prix a7mer mchatteb
        if (!e.isEstDisponible() && e.getTarifHoraire() > 50) {
            carte.setBackgroundResource(R.drawable.bg_carte_grise);
            tvTarif.setTextColor(getContext().getResources().getColor(R.color.rouge));
            tvTarif.setPaintFlags(tvTarif.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            // 7 - nraj3ou el style el normal (darouri khater el lignes yet3awdou yetsta3mlou)
            carte.setBackgroundResource(R.drawable.bg_carte);
            tvTarif.setTextColor(getContext().getResources().getColor(R.color.primaire_fonce));
            tvTarif.setPaintFlags(tvTarif.getPaintFlags() & ~Paint.STRIKE_THRU_TEXT_FLAG);
        }
        return ligne;
    }
}
