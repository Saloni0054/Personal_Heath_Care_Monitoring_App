package com.mountreachsolution.personalhealthcaremonitoringapp;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.MenuItem;
import android.widget.Toast;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.mountreachsolution.personalhealthcaremonitoringapp.MyBooking.MyBookingFragment;
import com.mountreachsolution.personalhealthcaremonitoringapp.ExerciseVideo.ExerciseVideoCategory.ExerciseVideoFragment;
import com.mountreachsolution.personalhealthcaremonitoringapp.MyProfile.MyProfileFragment;
import com.mountreachsolution.personalhealthcaremonitoringapp.OngoingMedicineandHistory.OngoingMedicineandHistoryFragment;
import com.mountreachsolution.personalhealthcaremonitoringapp.RequestForDiet.RequestForDietFragment;

public class HomeActivity extends AppCompatActivity implements BottomNavigationView.OnNavigationItemSelectedListener {

    BottomNavigationView bottomNavigationView;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        setTitle("Personal Healthcare Monitoring App");

        preferences = PreferenceManager.getDefaultSharedPreferences(HomeActivity.this);
        editor = preferences.edit();

        Toast.makeText(HomeActivity.this, "" + preferences.getString("username", ""), Toast.LENGTH_SHORT).show();

        SharedPreferences prefs = getSharedPreferences("prefs", MODE_PRIVATE);
        boolean firsttime = prefs.getBoolean("firsttime", true);

        if (firsttime) {
            welcome();
        }

        bottomNavigationView = findViewById(R.id.bottomNavigationView);

        bottomNavigationView.setOnNavigationItemSelectedListener(this);
        bottomNavigationView.setSelectedItemId(R.id.menu_home_my_exercise);
    }

    private void welcome() {
        AlertDialog.Builder ad = new AlertDialog.Builder(HomeActivity.this);
        ad.setTitle("Personal Healthcare Monitoring App");
        ad.setMessage("Welcome to Personal Healthcare Monitoring App");
        ad.setPositiveButton("Thank you", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        }).create().show();

        SharedPreferences preferences = getSharedPreferences("prefs", MODE_PRIVATE);
        SharedPreferences.Editor editor = preferences.edit();
        editor.putBoolean("firsttime", false);
        editor.apply();

    }

    ExerciseVideoFragment exerciseVideoFragment = new ExerciseVideoFragment();
    RequestForDietFragment requestForDietFragment = new RequestForDietFragment();
    MyBookingFragment appointDrFragment = new MyBookingFragment();
    OngoingMedicineandHistoryFragment ongoingMedicineandHistoryFragment = new OngoingMedicineandHistoryFragment();
    MyProfileFragment myProfileFragment = new MyProfileFragment();

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.menu_home_my_exercise)
        {
            getSupportFragmentManager().beginTransaction().replace(R.id.flFragment, exerciseVideoFragment).commit();
            return true;
        }
        else if (item.getItemId() == R.id.menu_home_diet)
        {
            getSupportFragmentManager().beginTransaction().replace(R.id.flFragment, requestForDietFragment).commit();
            return true;
        }
        else if (item.getItemId() == R.id.menu_appoint_dr)
        {
            getSupportFragmentManager().beginTransaction().replace(R.id.flFragment, appointDrFragment).commit();
            return true;
        }

        else if (item.getItemId() == R.id.menu_home_view_ongoningmedicineandhistory)
        {
            getSupportFragmentManager().beginTransaction().replace(R.id.flFragment, ongoingMedicineandHistoryFragment).commit();
            return true;
        }


        else if (item.getItemId() == R.id.menu_home_my_profile)
        {

            getSupportFragmentManager().beginTransaction().replace(R.id.flFragment, myProfileFragment).commit();
            return true;
        }

        return false;
    }

    @Override
    public void onBackPressed() {
        logout();
    }

    private void logout() {
        AlertDialog.Builder ad = new AlertDialog.Builder(HomeActivity.this);
        ad.setTitle("Personal Healthcare Monitoring App");
        ad.setMessage("Are you sure you want to logout");
        ad.setPositiveButton("Cancel", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.cancel();
            }
        });
        ad.setNegativeButton("Logout", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Intent intent = new Intent(HomeActivity.this, LoginActivity.class);
                startActivity(intent);
                editor.putBoolean("isLogin", false).commit();
                finish();

            }
        }).create().show();
    }
}