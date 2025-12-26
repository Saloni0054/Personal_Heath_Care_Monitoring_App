package com.mountreachsolution.personalhealthcaremonitoringapp.Admin.Patient;

import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Handler;
import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.loopj.android.http.AsyncHttpClient;
import com.loopj.android.http.JsonHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.mountreachsolution.personalhealthcaremonitoringapp.Comman.Urls;
import com.mountreachsolution.personalhealthcaremonitoringapp.R;
import com.squareup.picasso.Picasso;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.List;

import cz.msebera.android.httpclient.Header;

public class AllPatientAdapter extends BaseAdapter {
    List<POJOAllPatient> list;
    Activity activity;
    TextView tv_no_record;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    ProgressDialog progressDialog;

    public AllPatientAdapter(List<POJOAllPatient> list, Activity activity, TextView tv_no_record) {
        this.list = list;
        this.activity = activity;
        this.tv_no_record = tv_no_record;

        preferences = PreferenceManager.getDefaultSharedPreferences(activity);
        editor = preferences.edit();
    }

    @Override
    public int getCount() {
        return list.size();
    }

    @Override
    public Object getItem(int position) {
        return list.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View view, ViewGroup parent) {
        final ViewHolder holder;
        final LayoutInflater inflater = (LayoutInflater) activity.getSystemService(Activity.LAYOUT_INFLATER_SERVICE);

        if (view == null) {
            holder = new ViewHolder();
            view = inflater.inflate(R.layout.lv_all_patient, null);

            holder.profile_pic = view.findViewById(R.id.img_all_customer_all_customer);
            holder.name = view.findViewById(R.id.tv_all_customer_name);
            holder.mobile_no = view.findViewById(R.id.tv_all_customer_mobile);
            holder.email = view.findViewById(R.id.tv_all_customer_email_id);
            holder.weight = view.findViewById(R.id.tv_all_customer_weight);
            holder.dob = view.findViewById(R.id.tv_all_customer_dob);
            holder.gender = view.findViewById(R.id.tv_all_customer_gender);
            holder.marrital_status = view.findViewById(R.id.tv_all_customer_marrital_status);
            holder.username = view.findViewById(R.id.tv_all_customer_username);
            holder.img_delete = view.findViewById(R.id.img_customer_delete);

            view.setTag(holder);
        } else {
            holder = (ViewHolder) view.getTag();
        }

        final POJOAllPatient obj = list.get(position);
        holder.name.setText(obj.getName());
        holder.mobile_no.setText(obj.getMobile_no());
        holder.email.setText(obj.getEmail());
        holder.weight.setText(obj.getWeight());
        holder.dob.setText(obj.getDob());
        holder.gender.setText(obj.getGender());
        holder.marrital_status.setText(obj.getMarrital_status());
        holder.username.setText(obj.getUsername());

        holder.img_delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                progressDialog = new ProgressDialog(activity);
                progressDialog.setTitle("Deleting Patient");
                progressDialog.setCancelable(false);
                progressDialog.setCanceledOnTouchOutside(false);
                progressDialog.setMessage("Please Wait...");
                progressDialog.show();
                deletePetient(Integer.parseInt(obj.getId()), position);
            }
        });

        return view;
    }


    private void deletePetient(int id, int position) {

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();
        params.put("id", "" + id);
        client.post(Urls.urldeletecustomer, params, new JsonHttpResponseHandler() {
            public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
                try {
                    String aa = response.getString("success");

                    if (aa.equals("1")) {
                        Handler handler = new Handler();
                        handler.postDelayed(new Runnable() {
                            @Override
                            public void run() {
                                progressDialog.dismiss();
                                list.remove(position);
                                notifyDataSetChanged();
                            }
                        }, 2000);

                    } else {
                        Toast.makeText(activity, "Unable to Delete", Toast.LENGTH_SHORT).show();
                    }

                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
//                 progress.setVisibility(View.GONE);
                 Toast.makeText(activity, "Could Not Connect", Toast.LENGTH_SHORT).show();
            }
        });

    }//


    class ViewHolder {
        TextView id,name,mobile_no,email,weight,dob,gender,marrital_status,username;
        ImageView profile_pic,img_delete;
    }
}