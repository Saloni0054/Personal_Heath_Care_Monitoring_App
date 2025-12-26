package com.mountreachsolution.personalhealthcaremonitoringapp.RequestForDiet;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import com.mountreachsolution.personalhealthcaremonitoringapp.Comman.Urls;
import com.mountreachsolution.personalhealthcaremonitoringapp.R;
import com.squareup.picasso.Picasso;

import java.util.List;

public class HospitalAdapter extends BaseAdapter {

    List<POJOHospital> list;
    Activity activity;
    TextView tv_no_record;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    public HospitalAdapter(List<POJOHospital> list, Activity activity, TextView tv_no_record) {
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
            view = inflater.inflate(R.layout.lv_hospital_list, null);

            holder.img_hospital = view.findViewById(R.id.img_hospital_profile);
            holder.tv_hospital_name = view.findViewById(R.id.tv_hospital_name);
            holder.tv_hospital_address = view.findViewById(R.id.tv_hospital_address);
            holder.tv_hospital_specialist_in = view.findViewById(R.id.tv_hospital_specialist_in);
            holder.tv_hospital_mobile_no = view.findViewById(R.id.tv_hospital_contact_no);
            holder.btn_view_in_details = view.findViewById(R.id.btn_hospital_view_in_details);

            view.setTag(holder);
        } else {
            holder = (ViewHolder) view.getTag();
        }

        final POJOHospital obj = list.get(position);
        holder.tv_hospital_name.setText(obj.gethospital_name());
        holder.tv_hospital_address.setText("Address: "+obj.gethospital_address());
        holder.tv_hospital_specialist_in.setText("Specialist In: "+obj.gethospital_specialist_in());
        holder.tv_hospital_mobile_no.setText(obj.gethospital_mobile_no());

        Picasso.get().load(Urls.OnlineImageAddress+""+obj.gethospital_image()).placeholder(R.drawable.profileimage)
                .error(R.drawable.image_not_load).into(holder.img_hospital);

        holder.btn_view_in_details.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent intent = new Intent(activity, HospitalInDetailsActivity.class);
                editor.putString("id", obj.getId()).commit();
                editor.putString("hospital_image", obj.gethospital_image()).commit();
                editor.putString("hospital_name", obj.gethospital_name()).commit();
                editor.putString("hospital_mobile_no", obj.gethospital_mobile_no()).commit();
                editor.putString("hospital_email_id", obj.gethospital_email_id()).commit();
                editor.putString("hospital_address", obj.gethospital_address()).commit();
                editor.putString("hospital_country", obj.gethospital_country()).commit();
                editor.putString("hospital_state", obj.gethospital_state()).commit();
                editor.putString("hospital_city", obj.gethospital_city()).commit();
                editor.putString("hospital_specialist", obj.gethospital_specialist_in()).commit();
                editor.putString("hospital_qualification", obj.gethospital_qualification()).commit();
                editor.putString("hospital_achievement", obj.gethospital_achievements()).commit();
                activity.startActivity(intent);
            }
        });

        return view;
    }

    class ViewHolder {
        ImageView img_hospital;
        TextView tv_hospital_name, tv_hospital_address, tv_hospital_specialist_in,tv_hospital_mobile_no;
        Button btn_view_in_details;
    }
}