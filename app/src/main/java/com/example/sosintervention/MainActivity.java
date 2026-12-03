package com.example.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.widget.CheckBox;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

/**
 * النشاط 1 : دليل الخبراء
 */
public class MainActivity extends AppCompatActivity {

    // مفاتيح putExtra مسبوقة بالأحرف الأولى للاسم (YB = Yahya Bellil)
    public static final String YB_EXPERT_NOM = "YB_EXPERT_NOM";
    public static final String YB_EXPERT_SPECIALITE = "YB_EXPERT_SPECIALITE";
    public static final String YB_EXPERT_TARIF = "YB_EXPERT_TARIF";
    public static final String YB_EXPERT_TELEPHONE = "YB_EXPERT_TELEPHONE";
    public static final String YB_EXPERT_EMAIL = "YB_EXPERT_EMAIL";
    public static final String YB_EXPERT_LATITUDE = "YB_EXPERT_LATITUDE";
    public static final String YB_EXPERT_LONGITUDE = "YB_EXPERT_LONGITUDE";
    public static final String YB_EXPERT_DISPONIBLE = "YB_EXPERT_DISPONIBLE";
    public static final String YB_EXPERT_ICONE = "YB_EXPERT_ICONE";
    public static final String YB_EXPERT_POSITION = "YB_EXPERT_POSITION";
    public static final String YB_EXPERT_TOTAL = "YB_EXPERT_TOTAL";

    private ArrayList<Expert> tousLesExperts; // القائمة الكاملة في الذاكرة
    private ExpertAdapter adapter;            // محوّل واحد فقط طوال عمر النشاط

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        CheckBox cbDisponibles = findViewById(R.id.cbDisponibles);
        ListView listView = findViewById(R.id.listExperts);

        // تحميل 12 خبيرا على الأقل عند التشغيل
        tousLesExperts = chargerExperts();

        // ننشئ المحوّل مرة واحدة فقط بنسخة من القائمة (القائمة المعروضة)
        adapter = new ExpertAdapter(this, new ArrayList<>(tousLesExperts));
        listView.setAdapter(adapter);

        // الفلتر الديناميكي: تحديث نفس المحوّل دون إنشاء نسخة جديدة
        cbDisponibles.setOnCheckedChangeListener((buttonView, isChecked) ->
                appliquerFiltre(isChecked));

        // النقر على صف => فتح DetailActivity بواسطة Intent صريح
        listView.setOnItemClickListener((parent, view, position, id) -> {
            Expert e = adapter.getItem(position); // الخبير من القائمة المعروضة حاليا
            if (e == null) return;

            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra(YB_EXPERT_NOM, e.getNom());
            intent.putExtra(YB_EXPERT_SPECIALITE, e.getSpecialite());
            intent.putExtra(YB_EXPERT_TARIF, e.getTarifHoraire());
            intent.putExtra(YB_EXPERT_TELEPHONE, e.getTelephone());
            intent.putExtra(YB_EXPERT_EMAIL, e.getEmail());
            intent.putExtra(YB_EXPERT_LATITUDE, e.getLatitude());
            intent.putExtra(YB_EXPERT_LONGITUDE, e.getLongitude());
            intent.putExtra(YB_EXPERT_DISPONIBLE, e.isEstDisponible());
            intent.putExtra(YB_EXPERT_ICONE, e.getIconeResId());
            intent.putExtra(YB_EXPERT_POSITION, position);          // الترتيب في القائمة المعروضة
            intent.putExtra(YB_EXPERT_TOTAL, adapter.getCount());   // عدد العناصر المعروضة
            startActivity(intent);
        });
    }

    /** تحديث القائمة على نفس المحوّل (بدون new ExpertAdapter) */
    private void appliquerFiltre(boolean seulementDisponibles) {
        adapter.setNotifyOnChange(false); // لتفادي عدة تحديثات متتالية
        adapter.clear();
        for (Expert e : tousLesExperts) {
            if (!seulementDisponibles || e.isEstDisponible()) {
                adapter.add(e);
            }
        }
        adapter.notifyDataSetChanged();   // تحديث واحد في النهاية
        adapter.setNotifyOnChange(true);
    }

    /** إنشاء قائمة الخبراء (12 خبيرا: متوفرون وغير متوفرين) */
    private ArrayList<Expert> chargerExperts() {
        ArrayList<Expert> l = new ArrayList<>();
        l.add(new Expert("Ali Ben Salah", "Plombier", 40, "+21620111222",
                "ali.bensalah@sos.tn", 36.8065, 10.1815, true, R.drawable.ic_plombier));
        l.add(new Expert("Mohamed Trabelsi", "Serrurier", 55, "+21621222333",
                "m.trabelsi@sos.tn", 36.8190, 10.1658, false, R.drawable.ic_serrurier));
        l.add(new Expert("Sami Gharbi", "Réparateur de machine à café", 60, "+21622333444",
                "sami.gharbi@sos.tn", 36.8442, 10.2010, true, R.drawable.ic_cafe));
        l.add(new Expert("Karim Jlassi", "Réparateur Telecom", 45, "+21623444555",
                "karim.jlassi@sos.tn", 36.7948, 10.1432, true, R.drawable.ic_telecom));
        l.add(new Expert("Hichem Mansouri", "Électricien", 50, "+21624555666",
                "h.mansouri@sos.tn", 36.8328, 10.2310, false, R.drawable.ic_electricien));
        l.add(new Expert("Walid Khelifi", "Plombier", 65, "+21625666777",
                "walid.khelifi@sos.tn", 36.8601, 10.1950, false, R.drawable.ic_plombier));
        l.add(new Expert("Nabil Hammami", "Serrurier", 35, "+21626777888",
                "nabil.hammami@sos.tn", 36.7870, 10.1700, true, R.drawable.ic_serrurier));
        l.add(new Expert("Fares Bouazizi", "Électricien", 70, "+21627888999",
                "fares.bouazizi@sos.tn", 36.8500, 10.2700, true, R.drawable.ic_electricien));
        l.add(new Expert("Anis Chebbi", "Réparateur Telecom", 52, "+21628999000",
                "anis.chebbi@sos.tn", 36.8120, 10.0980, false, R.drawable.ic_telecom));
        l.add(new Expert("Mehdi Zouari", "Réparateur de machine à café", 48, "+21629000111",
                "mehdi.zouari@sos.tn", 36.8750, 10.3300, false, R.drawable.ic_cafe));
        l.add(new Expert("Rami Dridi", "Plombier", 30, "+21650123456",
                "rami.dridi@sos.tn", 36.8930, 10.1860, true, R.drawable.ic_plombier));
        l.add(new Expert("Slim Ayari", "Serrurier", 75, "+21651234567",
                "slim.ayari@sos.tn", 36.7600, 10.2200, false, R.drawable.ic_serrurier));
        return l;
    }
}