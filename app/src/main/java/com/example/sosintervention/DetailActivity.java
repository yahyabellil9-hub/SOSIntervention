package com.example.sosintervention;


import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

/**
 * النشاط 2 : بطاقة التدخل (تفاصيل الخبير)
 */
public class DetailActivity extends AppCompatActivity {

    private String nom, specialite, telephone, email;
    private double tarif, latitude, longitude;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true); // زر الرجوع
        }

        // استرجاع المعطيات المرسلة من MainActivity
        Intent in = getIntent();
        nom = in.getStringExtra(MainActivity.YB_EXPERT_NOM);
        specialite = in.getStringExtra(MainActivity.YB_EXPERT_SPECIALITE);
        telephone = in.getStringExtra(MainActivity.YB_EXPERT_TELEPHONE);
        email = in.getStringExtra(MainActivity.YB_EXPERT_EMAIL);
        tarif = in.getDoubleExtra(MainActivity.YB_EXPERT_TARIF, 0);
        latitude = in.getDoubleExtra(MainActivity.YB_EXPERT_LATITUDE, 0);
        longitude = in.getDoubleExtra(MainActivity.YB_EXPERT_LONGITUDE, 0);
        boolean dispo = in.getBooleanExtra(MainActivity.YB_EXPERT_DISPONIBLE, false);
        int icone = in.getIntExtra(MainActivity.YB_EXPERT_ICONE, R.drawable.ic_plombier);
        int position = in.getIntExtra(MainActivity.YB_EXPERT_POSITION, 0);
        int total = in.getIntExtra(MainActivity.YB_EXPERT_TOTAL, 0);

        // ربط الواجهة
        ImageView imgIcone = findViewById(R.id.imgIconeDetail);
        TextView tvRang = findViewById(R.id.tvRang);
        TextView tvNom = findViewById(R.id.tvNomDetail);
        TextView tvSpecialite = findViewById(R.id.tvSpecialiteDetail);
        TextView tvTarif = findViewById(R.id.tvTarifDetail);
        TextView tvTel = findViewById(R.id.tvTelDetail);
        TextView tvEmail = findViewById(R.id.tvEmailDetail);
        TextView tvCoord = findViewById(R.id.tvCoordDetail);
        TextView tvDispo = findViewById(R.id.tvDispoDetail);

        imgIcone.setImageResource(icone);
        // الترتيب يبدأ من 0 لذلك نضيف 1 : "Intervenant n°4 sur 12"
        tvRang.setText(String.format(Locale.getDefault(),
                "Intervenant n°%d sur %d", position + 1, total));
        tvNom.setText(nom);
        tvSpecialite.setText(specialite);
        tvTarif.setText(String.format(Locale.getDefault(), "Tarif : %.1f DT/h", tarif));
        tvTel.setText("Téléphone : " + telephone);
        tvEmail.setText("Email : " + email);
        tvCoord.setText(String.format(Locale.US, "GPS : %.4f, %.4f", latitude, longitude));
        tvDispo.setText(dispo ? "● Disponible" : "● Indisponible");
        tvDispo.setTextColor(dispo ? 0xFF2E7D32 : 0xFFC62828);

        Button btnAppeler = findViewById(R.id.btnAppeler);
        Button btnLocaliser = findViewById(R.id.btnLocaliser);
        Button btnDevis = findViewById(R.id.btnDevis);

        btnAppeler.setOnClickListener(v -> appeler());
        btnLocaliser.setOnClickListener(v -> localiser());
        btnDevis.setOnClickListener(v -> demanderDevis());
    }

    /** الاتصال: يفتح تطبيق الهاتف والرقم مكتوب مسبقا */
    private void appeler() {
        Intent intent = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + telephone));
        lancerIntentSecurise(intent, "Aucune application d'appel n'est disponible.");
    }

    /** تحديد الموقع: يفتح تطبيق الخرائط على إحداثيات الخبير */
    private void localiser() {
        Uri uri = Uri.parse("geo:" + latitude + "," + longitude
                + "?q=" + latitude + "," + longitude + "(" + Uri.encode(nom) + ")");
        Intent intent = new Intent(Intent.ACTION_VIEW, uri);
        lancerIntentSecurise(intent, "Aucune application de cartographie n'est disponible.");
    }

    /** طلب عرض سعر: يفتح تطبيق البريد برسالة جاهزة */
    private void demanderDevis() {
        Intent intent = new Intent(Intent.ACTION_SENDTO);
        intent.setData(Uri.parse("mailto:")); // فقط تطبيقات البريد
        intent.putExtra(Intent.EXTRA_EMAIL, new String[]{email});
        intent.putExtra(Intent.EXTRA_SUBJECT, "Demande de devis - " + specialite);
        // الرسالة يجب أن تنتهي باسم ولقب الطالب كاملين (التوقيع)
        String corps = "Bonjour " + nom + ",\n\n"
                + "Je souhaiterais obtenir un devis pour une intervention en tant que "
                + specialite + ".\n\n"
                + "Cordialement,\n"
                + "Yahya Bellil";
        intent.putExtra(Intent.EXTRA_TEXT, corps);
        lancerIntentSecurise(intent, "Aucune application de messagerie n'est disponible.");
    }

    /**
     * تأمين الـ Intent الضمني: التحقق من وجود تطبيق قادر على تنفيذه
     * قبل استدعاء startActivity، وإلا نعرض Toast واضحا
     */
    private void lancerIntentSecurise(Intent intent, String messageErreur) {
        if (intent.resolveActivity(getPackageManager()) != null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, messageErreur, Toast.LENGTH_LONG).show();
        }
    }

    // زر الرجوع في شريط الأدوات
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}