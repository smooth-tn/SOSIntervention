package com.sosintervention;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

// هاذي الصفحة تعرض معلومات الخبير وتنفذ 3 أفعال بسهولة.
public class DetailActivity extends AppCompatActivity {
    private String nom;
    private double tarif;
    private String telephone;
    private String email;
    private double latitude;
    private double longitude;
    private boolean disponible;
    private int icone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // نجيب كل المعلومات المبعوثة من القائمة.
        Bundle extras=getIntent().getExtras();
        if (extras==null) {
            finish();
            return;
        }

        nom=extras.getString("AB_EXPERT_NOM", "");
        tarif=extras.getDouble("AB_EXPERT_TARIF", 0);
        telephone=extras.getString("AB_EXPERT_TELEPHONE", "");
        email=extras.getString("AB_EXPERT_EMAIL", "");
        latitude=extras.getDouble("AB_EXPERT_LATITUDE", 36.8065);
        longitude=extras.getDouble("AB_EXPERT_LONGITUDE", 10.1815);
        disponible=extras.getBoolean("AB_EXPERT_DISPO", false);
        icone=extras.getInt("AB_EXPERT_ICONE", R.drawable.ic_generic);
        int rang=extras.getInt("AB_EXPERT_RANG", 1);
        int total=extras.getInt("AB_EXPERT_TOTAL", 1);

        afficherProfil(extras.getString("AB_EXPERT_SPECIALITE", ""), rang, total);

        // كل زر ينادي دالة بسيطة مرتبطة بفعل واحد.
        Button btnAppeler=findViewById(R.id.btnAppeler);
        Button btnLocaliser=findViewById(R.id.btnLocaliser);
        Button btnDevis=findViewById(R.id.btnDevis);

        btnAppeler.setOnClickListener(view -> appelerExpert());
        btnLocaliser.setOnClickListener(view -> localiserExpert());
        btnDevis.setOnClickListener(view -> demanderDevis());
    }

    // نحبسو عرض المعلومات في دالة وحدها باش الكود يكون واضح.
    private void afficherProfil(String specialite, int rang, int total) {
        ImageView imgDetail=findViewById(R.id.imgDetail);
        TextView txtNomDetail=findViewById(R.id.txtNomDetail);
        TextView txtRang=findViewById(R.id.txtRang);
        TextView txtSpec=findViewById(R.id.txtSpec);
        TextView txtTarifDetail=findViewById(R.id.txtTarifDetail);
        TextView txtDispoDetail=findViewById(R.id.txtDispoDetail);
        TextView txtTelDetail=findViewById(R.id.txtTelDetail);
        TextView txtEmailDetail=findViewById(R.id.txtEmailDetail);
        TextView txtGpsDetail=findViewById(R.id.txtGpsDetail);

        imgDetail.setImageResource(icone);
        txtNomDetail.setText(nom);
        txtRang.setText("Intervenant n°" + rang + " sur " + total);
        txtSpec.setText(specialite);
        txtTarifDetail.setText(String.format(Locale.FRANCE, "Tarif : %.0f DT/h", tarif));
        txtDispoDetail.setText(disponible ? "Disponible actuellement" : "Indisponible actuellement");
        txtTelDetail.setText("Telephone : +" + telephone);
        txtEmailDetail.setText("Email : " + email);
        txtGpsDetail.setText(String.format(Locale.FRANCE, "GPS : %.4f, %.4f", latitude, longitude));
    }

    // زر النداء يفتح واجهة الاتصال على رقم الخبير.
    private void appelerExpert() {
        Intent intent=new Intent(Intent.ACTION_DIAL);
        intent.setData(Uri.parse("tel:" + telephone));
        lancerIntent(intent);
    }

    // زر الموقع يستعمل geo ويعاود https كان ما فماش تطبيق.
    private void localiserExpert() {
        Uri geoUri=Uri.parse(String.format(Locale.US,
                "geo:%f,%f?q=%f,%f(%s)", latitude, longitude, latitude, longitude,
                Uri.encode(nom)));
        Intent intent=new Intent(Intent.ACTION_VIEW, geoUri);

        if (intent.resolveActivity(getPackageManager())==null) {
            Uri webUri=Uri.parse(String.format(Locale.US,
                    "https://www.google.com/maps?q=%f,%f", latitude, longitude));
            intent=new Intent(Intent.ACTION_VIEW, webUri);
        }
        lancerIntent(intent);
    }

    // زر Devis يبعت للميل بالموضوع والجسم والتوقيع الجديد.
    private void demanderDevis() {
        String sujet="Demande de devis - " + nom;
        String corps="Bonjour " + nom + ",\n\n"
                + "Je souhaite demander un devis pour une intervention urgente.\n"
                + "Merci de me contacter.\n\nMouhib Nefzi";
        Uri mailUri=Uri.parse("mailto:" + email
                + "?subject=" + Uri.encode(sujet)
                + "&body=" + Uri.encode(corps));
        Intent intent=new Intent(Intent.ACTION_SENDTO, mailUri);
        lancerIntent(intent);
    }

    // كل Intent يتفحص قبل التشغيل باش ما يصيرش crash.
    private void lancerIntent(Intent intent) {
        if (intent.resolveActivity(getPackageManager())!=null) {
            startActivity(intent);
        } else {
            Toast.makeText(this, "Ma najjamch ... ma famech application ...",
                    Toast.LENGTH_LONG).show();
        }
    }
}

