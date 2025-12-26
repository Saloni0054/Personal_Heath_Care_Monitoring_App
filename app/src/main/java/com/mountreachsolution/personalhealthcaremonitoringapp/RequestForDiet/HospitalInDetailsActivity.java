package com.mountreachsolution.personalhealthcaremonitoringapp.RequestForDiet;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.mountreachsolution.personalhealthcaremonitoringapp.Comman.Urls;
import com.mountreachsolution.personalhealthcaremonitoringapp.R;
import com.squareup.picasso.Picasso;

public class HospitalInDetailsActivity extends AppCompatActivity {
    
    TextView tv_hospital_name,tv_hospital_mobile_no,tv_hospital_email_id,tv_hospital_address,tv_hospital_country,
            tv_hospital_state,tv_hospital_city,tv_hospital_qualification,tv_hospital_specialist,tv_hospital_achievement;

    ImageView img_hospital;

    String str_hospital_id,str_hospital_name,str_hospital_mobile_no,str_hospital_email_id,str_hospital_address,str_hospital_country,
            str_hospital_state,str_hospital_city,str_hospital_qualification,str_hospital_specialist,str_hospital_achievement;

    AppCompatButton btn_fixed_appointment;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hospital_in_details);
        preferences = PreferenceManager.getDefaultSharedPreferences(HospitalInDetailsActivity.this);
        editor = preferences.edit();

        img_hospital = findViewById(R.id.img_hospital_details_profile);
        tv_hospital_name = findViewById(R.id.txt_hospital_details_hospital_name);
        tv_hospital_mobile_no = findViewById(R.id.txt_hospital_details_hospital_mobile_no_);
        tv_hospital_email_id = findViewById(R.id.txt_hospital_details_hospital_email_id);
        tv_hospital_address = findViewById(R.id.txt_hospital_details_hospital_address);
        tv_hospital_country = findViewById(R.id.txt_hospital_details_hospital_country);
        tv_hospital_state = findViewById(R.id.txt_hospital_details_hospital_state);
        tv_hospital_city = findViewById(R.id.txt_hospital_details_hospital_city);
        tv_hospital_qualification = findViewById(R.id.txt_hospital_details_hospital_qualification);
        tv_hospital_specialist = findViewById(R.id.txt_hospital_details_hospital_specialist);
        tv_hospital_achievement = findViewById(R.id.txt_hospital_details_hospital_achievemet);

        btn_fixed_appointment = findViewById(R.id.btn_nutriotion_in_details_fixed_appointment);

        str_hospital_name = preferences.getString("hospital_name","");
        Toast.makeText(this, ""+str_hospital_name, Toast.LENGTH_SHORT).show();
        str_hospital_mobile_no = preferences.getString("hospital_mobile_no","");
        str_hospital_email_id = preferences.getString("hospital_email_id","");
        str_hospital_address = preferences.getString("hospital_address","");
        str_hospital_country = preferences.getString("hospital_country","");
        str_hospital_state = preferences.getString("hospital_state","");
        str_hospital_city = preferences.getString("hospital_city","");
        str_hospital_qualification = preferences.getString("hospital_qualification","");
        str_hospital_specialist = preferences.getString("hospital_specialist","");
        str_hospital_achievement = preferences.getString("hospital_achievement","");

        setTitle(str_hospital_name);

        Picasso.get().load(Urls.OnlineImageAddress+""+preferences.getString("hospital_image",""))
                .error(R.drawable.image_not_load).into(img_hospital);

        tv_hospital_name.setText(str_hospital_name);
        tv_hospital_mobile_no.setText(str_hospital_mobile_no);
        tv_hospital_email_id.setText(str_hospital_email_id);
        tv_hospital_address.setText(str_hospital_address);
        tv_hospital_country.setText(str_hospital_country);
        tv_hospital_state.setText(str_hospital_state);
        tv_hospital_city.setText(str_hospital_city);
        tv_hospital_qualification.setText(str_hospital_qualification);
        tv_hospital_specialist.setText(str_hospital_specialist);
        tv_hospital_achievement.setText(str_hospital_achievement);

        btn_fixed_appointment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(HospitalInDetailsActivity.this,FixedAppointmentActivity.class);
                intent.putExtra("hospital_id",preferences.getString("id",""));
                intent.putExtra("hospital_name",tv_hospital_name.getText().toString());
                intent.putExtra("hospital_address",tv_hospital_address.getText().toString());
                intent.putExtra("hospital_qualification",tv_hospital_qualification.getText().toString());
                intent.putExtra("hospital_specialist",tv_hospital_specialist.getText().toString());
                intent.putExtra("hospital_city",tv_hospital_city.getText().toString());
                Toast.makeText(HospitalInDetailsActivity.this, ""+preferences.getString("nutriotion_id",""), Toast.LENGTH_SHORT).show();
                startActivity(intent);

            }
        });

    }
}