package com.mountreachsolution.personalhealthcaremonitoringapp.Admin;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.textfield.TextInputEditText;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.mountreachsolution.personalhealthcaremonitoringapp.Comman.Urls;
import com.mountreachsolution.personalhealthcaremonitoringapp.Doctor.LoginDoctorActivity;
import com.mountreachsolution.personalhealthcaremonitoringapp.LoginActivity;
import com.mountreachsolution.personalhealthcaremonitoringapp.R;

import org.json.JSONException;
import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class LoginAdminActivity extends AppCompatActivity {

    EditText edt_username;
    TextInputEditText edt_password;
    TextView tv_login_doctor_login;
    Button btn_login;
    ProgressBar progress;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    boolean doubletap = false;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_admin);
        preferences = PreferenceManager.getDefaultSharedPreferences(this);
        editor = preferences.edit();

        if (preferences.getBoolean("isAdminLogin", false)) {
            Intent intent = new Intent(LoginAdminActivity.this, HomeAdminActivity.class);
            startActivity(intent);
        }

        edt_username = findViewById(R.id.edt_username);
        edt_password = findViewById(R.id.edt_password);
        btn_login = findViewById(R.id.btn_login);
        progress = findViewById(R.id.progress);
        tv_login_doctor_login = findViewById(R.id.tv_login_doctor_login);

        edt_password.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                if (edt_password.getText().toString().length() > 4)
                {
                    Drawable imageView =   getDrawable(R.drawable.visibility_on);
                    imageView.setVisible(true,true);
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });


        btn_login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if (edt_username.getText().toString().isEmpty())
                {
                    edt_username.setError("Please Enter Valid Username");
                }
                else if (edt_password.getText().toString().isEmpty())
                {
                    edt_password.setError("Please Enter Valid Password");
                }
                else
                {
                    login();
                }
            }
        });


        tv_login_doctor_login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(LoginAdminActivity.this, LoginDoctorActivity.class));
            }
        });
    }

    private void login()
    {
        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("username",edt_username.getText().toString());
        params.put("password",edt_password.getText().toString());

        client.post(Urls.urlLoginAdmin,params,new JsonHttpResponseHandler() {

            @Override
            public void onStart() {
                progress.setVisibility(View.VISIBLE);
                super.onStart();
            }

            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
                progress.setVisibility(View.GONE);

                try {
                    editor.putString("username",edt_username.getText().toString()).commit();
                    String aa = response.getString("success");
                    if (aa.equals("1"))
                    {
//                        Toast.makeText(LoginActivity.this, ""+id+""+category_type+""+restaurant_name, Toast.LENGTH_SHORT).show();
                        editor.putBoolean("isAdminLogin", true).commit();
                        editor.putString("username",edt_username.getText().toString()).commit();

//                        Toast.makeText(LoginActivity.this, "Login Successfully Done", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(LoginAdminActivity.this, HomeAdminActivity.class));
                        finish();
                    }
                    else
                    {
                        Toast.makeText(LoginAdminActivity.this, "Incorrect Username or Password", Toast.LENGTH_SHORT).show();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(LoginAdminActivity.this, "Could Not Connect", Toast.LENGTH_SHORT).show();
            }
        });

    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        Intent intent = new Intent(LoginAdminActivity.this,LoginActivity.class);
        startActivity(intent);
        finish();
    }
}