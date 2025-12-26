package com.mountreachsolution.personalhealthcaremonitoringapp.Admin;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;

import com.mountreachsolution.personalhealthcaremonitoringapp.Admin.Appointment.ViewAppointmentActivity;
import com.mountreachsolution.personalhealthcaremonitoringapp.Admin.Dr.AddDrActivity;
import com.mountreachsolution.personalhealthcaremonitoringapp.Admin.Exercise.AddExcerciseActivity;
import com.mountreachsolution.personalhealthcaremonitoringapp.Admin.Exercise.ViewExerciseImageandCategoryActivity;
import com.mountreachsolution.personalhealthcaremonitoringapp.Admin.Patient.ViewPatientActivity;
import com.mountreachsolution.personalhealthcaremonitoringapp.R;

public class HomeAdminActivity extends AppCompatActivity {

    CardView cardView11, cardView22, cardView33, cardView44;
    boolean doubletap = false;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home_admin);

        setTitle("Admin App");
        preferences = PreferenceManager.getDefaultSharedPreferences(this);
        editor = preferences.edit();
        SharedPreferences sharedPreferences = getSharedPreferences("prefs", MODE_PRIVATE);
        boolean firsttime = sharedPreferences.getBoolean("firsttime", true);

        if (firsttime) {
            welcome();
        }

        cardView11 = findViewById(R.id.cardview11);
        cardView22 = findViewById(R.id.cardview22);
        cardView33 = findViewById(R.id.cardview33);
        cardView44 = findViewById(R.id.cardview44);

        cardView11.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(HomeAdminActivity.this, AddDrActivity.class));
            }
        });

        cardView22.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                startActivity(new Intent(HomeAdminActivity.this, ViewPatientActivity.class));

            }
        });

        cardView33.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(HomeAdminActivity.this, ViewAppointmentActivity.class));
            }
        });

        cardView44.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                startActivity(new Intent(HomeAdminActivity.this, ViewExerciseImageandCategoryActivity.class));

            }
        });

    }

    private void welcome() {
        AlertDialog.Builder ad = new AlertDialog.Builder(this);
        ad.setTitle("Admin App");
        ad.setMessage("Welcome to Personal Healthcare Monitoring App");
        ad.setPositiveButton("OK", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        }).create().show();

        SharedPreferences sharedPreferences = getSharedPreferences("prefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putBoolean("firsttime", false);
        editor.apply();
    }

    public void logout() {
        AlertDialog.Builder ad = new AlertDialog.Builder(this);
        ad.setTitle("Logout");
        ad.setMessage("Are you sure for logout");
        ad.setPositiveButton("Cancel", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });
        ad.setNegativeButton("Logout", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                editor.putBoolean("isAdminLogin", false).commit();
                startActivity(new Intent(HomeAdminActivity.this, LoginAdminActivity.class));

            }
        }).create().show();
    }

    @Override
    public void onBackPressed() {
        logout();
    }
}