package com.sosintervention;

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
import androidx.core.content.ContextCompat;

import java.util.List;
import java.util.Locale;

// Adapter يعرض قائمة 12 خبير وينظم الاستايل لكل سطر.
public class ExpertAdapter extends ArrayAdapter<Expert> {
    private final LayoutInflater inflater;

    public ExpertAdapter(Context context, List<Expert> experts) {
        super(context, 0, experts);
        inflater=LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        ViewHolder holder;
        if (convertView==null) {
            convertView=inflater.inflate(R.layout.item_expert, parent, false);
            holder=new ViewHolder();
            holder.imgIcone=convertView.findViewById(R.id.imgIcone);
            holder.txtNom=convertView.findViewById(R.id.txtNom);
            holder.txtSpecialite=convertView.findViewById(R.id.txtSpecialite);
            holder.txtTarif=convertView.findViewById(R.id.txtTarif);
            holder.pastille=convertView.findViewById(R.id.pastille);
            convertView.setTag(holder);
        } else {
            holder=(ViewHolder) convertView.getTag();
        }

        // نرجعو السطر لألوانه الأساسية قبل نفحصو الشرط.
        convertView.setBackgroundColor(ContextCompat.getColor(getContext(), android.R.color.white));
        holder.txtTarif.setTextColor(0xFF333333);
        holder.txtTarif.setPaintFlags(holder.txtTarif.getPaintFlags()
                & ~Paint.STRIKE_THRU_TEXT_FLAG);

        Expert expert=getItem(position);
        if (expert!=null) {
            holder.imgIcone.setImageResource(expert.getIconeResId());
            holder.txtNom.setText(expert.getNom());
            holder.txtSpecialite.setText(expert.getSpecialite());
            holder.txtTarif.setText(String.format(Locale.FRANCE, "%.0f DT/h",
                    expert.getTarifHoraire()));
            holder.pastille.setBackgroundResource(expert.isEstDisponible()
                    ? R.drawable.pastille_verte
                    : R.drawable.pastille_rouge);

            // الشرط: مش متوفر والتعريفة زادة على 50 DT.
            if (!expert.isEstDisponible() && expert.getTarifHoraire() > 50) {
                convertView.setBackgroundColor(ContextCompat.getColor(getContext(), R.color.gris_clair));
                holder.txtTarif.setTextColor(ContextCompat.getColor(getContext(), R.color.rouge));
                holder.txtTarif.setPaintFlags(holder.txtTarif.getPaintFlags()
                        | Paint.STRIKE_THRU_TEXT_FLAG);
            }
        }
        return convertView;
    }

    static class ViewHolder {
        ImageView imgIcone;
        TextView txtNom;
        TextView txtSpecialite;
        TextView txtTarif;
        View pastille;
    }
}

