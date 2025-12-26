package com.mountreachsolution.personalhealthcaremonitoringapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.mountreachsolution.personalhealthcaremonitoringapp.Admin.LoginAdminActivity;
import com.mountreachsolution.personalhealthcaremonitoringapp.Comman.Urls;

import org.json.JSONException;
import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class LoginActivity extends AppCompatActivity {

    TextView tv_login_as_admin;
    EditText et_username, et_password;
    Button btn_login,btn_register,btn_final_login ;
    boolean doubletap = false;

    ProgressBar progress;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        preferences = PreferenceManager.getDefaultSharedPreferences(this);
        editor = preferences.edit();

        if (preferences.getBoolean("isLogin", false)) {
            Intent intent = new Intent(LoginActivity.this, HomeActivity.class);
            startActivity(intent);
        }

        // id initalization?."
        tv_login_as_admin = findViewById(R.id.tv_login_admin_login);
        btn_login = findViewById(R.id.btn_login);
        btn_register = findViewById(R.id.btn_sign_up);
        et_username = findViewById(R.id.et_username);
        et_password = findViewById(R.id.et_login_password);
        btn_final_login = findViewById(R.id.btn_final_login);

        btn_register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoginActivity.this, RegistrationActivity.class);
                startActivity(intent);
                finish();
            }
        });

        tv_login_as_admin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoginActivity.this, LoginAdminActivity.class);
                startActivity(intent);
                finish();
            }
        });

        btn_final_login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (et_username.getText().toString().isEmpty()) {
                    et_username.setError("Please Enter Your Username");
                } else if (et_username.getText().toString().length() <= 8) {
                    et_username.setError("Username Must Be Greater Than 8");
                } else if (et_password.getText().toString().isEmpty()) {
                    et_password.setError("Please Enter Your Password");
                } else if (et_password.getText().toString().length() <= 8) {
                    et_password.setError("Password Must Be Greater Than 8");
                } else {
                    checkLoginUser();
                }
            }
        });
    }

    private void checkLoginUser() {
        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("username", et_username.getText().toString());
        params.put("password", et_password.getText().toString());
        client.post(Urls.urlLoginUser, params, new JsonHttpResponseHandler() {
            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
                try {
                    String id = response.getString("id");
                    String aa = response.getString("success");
                    if (aa.equals("1")) {
                        editor.putString("customer_id",id).commit();
                        Toast.makeText(LoginActivity.this, "Login Successfully Done", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(LoginActivity.this, HomeActivity.class));
                        editor.putBoolean("isLogin", true).commit();
                        editor.putString("username", et_username.getText().toString()).commit();
                        finish();
                    } else {
                        Toast.makeText(LoginActivity.this, "Incorrect Username or Password", Toast.LENGTH_SHORT).show();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(LoginActivity.this, "Colud Not Connect", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onBackPressed() {
        if (doubletap) {
            super.onBackPressed();
        } else {
            Toast.makeText(this, "Press Again,to exit the app", Toast.LENGTH_SHORT).show();
            doubletap = true;
            Handler handler = new Handler();
            handler.postDelayed(new Runnable() {
                @Override
                public void run() {
                    doubletap = false;
                }
            }, 3000);
        }
    }
}