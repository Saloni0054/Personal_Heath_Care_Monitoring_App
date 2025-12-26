package com.mountreachsolution.personalhealthcaremonitoringapp.MyProfile;

import android.app.ProgressDialog;
import android.content.SharedPreferences;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.mountreachsolution.personalhealthcaremonitoringapp.Comman.Urls;
import com.mountreachsolution.personalhealthcaremonitoringapp.R;
import com.squareup.picasso.Picasso;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import cz.msebera.android.httpclient.Header;

public class MyProfileFragment extends Fragment {

    ImageView img_my_profile, img_edit;
    TextView tv_my_profile_name, tv_my_profile_mobile_no, tv_my_profile_email_id, tv_my_profile_weight,
            tv_my_profile_dob, tv_my_profile_gender, tv_my_profile_marrital_status, tv_my_profile_username;

    ProgressDialog progressDialog;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_my_profile, container, false);
        preferences = PreferenceManager.getDefaultSharedPreferences(getActivity());
        editor = preferences.edit();
        Toast.makeText(getActivity(), "" + preferences.getString("username", ""), Toast.LENGTH_SHORT).show();

        img_my_profile = view.findViewById(R.id.img_view_profile_image);
//        img_edit = view.findViewById(R.id.img_my_profile_edit);
        tv_my_profile_name = view.findViewById(R.id.tv_view_profile_name);
        tv_my_profile_mobile_no = view.findViewById(R.id.tv_view_profile_mobile_no);
        tv_my_profile_email_id = view.findViewById(R.id.tv_view_profile_email_id);
        tv_my_profile_weight = view.findViewById(R.id.tv_view_profile_weight);
        tv_my_profile_dob = view.findViewById(R.id.tv_view_profile_dob);
        tv_my_profile_gender = view.findViewById(R.id.tv_view_profile_gender);
        tv_my_profile_marrital_status = view.findViewById(R.id.tv_view_profile_marrital_status);
        tv_my_profile_username = view.findViewById(R.id.tv_view_profile_Username);

        progressDialog = new ProgressDialog(getActivity());
        progressDialog.setTitle("Profile Loading....");
        progressDialog.setCancelable(true);
        progressDialog.setCanceledOnTouchOutside(true);
        progressDialog.setMessage("Please Wait...");
        progressDialog.show();
        getMyProfile();

        return view;
    }

    public void getMyProfile() {
        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();
        params.put("customer_id", preferences.getString("customer_id", null));
        client.post(Urls.urlGetMyProfile, params, new JsonHttpResponseHandler() {
                    @Override
                    public void onSuccess(int statusCode, cz.msebera.android.httpclient.Header[] headers, JSONObject response) {
                        try {
                            progressDialog.dismiss();
                            JSONArray jsonArray = response.getJSONArray("getMyProfile");

                            for (int i = 0; i < jsonArray.length(); i++) {
                                JSONObject jsonObject = jsonArray.getJSONObject(i);
                                String id = jsonObject.getString("id");
                                String name = jsonObject.getString("name");
                                String mobile_no = jsonObject.getString("mobile_no");
                                String email_id = jsonObject.getString("email_id");
                                String weight = jsonObject.getString("weight");
                                String dob = jsonObject.getString("dob");
                                String gender = jsonObject.getString("gender");
                                String marrital_status = jsonObject.getString("marrital_status");
                                String username = jsonObject.getString("username");
                                String password = jsonObject.getString("password");
                                String profile_pic = jsonObject.getString("profile_pic");

                                tv_my_profile_name.setText(name);
                                tv_my_profile_mobile_no.setText(mobile_no);
                                tv_my_profile_email_id.setText(email_id);
                                tv_my_profile_weight.setText(weight);
                                tv_my_profile_dob.setText(dob);
                                tv_my_profile_gender.setText(gender);
                                tv_my_profile_marrital_status.setText(marrital_status);
                                tv_my_profile_username.setText(username);

                                Picasso.get().load(Urls.OnlineImageAddress+""+profile_pic)
                                        .placeholder(R.drawable.profileimage)
                                        .error(R.drawable.profileimage).into(img_my_profile);

                            }

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }

                    @Override
                    public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                        Toast.makeText(getActivity(), "Could Not Connect", Toast.LENGTH_SHORT).show();
                    }
                }
        );
    }
}