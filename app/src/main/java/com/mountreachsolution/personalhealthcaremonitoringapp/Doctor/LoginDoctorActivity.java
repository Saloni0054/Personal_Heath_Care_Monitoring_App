package com.mountreachsolution.personalhealthcaremonitoringapp.Doctor;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.google.android.material.textfield.TextInputEditText;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.mountreachsolution.personalhealthcaremonitoringapp.Admin.HomeAdminActivity;
import com.mountreachsolution.personalhealthcaremonitoringapp.Admin.LoginAdminActivity;
import com.mountreachsolution.personalhealthcaremonitoringapp.Comman.Urls;
import com.mountreachsolution.personalhealthcaremonitoringapp.LoginActivity;
import com.mountreachsolution.personalhealthcaremonitoringapp.R;

import org.json.JSONException;
import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class LoginDoctorActivity extends AppCompatActivity {

    TextInputEditText tie_username;
    TextInputEditText tie_password;
    Button btn_login;
    ProgressBar progress;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;
    boolean doubletap = false;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_doctor_login);

        setTitle("Doctor Login");
        preferences = PreferenceManager.getDefaultSharedPreferences(this);
        editor = preferences.edit();

        if (preferences.getBoolean("isDoctorLogin", false)) {
            Intent intent = new Intent(LoginDoctorActivity.this, HomeAdminActivity.class);
            startActivity(intent);
        }

        tie_username = findViewById(R.id.tie_login_username);
        tie_password = findViewById(R.id.tie_login_password);
        btn_login = findViewById(R.id.btn_login_login);
        progress = findViewById(R.id.progress);

        tie_password.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                if (tie_password.getText().toString().length() > 4) {
                    Drawable imageView = getDrawable(R.drawable.visibility_on);
                    imageView.setVisible(true, true);
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });


        btn_login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (tie_username.getText().toString().isEmpty()) {
                    tie_username.setError("Please Enter Valid Username");
                } else if (tie_password.getText().toString().isEmpty()) {
                    tie_password.setError("Please Enter Valid Password");
                } else {
                    login();
                }
            }
        });
    }

    private void login() {
        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("username", tie_username.getText().toString());
        params.put("password", tie_password.getText().toString());

        client.post(Urls.urlLoginDoctor, params, new JsonHttpResponseHandler() {

            @Override
            public void onStart() {
                progress.setVisibility(View.VISIBLE);
                super.onStart();
            }

            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
                progress.setVisibility(View.GONE);

                try {
                    editor.putString("username", tie_username.getText().toString()).commit();
                    String aa = response.getString("success");
                    String id = response.getString("id");
                    if (aa.equals("1")) {
//                        Toast.makeText(LoginActivity.this, ""+id+""+category_type+""+restaurant_name, Toast.LENGTH_SHORT).show();
                        editor.putBoolean("isDoctorLogin", true).commit();
                        editor.putString("id", id).commit();
                        editor.putString("username", tie_username.getText().toString()).commit();

//                        Toast.makeText(LoginActivity.this, "Login Successfully Done", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(LoginDoctorActivity.this, HomeDoctorActivity.class));
                        finish();
                    } else {
                        Toast.makeText(LoginDoctorActivity.this, "Incorrect Username or Password", Toast.LENGTH_SHORT).show();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(LoginDoctorActivity.this, "Could Not Connect", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent intent = new Intent(LoginDoctorActivity.this, LoginActivity.class);
        startActivity(intent);
        finish();
    }
}