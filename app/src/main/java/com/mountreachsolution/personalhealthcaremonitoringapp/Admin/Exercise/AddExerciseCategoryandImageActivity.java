package com.mountreachsolution.personalhealthcaremonitoringapp.Admin.Exercise;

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
import android.widget.EditText;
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
import com.mountreachsolution.personalhealthcaremonitoringapp.LoginActivity;
import com.mountreachsolution.personalhealthcaremonitoringapp.R;
import com.mountreachsolution.personalhealthcaremonitoringapp.RegistrationActivity;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

public class AddExerciseCategoryandImageActivity extends AppCompatActivity {

    EditText et_exercise_category_name;

    Button btn_add_exercise_category;
    ProgressDialog progressDialog;

    Button btn_add_profile;
    ImageView img_profile_image;
    private Bitmap bitmap;
    private Uri filePath;
    private int PICK_IMAGE_REQUEST = 1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_exercise_categoryand_image);

        et_exercise_category_name = findViewById(R.id.et_exercise_category_name);
        btn_add_exercise_category = findViewById(R.id.btn_add_exercise_category);

        img_profile_image = findViewById(R.id.img_my_profile);
        btn_add_profile = findViewById(R.id.btn_add_profile);

        btn_add_profile.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        showFileChooser();
                    }
                });

        btn_add_exercise_category.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (TextUtils.isEmpty(et_exercise_category_name.getText().toString())) {
                    et_exercise_category_name.setError("Please Enter Category");
                } else {
                    progressDialog = new ProgressDialog(AddExerciseCategoryandImageActivity.this);
                    progressDialog.setTitle("Adding Exercise Cateogry and Image");
                    progressDialog.setCancelable(false);
                    progressDialog.setCanceledOnTouchOutside(true);
                    progressDialog.setMessage("Please Wait...");
                    progressDialog.show();
                    adddExerciseCategoryandImage();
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

    private void adddExerciseCategoryandImage() {
        StringRequest stringRequest = new StringRequest(Request.Method.POST, Urls.addExerciseCategoryandImage,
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
                                Toast.makeText(AddExerciseCategoryandImageActivity.this, message, Toast.LENGTH_SHORT).show();
                                Toast.makeText(AddExerciseCategoryandImageActivity.this, response, Toast.LENGTH_SHORT).show();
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
                        Toast.makeText(AddExerciseCategoryandImageActivity.this, error.toString(), Toast.LENGTH_SHORT).show();
                        progressDialog.dismiss();
                    }
                }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<String, String>();
                params.put("category_name", et_exercise_category_name.getText().toString());
                return params;
            }

        };

        stringRequest.setRetryPolicy(new DefaultRetryPolicy(20 * 1000, 1, 1.0f));
        RequestQueue requestQueue = Volley.newRequestQueue(AddExerciseCategoryandImageActivity.this);
        requestQueue.add(stringRequest);
    }


    private void uploadBitmap(final Bitmap bitmap, final int lastinsertedid) {
        //getting the tag from the edittext
        //our custom volley request
        VolleyMultipartRequest volleyMultipartRequest = new VolleyMultipartRequest(Request.Method.POST,
                Urls.addProfileofExerciseCategory,
                new Response.Listener<NetworkResponse>() {
                    @Override
                    public void onResponse(NetworkResponse response) {
                        Intent i = new Intent(AddExerciseCategoryandImageActivity.this, ViewExerciseImageandCategoryActivity.class);
                        startActivity(i);
                        finish();
                        Toast.makeText(AddExerciseCategoryandImageActivity.this, "Exercise Successfully Done", Toast.LENGTH_SHORT).show();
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
        Intent intent = new Intent(AddExerciseCategoryandImageActivity.this, ViewExerciseImageandCategoryActivity.class);
        startActivity(intent);
    }
}