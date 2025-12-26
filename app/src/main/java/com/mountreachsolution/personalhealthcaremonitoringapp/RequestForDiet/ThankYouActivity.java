package com.mountreachsolution.personalhealthcaremonitoringapp.RequestForDiet;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import com.mountreachsolution.personalhealthcaremonitoringapp.HomeActivity;
import com.mountreachsolution.personalhealthcaremonitoringapp.R;

public class ThankYouActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_thank_you);

        Handler handler = new Handler();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent i = new Intent(ThankYouActivity.this, HomeActivity.class);
                startActivity(i);
                finish();
            }
        },2000);
    }
}