package com.mountreachsolution.personalhealthcaremonitoringapp.Admin.Exercise;

import androidx.appcompat.app.AppCompatActivity;

import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.provider.MediaStore;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.textfield.TextInputEditText;
import com.mountreachsolution.personalhealthcaremonitoringapp.Comman.Urls;
import com.mountreachsolution.personalhealthcaremonitoringapp.R;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class AddExcerciseActivity extends AppCompatActivity {

    TextInputEditText tie_add_exercise_title, tie_exercise_video_url;
    Button btn_add_exercise;
    ProgressDialog progressDialog;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_excercise);
        
        setTitle("Add Exercise");

        preferences = PreferenceManager.getDefaultSharedPreferences(this);
        editor = preferences.edit();

        tie_add_exercise_title = findViewById(R.id.tie_add_exercise_title);
        tie_exercise_video_url = findViewById(R.id.tie_exercise_video_url);
        btn_add_exercise = findViewById(R.id.btn_add_exercise);

        btn_add_exercise.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (tie_add_exercise_title.getText().toString().isEmpty()) {
                    tie_add_exercise_title.setError("Please Enter Your Exercise Title");
                }
                else if (tie_exercise_video_url.getText().toString().isEmpty()) {
                    tie_exercise_video_url.
                            setError("Please Enter Your Video URL");
                }
                else {

                    progressDialog = new ProgressDialog(AddExcerciseActivity.this);
                    progressDialog.setTitle("Adding Exercise");
                    progressDialog.setCancelable(false);
                    progressDialog.setCanceledOnTouchOutside(true);
                    progressDialog.setMessage("Please Wait...");
                    progressDialog.show();
                    AddWorker();
                }
            }

        });
    }
    
    private void AddWorker() {
        StringRequest stringRequest = new StringRequest(Request.Method.POST, Urls.urladdExercise,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {

                        try {
                            JSONObject obj = new JSONObject(response);
                            String success = obj.getString("success");

                            if (success.equals("1"))
                            {
                                startActivity(new Intent(AddExcerciseActivity.this,
                                        ViewExerciseImageandCategoryActivity.class));
                            }else {
                                String message = obj.getString("message");
                                Toast.makeText(AddExcerciseActivity.this, response,Toast.LENGTH_SHORT).show();
                                progressDialog.dismiss();
                            }

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(AddExcerciseActivity.this,error.toString(),Toast.LENGTH_SHORT).show();
                        progressDialog.dismiss();
                    }
                }){
            @Override
            protected Map<String,String> getParams(){
                Map<String,String> params = new HashMap<String, String>();
                params.put("category_id", preferences.getString("category_id",""));
                params.put("exercise_title", tie_add_exercise_title.getText().toString());
                params.put("exercise_video_url", tie_exercise_video_url.getText().toString());
                return params;
            }
        };

        stringRequest.setRetryPolicy(new DefaultRetryPolicy(20 * 1000, 1, 1.0f));
        RequestQueue requestQueue = Volley.newRequestQueue(AddExcerciseActivity.this);
        requestQueue.add(stringRequest);
    }

}