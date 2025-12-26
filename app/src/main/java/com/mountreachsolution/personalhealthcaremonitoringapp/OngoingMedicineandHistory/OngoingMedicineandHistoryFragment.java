package com.mountreachsolution.personalhealthcaremonitoringapp.OngoingMedicineandHistory;

import android.app.ProgressDialog;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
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

public class OngoingMedicineandHistoryFragment extends Fragment {

    List<POJOOngoingMedicineandHistory> list;
    OngoingMedicineandHistoryAdapter adapter;
    ListView lv_onging_medicine_and_history;
    TextView tv_no_record;

    ProgressDialog progressDialog;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_ongoing_medicine_and_history, container, false);

        preferences = PreferenceManager.getDefaultSharedPreferences(getActivity());
        editor = preferences.edit();
        Toast.makeText(getActivity(), "" + preferences.getString("username", ""), Toast.LENGTH_SHORT).show();

        lv_onging_medicine_and_history = view.findViewById(R.id.lv_ongoing_medicine_and_history);
        list = new ArrayList<>();
        tv_no_record = view.findViewById(R.id.tv_no_record);


        progressDialog = new ProgressDialog(getActivity());
        progressDialog.setTitle("Loading Given Medicine By Dr and History");
        progressDialog.setCancelable(true);
        progressDialog.setCanceledOnTouchOutside(true);
        progressDialog.setMessage("Please Wait...");
        progressDialog.show();
        getOnGOingMedicineandHistory();

        return view;
    }

    private void getOnGOingMedicineandHistory() {

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("customer_id", preferences.getString("customer_id", ""));
        client.post(Urls.urlGetOnGoingMedicineandHistory, params, new JsonHttpResponseHandler() {

            @Override
            public void onStart() {
                progressDialog.show();
                super.onStart();
            }

            @Override
            public void onSuccess(int statusCode, cz.msebera.android.httpclient.Header[] headers, JSONObject response) {
                super.onSuccess(statusCode, headers, response);
                progressDialog.dismiss();
                try {
                    JSONArray jsonArray = response.getJSONArray("getOnGoingMedicineandHistory");
                    for (int i = 0; i < jsonArray.length(); i++) {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);
                        String id = jsonObject.getString("id");
                        String medicine_image = jsonObject.getString("medicine_image");
                        String problem = jsonObject.getString("problem");
                        String date_time = jsonObject.getString("date_time");
                        String precaution = jsonObject.getString("precaution");

                        list.add(new POJOOngoingMedicineandHistory(id, medicine_image, problem, date_time, precaution));

                    }
                    adapter = new OngoingMedicineandHistoryAdapter(list, getActivity(), tv_no_record);
                    lv_onging_medicine_and_history.setAdapter(adapter);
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