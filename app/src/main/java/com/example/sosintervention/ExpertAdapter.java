package com.example.sosintervention;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

/**
 * المحوّل المخصص لعرض الخبراء في ListView
 * يرث إجباريا من ArrayAdapter<Expert>
 */
public class ExpertAdapter extends ArrayAdapter<Expert> {

    private final LayoutInflater inflater;

    public ExpertAdapter(@NonNull Context context, @NonNull List<Expert> experts) {
        super(context, 0, experts);
        inflater = LayoutInflater.from(context);
    }

    // ViewHolder لتفادي استدعاء findViewById في كل مرة (تحسين الأداء)
    private static class ViewHolder {
        ImageView imgIcone;
        TextView tvNom;
        TextView tvSpecialite;
        TextView tvTarif;
        View pastille;
        int couleurTarifParDefaut; // اللون الافتراضي لنص السعر
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        ViewHolder h;

        // إعادة استعمال العنصر القديم إن وُجد (recycling)
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_expert, parent, false);
            h = new ViewHolder();
            h.imgIcone = convertView.findViewById(R.id.imgIcone);
            h.tvNom = convertView.findViewById(R.id.tvNom);
            h.tvSpecialite = convertView.findViewById(R.id.tvSpecialite);
            h.tvTarif = convertView.findViewById(R.id.tvTarif);
            h.pastille = convertView.findViewById(R.id.pastille);
            h.couleurTarifParDefaut = h.tvTarif.getCurrentTextColor();
            convertView.setTag(h);
        } else {
            h = (ViewHolder) convertView.getTag();
        }

        Expert e = getItem(position);
        if (e == null) return convertView;

        // ملء المعطيات
        h.imgIcone.setImageResource(e.getIconeResId());
        h.tvNom.setText(e.getNom());
        h.tvSpecialite.setText(e.getSpecialite());
        h.tvTarif.setText(e.getTarifFormate());

        // نقطة التوفر: خضراء إذا متوفر، حمراء إذا لا
        h.pastille.setBackgroundResource(e.isEstDisponible()
                ? R.drawable.pastille_verte
                : R.drawable.pastille_rouge);

        // القاعدة الشرطية: غير متوفر و السعر > 50 بالضبط
        if (!e.isEstDisponible() && e.getTarifHoraire() > 50) {
            convertView.setBackgroundColor(Color.parseColor("#E0E0E0")); // رمادي فاتح
            h.tvTarif.setTextColor(Color.RED);                            // أحمر
            h.tvTarif.setPaintFlags(h.tvTarif.getPaintFlags()
                    | Paint.STRIKE_THRU_TEXT_FLAG);                       // خط يشطب النص
        } else {
            // مهم: إعادة الأسلوب الافتراضي حتى لا تتأثر الصفوف المُعاد استعمالها
            convertView.setBackgroundColor(Color.TRANSPARENT);
            h.tvTarif.setTextColor(h.couleurTarifParDefaut);
            h.tvTarif.setPaintFlags(h.tvTarif.getPaintFlags()
                    & ~Paint.STRIKE_THRU_TEXT_FLAG);
        }

        return convertView;
    }
}