package com.mountreachsolution.personalhealthcaremonitoringapp.MyBooking;

import android.app.ProgressDialog;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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

public class MyBookingFragment extends Fragment {

    ArrayList<String> idArrayList,nutrtionImageArrayList,nutrtionNameArrayList, hospitalMobileNoArrayList,
            hospitalAddressArrayList, hospitalQualificationArrayList, hospitalSpecialistArrayList,
            hospitalCityArrayList, customerProblemArrayList, customerDateArrayList, customerTimeArrayList;
    TextView tv_no_booking;
    RecyclerView rv_my_booking_list;
    ProgressDialog progressDialog;
    MyBookingAdapter myBookingAdapter;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_appoint_dr, container, false);

        preferences = PreferenceManager.getDefaultSharedPreferences(getActivity());
        editor = preferences.edit();
        Toast.makeText(getActivity(), "Customer Id "+preferences.getString("id",""), Toast.LENGTH_SHORT).show();
        tv_no_booking = view.findViewById(R.id.tv_no_booking);
        rv_my_booking_list = view.findViewById(R.id.rv_my_booking_list);
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();

        idArrayList = new ArrayList<>();
        nutrtionImageArrayList = new ArrayList<>();
        nutrtionNameArrayList = new ArrayList<>();
        hospitalMobileNoArrayList = new ArrayList<>();
        hospitalAddressArrayList = new ArrayList<>();
        hospitalQualificationArrayList = new ArrayList<>();
        hospitalSpecialistArrayList = new ArrayList<>();
        hospitalCityArrayList = new ArrayList<>();
        customerProblemArrayList = new ArrayList<>();
        customerDateArrayList = new ArrayList<>();
        customerTimeArrayList = new ArrayList<>();

        progressDialog = new ProgressDialog(getActivity());
        progressDialog.setTitle("Your Booking Loading");
        progressDialog.setCanceledOnTouchOutside(false);
        progressDialog.setCancelable(false);
        progressDialog.setMessage("Please Wait....");
        progressDialog.show();
        getMyBooking();
    }

    private void getMyBooking() {

        StringRequest stringRequest = new StringRequest(Request.Method.POST, Urls.urlGetMyBooking,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        try {
                            progressDialog.dismiss();
                            JSONObject jsonObjectSuccess = new JSONObject(response);
                            JSONArray jsonArray = jsonObjectSuccess.getJSONArray("getMyBooking");
                            if (jsonArray.isNull(0))
                            {
                                tv_no_booking.setVisibility(View.VISIBLE);
                                tv_no_booking.setText("No Booking Done By Your Side");
                            }

                            for (int i = 0; i < jsonArray.length(); i++) {
                                JSONObject jsonObjectProducts = jsonArray.getJSONObject(i);
                                String id = jsonObjectProducts.getString("id");
                                idArrayList.add(id);

                                String hospital_image = jsonObjectProducts.getString("hospital_image");
                                nutrtionImageArrayList.add(hospital_image);

                                String hospital_name = jsonObjectProducts.getString("hospital_name");
                                nutrtionNameArrayList.add(hospital_name);

                                String hospital_mobile_no = jsonObjectProducts.getString("hospital_mobile_no");
                                hospitalMobileNoArrayList.add(hospital_mobile_no);

                                String hospital_address = jsonObjectProducts.getString("hospital_address");
                                hospitalAddressArrayList.add(hospital_address);

                                String hospital_specialist = jsonObjectProducts.getString("hospital_specialist");
                                hospitalSpecialistArrayList.add(hospital_specialist);

                                String hospital_qualification = jsonObjectProducts.getString("hospital_qualification");
                                hospitalQualificationArrayList.add(hospital_qualification);

                                String hospital_city = jsonObjectProducts.getString("hospital_city");
                                hospitalCityArrayList.add(hospital_city);

                                String customer_problem = jsonObjectProducts.getString("customer_problem");
                                customerProblemArrayList.add(customer_problem);

                                String customer_date = jsonObjectProducts.getString("customer_date");
                                customerDateArrayList.add(customer_date);

                                String customer_time = jsonObjectProducts.getString("customer_time");
                                customerTimeArrayList.add(customer_time);


                                rv_my_booking_list.setLayoutManager(new GridLayoutManager(getActivity(), 1));
                                myBookingAdapter = new MyBookingAdapter(getActivity(), idArrayList,nutrtionImageArrayList,nutrtionNameArrayList,
                                        hospitalMobileNoArrayList,hospitalAddressArrayList,hospitalQualificationArrayList, hospitalSpecialistArrayList,
                                        hospitalCityArrayList, customerProblemArrayList, customerDateArrayList, customerTimeArrayList);
                                rv_my_booking_list.setAdapter(myBookingAdapter);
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
                        Toast.makeText(getActivity(), "" + error.toString(), Toast.LENGTH_SHORT).show();
                    }
                }) {
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("customer_id", preferences.getString("customer_id", ""));
                return params;
            }
        };
        stringRequest.setRetryPolicy(new DefaultRetryPolicy(10 * 2000, 1, 1.0f));
        RequestQueue requestQueue = Volley.newRequestQueue(getActivity());
        requestQueue.add(stringRequest);
    }
}