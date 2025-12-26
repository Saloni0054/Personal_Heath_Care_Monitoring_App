package com.mountreachsolution.personalhealthcaremonitoringapp.Admin.Patient;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.mountreachsolution.personalhealthcaremonitoringapp.Admin.HomeAdminActivity;
import com.mountreachsolution.personalhealthcaremonitoringapp.Comman.Urls;
import com.mountreachsolution.personalhealthcaremonitoringapp.R;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import cz.msebera.android.httpclient.Header;

public class ViewPatientActivity extends AppCompatActivity {

    List<POJOAllPatient> list;
    AllPatientAdapter adapter;
    SearchView searchView_patient;
    TextView tv_no_record;
    ListView lv_all_customer;
    ProgressBar progress;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_patient);
        setTitle("All Patient");

        preferences = PreferenceManager.getDefaultSharedPreferences(ViewPatientActivity.this);
        editor = preferences.edit();

        list = new ArrayList<>();
        searchView_patient = findViewById(R.id.searchview_patient_by_name_or_gender_by_mobile_no);
        tv_no_record = findViewById(R.id.tv_no_record);
        lv_all_customer = findViewById(R.id.lv_all_customer);
        progress = findViewById(R.id.progress);

        searchView_patient.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                searchPatient(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                searchPatient(newText);
                return false;
            }
        });

        getAllPatient();
    }


    private void searchPatient(String query) {

        List<POJOAllPatient> tempcenterlist = new ArrayList();
        tempcenterlist.clear();

        for (POJOAllPatient d : list) {
            if (d.getName().toUpperCase().contains(query.toUpperCase()) || d.getGender().toUpperCase().contains(query
                    .toUpperCase()) || d.getMobile_no().toUpperCase().contains(query
                    .toUpperCase()))
                tempcenterlist.add(d);
        }

        adapter = new AllPatientAdapter(tempcenterlist, ViewPatientActivity.this,tv_no_record);
        lv_all_customer.setAdapter(adapter);
    }

    private void getAllPatient() {

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        client.post(Urls.urlGetAllPatient, params,new JsonHttpResponseHandler() {

            @Override
            public void onStart() {
                progress.setVisibility(View.VISIBLE);
                super.onStart();
            }

            @Override
            public void onSuccess(int statusCode, cz.msebera.android.httpclient.Header[] headers, JSONObject response) {
                super.onSuccess(statusCode, headers, response);
                progress.setVisibility(View.GONE);
                try {
                    JSONArray jsonArray = response.getJSONArray("getAllPatient");
                    for (int i= 0 ; i<jsonArray.length(); i++)
                    {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);
                        String id = jsonObject.getString("id");
                        String profile_pic = jsonObject.getString("profile_pic");
                        String name = jsonObject.getString("name");
                        String mobile_no = jsonObject.getString("mobile_no");
                        String email_id = jsonObject.getString("email_id");
                        String weight = jsonObject.getString("weight");
                        String dob = jsonObject.getString("dob");
                        String gender = jsonObject.getString("gender");
                        String marrital_status = jsonObject.getString("marrital_status");
                        String username = jsonObject.getString("username");

                        list.add(new POJOAllPatient(id,profile_pic,name,mobile_no,email_id,weight,dob,gender,marrital_status,username));
                    }

                    adapter = new AllPatientAdapter(list,ViewPatientActivity.this,tv_no_record);
                    lv_all_customer.setAdapter(adapter);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                super.onFailure(statusCode, headers, throwable, errorResponse);
                Toast.makeText(ViewPatientActivity.this, "Could Not Connect", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        startActivity(new Intent(ViewPatientActivity.this, HomeAdminActivity.class));
        finish();
    }
}