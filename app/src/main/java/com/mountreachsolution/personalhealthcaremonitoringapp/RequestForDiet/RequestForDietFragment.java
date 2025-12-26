package com.mountreachsolution.personalhealthcaremonitoringapp.RequestForDiet;

import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;

import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.mountreachsolution.personalhealthcaremonitoringapp.Comman.Urls;
import com.mountreachsolution.personalhealthcaremonitoringapp.R;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import cz.msebera.android.httpclient.Header;

public class RequestForDietFragment extends Fragment {

    List<POJOHospital> list;
    HospitalAdapter adapter;
    SearchView searchView_hospital;
    TextView tv_no_record;
    ListView lv_hospital;
    ProgressBar progress;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;
    
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view =  inflater.inflate(R.layout.fragment_request_for_diet, container, false);

        preferences = PreferenceManager.getDefaultSharedPreferences(getActivity());
        editor = preferences.edit();
        Toast.makeText(getActivity(), "" + preferences.getString("username", ""), Toast.LENGTH_SHORT).show();

        list = new ArrayList<>();
        searchView_hospital = view.findViewById(R.id.searchview_hospital_by_name_or_specialist);
        tv_no_record = view.findViewById(R.id.tv_no_record);
        lv_hospital = view.findViewById(R.id.lv_hospital);
        progress = view.findViewById(R.id.progress);

        searchView_hospital.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                searchhospital(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                searchhospital(newText);
                return false;
            }
        });

        getHospital();

        return view;
    }

    private void searchhospital(String query) {

        List<POJOHospital> tempcenterlist = new ArrayList();
        tempcenterlist.clear();

        for (POJOHospital d : list) {
            if (d.gethospital_name().toUpperCase().contains(query.toUpperCase()) || d.gethospital_specialist_in().toUpperCase().contains(query
                    .toUpperCase()) || d.gethospital_city().toUpperCase().contains(query
                    .toUpperCase()))
                tempcenterlist.add(d);
        }

        adapter = new HospitalAdapter(tempcenterlist, getActivity(),tv_no_record);
        lv_hospital.setAdapter(adapter);
    }

    private void getHospital() {

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        client.post(Urls.urlGetHospital, params,new JsonHttpResponseHandler() {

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
                    JSONArray jsonArray = response.getJSONArray("getHospitalDetailsList");
                    for (int i= 0 ; i<jsonArray.length(); i++)
                    {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);
                        String id = jsonObject.getString("id");
                        String image = jsonObject.getString("image");
                        String name = jsonObject.getString("name");
                        String mobile_no = jsonObject.getString("mobile_no");
                        String email_id = jsonObject.getString("email_id");
                        String address = jsonObject.getString("address");
                        String country = jsonObject.getString("country");
                        String state = jsonObject.getString("state");
                        String city = jsonObject.getString("city");
                        String qualification = jsonObject.getString("qualification");
                        String specialist = jsonObject.getString("specialist");
                        String achievement = jsonObject.getString("achievement");

                        list.add(new POJOHospital(id,image,name,mobile_no,email_id, address,country,
                                state,city,qualification,specialist,achievement));
                    }

                    adapter = new HospitalAdapter(list,getActivity(),tv_no_record);
                    lv_hospital.setAdapter(adapter);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                super.onFailure(statusCode, headers, throwable, errorResponse);
                Toast.makeText(getActivity(), "Could Not Connect", Toast.LENGTH_SHORT).show();
            }
        });
    }
}