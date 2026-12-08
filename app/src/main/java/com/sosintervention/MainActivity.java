package com.sosintervention;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SwitchCompat;

import java.util.ArrayList;

// الصفحة الرئيسية تحمل 12 خبير وتعمل الفلتر بلا Adapter جديد.
public class MainActivity extends AppCompatActivity {
    private final ArrayList<Expert> tousLesExperts=new ArrayList<>();
    private final ArrayList<Expert> expertsAffiches=new ArrayList<>();
    private ExpertAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        chargerExperts();
        expertsAffiches.addAll(tousLesExperts);

        ListView listExperts=findViewById(R.id.listExperts);
        SwitchCompat switchDispo=findViewById(R.id.switchDispo);
        adapter=new ExpertAdapter(this, expertsAffiches);
        listExperts.setAdapter(adapter);

        // الفلتر يعدل نفس القائمة وينبه Adapter الوحيد.
        switchDispo.setOnCheckedChangeListener((buttonView, isChecked) -> {
            expertsAffiches.clear();
            if (isChecked) {
                for (Expert expert : tousLesExperts) {
                    if (expert.isEstDisponible()) {
                        expertsAffiches.add(expert);
                    }
                }
            } else {
                expertsAffiches.addAll(tousLesExperts);
            }
            adapter.notifyDataSetChanged();
        });

        listExperts.setOnItemClickListener((parent, view, position, id) -> {
            Expert expert=expertsAffiches.get(position);
            Intent intent=new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra("AB_EXPERT_NOM", expert.getNom());
            intent.putExtra("AB_EXPERT_SPECIALITE", expert.getSpecialite());
            intent.putExtra("AB_EXPERT_TARIF", expert.getTarifHoraire());
            intent.putExtra("AB_EXPERT_TELEPHONE", expert.getTelephone());
            intent.putExtra("AB_EXPERT_EMAIL", expert.getEmail());
            intent.putExtra("AB_EXPERT_LATITUDE", expert.getLatitude());
            intent.putExtra("AB_EXPERT_LONGITUDE", expert.getLongitude());
            intent.putExtra("AB_EXPERT_DISPO", expert.isEstDisponible());
            intent.putExtra("AB_EXPERT_ICONE", expert.getIconeResId());
            intent.putExtra("AB_EXPERT_RANG", position + 1);
            intent.putExtra("AB_EXPERT_TOTAL", expertsAffiches.size());
            startActivity(intent);
        });
    }

    // هاذي 12 خبير موزعين على 8 متوفرين و4 مش متوفرين.
    private void chargerExperts() {
        tousLesExperts.clear();
        tousLesExperts.add(new Expert("Ahmed Ben Ali", "Plombier", 45,
                "21620111222", "ahmed.benali@mail.tn", 36.8065, 10.1815, true, R.drawable.ic_plombier));
        tousLesExperts.add(new Expert("Mohamed Trabelsi", "Electricien", 55,
                "21622123456", "mohamed.trabelsi@mail.tn", 36.8212, 10.1647, false, R.drawable.ic_electricien));
        tousLesExperts.add(new Expert("Sami Gharbi", "Serrurier", 50,
                "21623123478", "sami.gharbi@mail.tn", 36.7980, 10.1708, false, R.drawable.ic_serrurier));
        tousLesExperts.add(new Expert("Walid Jaziri", "Technicien telecom", 65,
                "21624112233", "walid.jaziri@mail.tn", 36.8127, 10.1955, true, R.drawable.ic_telecom));
        tousLesExperts.add(new Expert("Kamel Dridi", "Reparation appareils", 40,
                "21625123456", "kamel.dridi@mail.tn", 36.8341, 10.2073, true, R.drawable.ic_generic));
        tousLesExperts.add(new Expert("Yassine Marzouki", "Plombier", 75,
                "21626112233", "yassine.marzouki@mail.tn", 36.7754, 10.1842, false, R.drawable.ic_plombier));
        tousLesExperts.add(new Expert("Fares Bouazizi", "Electricien", 60,
                "21628123456", "fares.bouazizi@mail.tn", 36.8516, 10.1512, true, R.drawable.ic_electricien));
        tousLesExperts.add(new Expert("Mehdi Hamdi", "Serrurier", 48,
                "21627111222", "mehdi.hamdi@mail.tn", 36.7895, 10.2270, true, R.drawable.ic_serrurier));
        tousLesExperts.add(new Expert("Imed Ayari", "Technicien cafe", 35,
                "21655123456", "imed.ayari@mail.tn", 36.8078, 10.2121, true, R.drawable.ic_cafe));
        tousLesExperts.add(new Expert("Nizar Kallel", "Reparation generale", 38,
                "21699123456", "nizar.kallel@mail.tn", 36.8662, 10.1891, false, R.drawable.ic_generic));
        tousLesExperts.add(new Expert("Houssem Chatti", "Electricien", 52,
                "21698123456", "houssem.chatti@mail.tn", 36.7522, 10.2471, true, R.drawable.ic_electricien));
        tousLesExperts.add(new Expert("Riadh Saidi", "Plombier", 42,
                "21696123456", "riadh.saidi@mail.tn", 36.8290, 10.1388, true, R.drawable.ic_plombier));
    }
}

