package tn.fsegt.sosintervention;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;
import java.util.Locale;

/**
 * 1 - adapter mta3 el chat: yewrith men ArrayAdapter<ChatMessage>, 3 types mta3 lignes
 */
public class ChatAdapter extends ArrayAdapter<ChatMessage> {

    private int derniereAnimee = -1; // 2 - akher position t7arrket (bech el animation tetla3 mara we7da)

    public ChatAdapter(@NonNull Context context) {
        super(context, 0, new ArrayList<ChatMessage>());
    }

    @Override
    public int getViewTypeCount() { return 3; }

    @Override
    public int getItemViewType(int position) { return getItem(position).getType(); }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        ChatMessage m = getItem(position);
        View v = convertView;
        if (v == null) {
            int layout;
            if (m.getType() == ChatMessage.TYPE_USER) layout = R.layout.item_chat_user;
            else if (m.getType() == ChatMessage.TYPE_EXPERT) layout = R.layout.item_chat_expert;
            else layout = R.layout.item_chat_bot;
            v = LayoutInflater.from(getContext()).inflate(layout, parent, false);
        }

        // 3 - nemlou el binding 7asb el type
        if (m.getType() == ChatMessage.TYPE_EXPERT) {
            Expert e = m.getExpert();
            ((ImageView) v.findViewById(R.id.imgIcone)).setImageResource(e.getIconeResId());
            ((TextView) v.findViewById(R.id.tvNom)).setText(e.getNom());
            ((TextView) v.findViewById(R.id.tvSpecialite)).setText(e.getSpecialite());
            ((TextView) v.findViewById(R.id.tvTarif)).setText(
                    String.format(Locale.FRANCE, "%.0f DT/h", e.getTarifHoraire()));
            v.findViewById(R.id.viewDispo).setBackgroundResource(
                    e.isEstDisponible() ? R.drawable.pastille_verte : R.drawable.pastille_rouge);
        } else {
            ((TextView) v.findViewById(R.id.tvMessage)).setText(m.getTexte());
        }

        // 4 - animation douce: el message el jdid yetla3 men louta w yban (fade + slide)
        if (position > derniereAnimee) {
            derniereAnimee = position;
            v.setAlpha(0f);
            v.setTranslationY(40f);
            v.animate().alpha(1f).translationY(0f).setDuration(300).start();
        } else {
            v.animate().cancel();
            v.setAlpha(1f);
            v.setTranslationY(0f);
        }
        return v;
    }
}
