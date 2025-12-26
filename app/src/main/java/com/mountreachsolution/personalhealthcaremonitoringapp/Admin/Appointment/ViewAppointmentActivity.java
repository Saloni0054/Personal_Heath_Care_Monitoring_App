package com.mountreachsolution.personalhealthcaremonitoringapp.Admin.Appointment;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.ProgressDialog;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.mountreachsolution.personalhealthcaremonitoringapp.Comman.Urls;
import com.mountreachsolution.personalhealthcaremonitoringapp.R;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ViewAppointmentActivity extends AppCompatActivity {

    ArrayList<String> idArrayList,customerNameArrayList, customerMobileNoArrayList,
            customerEmailIDArrayList, customerWeightArrayList, customerDOBArrayList,
            customerGenderArrayList,customerMarritalStatusArrayList,customerProblemArrayList,
            customerDateArrayList, customerTimeArrayList, customerUsernameArrayList,customerProfilepPicArrayList;

    TextView tv_no_appointment;
    RecyclerView rv_my_appointment_list;
    ProgressDialog progressDialog;
    MyAppointmentAdapter myAppointmentAdapter;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_appointment);
        setTitle("My Appointment");
        preferences = PreferenceManager.getDefaultSharedPreferences(ViewAppointmentActivity.this);
        editor = preferences.edit();
        Toast.makeText(ViewAppointmentActivity.this, "Nutrition Id "+preferences.getString("id",""), Toast.LENGTH_SHORT).show();
        tv_no_appointment = findViewById(R.id.tv_no_booking);
        rv_my_appointment_list = findViewById(R.id.rv_my_appointment_list);
    }

    @Override
    public void onResume() {
        super.onResume();

        idArrayList = new ArrayList<>();
        customerNameArrayList = new ArrayList<>();
        customerMobileNoArrayList = new ArrayList<>();
        customerEmailIDArrayList = new ArrayList<>();
        customerWeightArrayList = new ArrayList<>();
        customerDOBArrayList = new ArrayList<>();
        customerGenderArrayList = new ArrayList<>();
        customerMarritalStatusArrayList = new ArrayList<>();
        customerProblemArrayList = new ArrayList<>();
        customerDateArrayList = new ArrayList<>();
        customerTimeArrayList = new ArrayList<>();
        customerUsernameArrayList = new ArrayList<>();
        customerProfilepPicArrayList = new ArrayList<>();

        progressDialog = new ProgressDialog(ViewAppointmentActivity.this);
        progressDialog.setTitle("Your Appointment Loading");
        progressDialog.setCanceledOnTouchOutside(false);
        progressDialog.setCancelable(false);
        progressDialog.setMessage("Please Wait....");
        progressDialog.show();
        getMyBooking();
    }

    private void getMyBooking() {

        StringRequest stringRequest = new StringRequest(Request.Method.POST, Urls.urlGetAllAppointment,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            progressDialog.dismiss();
                            JSONObject jsonObjectSuccess = new JSONObject(response);
                            JSONArray jsonArray = jsonObjectSuccess.getJSONArray("getMyAppointment");
                            if (jsonArray.isNull(0))
                            {
                                tv_no_appointment.setVisibility(View.VISIBLE);
                                tv_no_appointment.setText("No Appointment");
                            }

                            for (int i = 0; i < jsonArray.length(); i++) {
                                JSONObject jsonObjectProducts = jsonArray.getJSONObject(i);
                                String id = jsonObjectProducts.getString("id");
                                idArrayList.add(id);

                                String customer_name = jsonObjectProducts.getString("customer_name");
                                customerNameArrayList.add(customer_name);

                                String customer_mobile_no = jsonObjectProducts.getString("customer_mobile_no");
                                customerMobileNoArrayList.add(customer_mobile_no);

                                String customer_email_id = jsonObjectProducts.getString("customer_email_id");
                                customerEmailIDArrayList.add(customer_email_id);

                                String customer_weight = jsonObjectProducts.getString("customer_weight");
                                customerWeightArrayList.add(customer_weight);

                                String customer_dob = jsonObjectProducts.getString("customer_dob");
                                customerDOBArrayList.add(customer_dob);

                                String customer_gender = jsonObjectProducts.getString("customer_gender");
                                customerGenderArrayList.add(customer_gender);

                                String customer_marrital_status = jsonObjectProducts.getString("customer_marrital_status");
                                customerMarritalStatusArrayList.add(customer_marrital_status);

                                String customer_problem = jsonObjectProducts.getString("customer_problem");
                                customerProblemArrayList.add(customer_problem);

                                String customer_date = jsonObjectProducts.getString("customer_date");
                                customerDateArrayList.add(customer_date);

                                String customer_time = jsonObjectProducts.getString("customer_time");
                                customerTimeArrayList.add(customer_time);

                                String customer_username = jsonObjectProducts.getString("customer_username");
                                customerUsernameArrayList.add(customer_username);

                                String customer_profile_pic = jsonObjectProducts.getString("customer_profile_pic");
                                customerProblemArrayList.add(customer_profile_pic);


                                rv_my_appointment_list.setLayoutManager(new GridLayoutManager(ViewAppointmentActivity.this, 1));
                                myAppointmentAdapter = new MyAppointmentAdapter(ViewAppointmentActivity.this,idArrayList,customerNameArrayList,customerMobileNoArrayList,
                                        customerEmailIDArrayList,customerWeightArrayList,customerDOBArrayList, customerGenderArrayList,customerMarritalStatusArrayList, customerProblemArrayList, customerDateArrayList,
                                        customerTimeArrayList,customerUsernameArrayList,customerProfilepPicArrayList);
                                rv_my_appointment_list.setAdapter(myAppointmentAdapter);
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        progressDialog.dismiss();
                        Toast.makeText(ViewAppointmentActivity.this, "" + error.toString(), Toast.LENGTH_SHORT).show();
                    }
                }) {
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                return params;
            }
        };
        stringRequest.setRetryPolicy(new DefaultRetryPolicy(10 * 2000, 1, 1.0f));
        RequestQueue requestQueue = Volley.newRequestQueue(ViewAppointmentActivity.this);
        requestQueue.add(stringRequest);
    }
}