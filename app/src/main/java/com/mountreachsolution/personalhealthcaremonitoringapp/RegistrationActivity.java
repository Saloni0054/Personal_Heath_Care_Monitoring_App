package com.mountreachsolution.personalhealthcaremonitoringapp;

import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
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
import com.mountreachsolution.personalhealthcaremonitoringapp.Comman.VolleyMultipartRequest;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

public class RegistrationActivity extends AppCompatActivity {

    TextInputEditText tie_name, tie_mobile_no, tie_email_id, tie_weight, tie_username, tie_password;
    TextView tv_dob;

    RadioGroup rg_gender;
    RadioButton rb_gender;
    RadioGroup rg_marrital_status;
    RadioButton rb_marrital_status;

    Button btn_register;
    ProgressDialog progressDialog;

    DatePicker picker;

    Button btn_select_profile_image;
    ImageView img_profile_image;
    private Bitmap bitmap;
    private Uri filePath;
    private int PICK_IMAGE_REQUEST = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);
        setTitle("Register Here");

        tie_name = findViewById(R.id.tie_register_name);
        tie_mobile_no = findViewById(R.id.tie_register_mobile_no);
        tie_email_id = findViewById(R.id.tie_register_email_id);
        tv_dob = findViewById(R.id.tv_register_dob);
        tie_weight = findViewById(R.id.tie_register_weight);
        tie_username = findViewById(R.id.tie_register_username);
        tie_password = findViewById(R.id.tie_register_password);
        rg_gender = findViewById(R.id.rg_register_gender);
        rg_marrital_status = findViewById(R.id.rg_register_marrital);
        btn_register = findViewById(R.id.btn_register_register);
        progressDialog = new ProgressDialog(this);

        btn_select_profile_image = findViewById(R.id.btn_choose_add_profile_image);
        img_profile_image = findViewById(R.id.img_add_profile_image);

        btn_select_profile_image.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        showFileChooser();
                    }
                });


        tv_dob.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // on below line we are getting
                // the instance of our calendar.
                final Calendar c = Calendar.getInstance();

                // on below line we are getting
                // our day, month and year.
                int year = c.get(Calendar.YEAR);
                int month = c.get(Calendar.MONTH);
                int day = c.get(Calendar.DAY_OF_MONTH);

                // on below line we are creating a variable for date picker dialog.
                DatePickerDialog datePickerDialog = new DatePickerDialog(
                        // on below line we are passing context.
                        RegistrationActivity.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker view, int year,
                                                  int monthOfYear, int dayOfMonth) {
                                // on below line we are setting date to our text view.
                                tv_dob.setText(dayOfMonth + "-" + (monthOfYear + 1) + "-" + year);

                            }
                        },
                        // on below line we are passing year,
                        // month and day for selected date in our date picker.
                        year, month, day);
                // at last we are calling show to
                // display our date picker dialog.
                datePickerDialog.show();
            }
        });


        // on below line we are adding check change listener for our radio group.
        rg_gender.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {

                // on below line we are getting radio button from our group.
                rb_gender = findViewById(checkedId);

            }
        });

        // on below line we are adding check change listener for our radio group.
        rg_marrital_status.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {

                // on below line we are getting radio button from our group.
                rb_marrital_status = findViewById(checkedId);

            }
        });

        btn_register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (TextUtils.isEmpty(tie_name.getText().toString())) {
                    tie_name.setError("Please Enter Your Name");
                } else if (TextUtils.isEmpty(tie_mobile_no.getText().toString())) {
                    tie_mobile_no.setError("Please Enter Your Mobile Number");
                } else if (tie_mobile_no.getText().toString().length() != 10) {
                    tie_mobile_no.setError("Enter 10 Digit Mobile Number");
                } else if (TextUtils.isEmpty(tie_email_id.getText().toString())) {
                    tie_email_id.setError("Please Enter Your Email Id");
                } else if (!tie_email_id.getText().toString().contains(".com") || !tie_email_id.getText().toString().contains("@")) {
                    tie_email_id.setError("Please Enter Valid Email Id");
                } else if (TextUtils.isEmpty(tie_weight.getText().toString())) {
                    tie_weight.setError("Please Enter Your Weight");
                } else if (TextUtils.isEmpty(tie_username.getText().toString())) {
                    tie_username.setError("Please Enter Your Username");
                } else if (TextUtils.isEmpty(tie_password.getText().toString())) {
                    tie_password.setError("Please Enter Your Passsword");
                } else {
                    progressDialog = new ProgressDialog(RegistrationActivity.this);
                    progressDialog.setTitle("Registering User");
                    progressDialog.setCancelable(false);
                    progressDialog.setCanceledOnTouchOutside(true);
                    progressDialog.setMessage("Please Wait...");
                    progressDialog.show();
                    registerUser();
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

    private void registerUser() {
        StringRequest stringRequest = new StringRequest(Request.Method.POST, Urls.urlRegisterUser,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {

                        try {
                            JSONObject obj = new JSONObject(response);
                            String success = obj.getString("success");

                            if (success.equals("1")) {
                                uploadBitmap(bitmap, obj.getInt("lastinsertedid"));
                            } else {
                                String message = obj.getString("message");
                                Toast.makeText(RegistrationActivity.this, message, Toast.LENGTH_SHORT).show();
                                Toast.makeText(RegistrationActivity.this, response, Toast.LENGTH_SHORT).show();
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
                        Toast.makeText(RegistrationActivity.this, error.toString(), Toast.LENGTH_SHORT).show();
                        progressDialog.dismiss();
                    }
                }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<String, String>();
                params.put("name", tie_name.getText().toString());
                params.put("mobile_no", tie_mobile_no.getText().toString());
                params.put("email_id", tie_email_id.getText().toString());
                params.put("weight", tie_weight.getText().toString());
                params.put("dob", tv_dob.getText().toString());
                params.put("gender", rb_gender.getText().toString());
                params.put("marrital_status", rb_marrital_status.getText().toString());
                params.put("username", tie_username.getText().toString());
                params.put("password", tie_password.getText().toString());
                return params;
            }

        };

        stringRequest.setRetryPolicy(new DefaultRetryPolicy(20 * 1000, 1, 1.0f));
        RequestQueue requestQueue = Volley.newRequestQueue(RegistrationActivity.this);
        requestQueue.add(stringRequest);
    }


    private void uploadBitmap(final Bitmap bitmap, final int lastinsertedid) {
        //getting the tag from the edittext
        //our custom volley request
        VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST,
                Urls.url_addProfilePhoto,
                new Response.Listener<NetworkResponse>() {
                    @Override
                    public void onResponse(NetworkResponse response) {
                        Intent i = new Intent(RegistrationActivity.this, LoginActivity.class);
                        startActivity(i);
                        finish();
                        Toast.makeText(RegistrationActivity.this, "Registration Successfully Done", Toast.LENGTH_SHORT).show();
                        progressDialog.dismiss();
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

    @Override
    public void onBackPressed() {
        Intent intent = new Intent(RegistrationActivity.this,LoginActivity.class);
        startActivity(intent);
    }
}