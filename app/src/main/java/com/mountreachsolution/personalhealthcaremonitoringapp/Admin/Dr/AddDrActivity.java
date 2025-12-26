package com.mountreachsolution.personalhealthcaremonitoringapp.Admin.Dr;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.Volley;
import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.mountreachsolution.personalhealthcaremonitoringapp.Admin.HomeAdminActivity;
import com.mountreachsolution.personalhealthcaremonitoringapp.Comman.Urls;
import com.mountreachsolution.personalhealthcaremonitoringapp.Comman.VolleyMultipartRequest;
import com.mountreachsolution.personalhealthcaremonitoringapp.LoginActivity;
import com.mountreachsolution.personalhealthcaremonitoringapp.R;
import com.mountreachsolution.personalhealthcaremonitoringapp.RegistrationActivity;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import cz.msebera.android.httpclient.Header;

public class AddDrActivity extends AppCompatActivity {

    EditText et_dr_name,et_dr_category,et_dr_mobile_no,dr_email_id,et_dr_address,et_dr_country,et_dr_state,et_dr_city,
            et_dr_qualification,et_dr_specialist,et_dr_achievement,et_dr_username,et_dr_password;
    Button btn_add_dr;
    ProgressBar progress;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;
    
    Button btn_select_profile_image;
    ImageView img_profile_image;
    private Bitmap bitmap;
    private Uri filePath;
    private int PICK_IMAGE_REQUEST = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_dr);
        preferences = PreferenceManager.getDefaultSharedPreferences(this);
        editor = preferences.edit();

        progress = findViewById(R.id.progress);

        et_dr_name = findViewById(R.id.edt_dr_name);
        et_dr_category = findViewById(R.id.edt_dr_category);
        et_dr_mobile_no = findViewById(R.id.edt_dr_mobile_no);
        dr_email_id = findViewById(R.id.edt_dr_email_id);
        et_dr_address = findViewById(R.id.edt_dr_address);
        et_dr_country = findViewById(R.id.edt_dr_country);
        et_dr_state = findViewById(R.id.edt_dr_state);
        et_dr_city = findViewById(R.id.edt_dr_city);
        et_dr_qualification = findViewById(R.id.edt_dr_qualification);
        et_dr_specialist = findViewById(R.id.edt_dr_specialist);
        et_dr_achievement = findViewById(R.id.edt_dr_achievement);
        et_dr_username = findViewById(R.id.edt_dr_username);
        et_dr_password = findViewById(R.id.edt_dr_password);
        btn_add_dr = findViewById(R.id.btn_add_dr);

        btn_select_profile_image = findViewById(R.id.btn_choose_add_profile_image);
        img_profile_image = findViewById(R.id.img_add_profile_image);

        btn_select_profile_image.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        showFileChooser();
                    }
                });
        
        btn_add_dr.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (et_dr_name.getText().toString().isEmpty()) {
                    et_dr_name.setError("Please Enter Dr Name");
                }
                else if (et_dr_category.getText().toString().isEmpty()) {
                    et_dr_category.setError("Please Enter Dr Category");
                }
                else if (et_dr_mobile_no.getText().toString().isEmpty()) {
                    et_dr_mobile_no.setError("Please Enter Dr Mobile Number");
                }
                else if (dr_email_id.getText().toString().isEmpty()) {
                    dr_email_id.setError("Please Enter Dr Email ID");
                }
                else if (et_dr_address.getText().toString().isEmpty()) {
                    et_dr_address.setError("Please Enter Dr Address");
                }
                else if (et_dr_country.getText().toString().isEmpty()) {
                    et_dr_country.setError("Please Enter Dr Country");
                }
                else if (et_dr_state.getText().toString().isEmpty()) {
                    et_dr_state.setError("Please Enter Dr State");
                }
                else if (et_dr_city.getText().toString().isEmpty()) {
                    et_dr_city.setError("Please Enter Dr City");
                }
                else if (et_dr_qualification.getText().toString().isEmpty()) {
                    et_dr_qualification.setError("Please Enter Dr Qualification");
                }
                else if (et_dr_specialist.getText().toString().isEmpty()) {
                    et_dr_specialist.setError("Please Enter Dr Specialist");
                }
                else if (et_dr_achievement.getText().toString().isEmpty()) {
                    et_dr_achievement.setError("Please Enter Dr Achievement");
                }
                else if (et_dr_username.getText().toString().isEmpty()) {
                    et_dr_username.setError("Please Enter Dr Username");
                }
                else if (et_dr_password.getText().toString().isEmpty()) {
                    et_dr_password.setError("Please Enter Dr Password");
                }

                else {
                    progress.setVisibility(View.VISIBLE);
                    addDr();
                }
            }
        });
    }

    private void showFileChooser() {
        Intent intent = new Intent();
        intent.setType("image/*");
        intent.setAction(Intent.ACTION_GET_CONTENT);
        startActivityForResult(Intent.createChooser(intent, "Select Picture"), PICK_IMAGE_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null &&
                data.getData() != null) {
            filePath = data.getData();
            try {
                bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), filePath);
                img_profile_image.setImageBitmap(bitmap);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    
    private void addDr() {

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();
        params.put("name", et_dr_name.getText().toString());
        params.put("category", et_dr_category.getText().toString());
        params.put("mobile_no", et_dr_mobile_no.getText().toString());
        params.put("email_id", dr_email_id.getText().toString());
        params.put("address", et_dr_address.getText().toString());
        params.put("country", et_dr_country.getText().toString());
        params.put("state", et_dr_state.getText().toString());
        params.put("city", et_dr_city.getText().toString());
        params.put("qualification", et_dr_qualification.getText().toString());
        params.put("specialist", et_dr_specialist.getText().toString());
        params.put("achievement", et_dr_achievement.getText().toString());
        params.put("username", et_dr_username.getText().toString());
        params.put("password", et_dr_password.getText().toString());

        client.post(Urls.urlAddDR, params, new JsonHttpResponseHandler() {
            @Override
            public void onStart() {
                progress.setVisibility(View.VISIBLE);
                super.onStart();
            }
            @Override
            public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
                progress.setVisibility(View.GONE);
                try {
                    String aa = response.getString("success");

                    if (aa.equals("1")) {
//                        startActivity(new Intent(AddDrActivity.this, HomeAdminActivity.class));
//                        finish();
                        uploadBitmap(bitmap, response.getInt("lastinsertedid"));
                    } else {
                        Toast.makeText(AddDrActivity.this, "Unable to Add Dr", Toast.LENGTH_SHORT).show();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                Toast.makeText(AddDrActivity.this, "Could not Connect", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void uploadBitmap(Bitmap bitmap, int lastinsertedid) {
        //getting the tag from the edittext
        //our custom volley request
        VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST,
                Urls.url_addDRProfilePhoto,
                new Response.Listener<NetworkResponse>() {
                    @Override
                    public void onResponse(NetworkResponse response) {
                        Intent i = new Intent(AddDrActivity.this, HomeAdminActivity.class);
                        startActivity(i);
                        finish();
                        Toast.makeText(AddDrActivity.this, "Dr Profile Added Successfully", Toast.LENGTH_SHORT).show();
                        progress.setVisibility(View.GONE);
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(getApplicationContext(), error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                }) {
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("tags", "" + lastinsertedid);
                return params;
            }

            /*
             * Here we are passing image by renaming it with a unique name
             * */
            @Override
            protected Map<String, DataPart> getByteData() {
                Map<String, DataPart> params = new HashMap<>();
                long imagename = System.currentTimeMillis();
                params.put("pic", new DataPart(imagename + ".png", getFileDataFromDrawable1(bitmap)));
                return params;

            }
        };

        //adding the request to volley
        Volley.newRequestQueue(this).add(volleyMultipartRequest);
    }

    public byte[] getFileDataFromDrawable1(Bitmap bitmap) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 80, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }
}