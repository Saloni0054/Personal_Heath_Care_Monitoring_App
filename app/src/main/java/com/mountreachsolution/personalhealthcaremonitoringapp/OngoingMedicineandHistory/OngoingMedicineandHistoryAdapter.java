package com.mountreachsolution.personalhealthcaremonitoringapp.OngoingMedicineandHistory;

import android.app.Activity;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.mountreachsolution.personalhealthcaremonitoringapp.Comman.Urls;
import com.mountreachsolution.personalhealthcaremonitoringapp.R;
import com.squareup.picasso.Picasso;

import java.util.List;

public class OngoingMedicineandHistoryAdapter extends BaseAdapter {

    List<POJOOngoingMedicineandHistory> list;
    Activity activity;
    TextView tv_no_record;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    public OngoingMedicineandHistoryAdapter(List<POJOOngoingMedicineandHistory> list, Activity activity, TextView tv_no_record) {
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
            view = inflater.inflate(R.layout.lv_ongoing_medicine_and_history, null);

            holder.img_rv_ongoing_medicine_and_history_precaution_image = view.findViewById(R.id.img_rv_ongoing_medicine_and_history_precaution_image);
            holder.tv_rv_ongoing_medicine_and_history_problem = view.findViewById(R.id.tv_rv_ongoing_medicine_and_history_problem);
            holder.tv_rv_ongoing_medicine_and_history_date_and_time = view.findViewById(R.id.tv_rv_ongoing_medicine_and_history_date_and_time);
            holder.tv_rv_ongoing_medicine_and_history_dr_given_Medicine = view.findViewById(R.id.tv_rv_ongoing_medicine_and_history_dr_given_Medicine);

            view.setTag(holder);
        } else {
            holder = (ViewHolder) view.getTag();
        }

        final POJOOngoingMedicineandHistory obj = list.get(position);
        holder.tv_rv_ongoing_medicine_and_history_problem.setText(obj.getProblem());
        holder.tv_rv_ongoing_medicine_and_history_date_and_time.setText(obj.getDate_time());
        holder.tv_rv_ongoing_medicine_and_history_dr_given_Medicine.setText(obj.getPrecaution());

        Picasso.get().load(Urls.OnlineImageAddress+""+obj.getMedicine_image())
                .placeholder(R.drawable.profileimage)
                .error(R.drawable.image_not_load).into(holder.img_rv_ongoing_medicine_and_history_precaution_image);

        return view;
    }

    class ViewHolder {
        ImageView img_rv_ongoing_medicine_and_history_precaution_image;
        TextView tv_rv_ongoing_medicine_and_history_problem, tv_rv_ongoing_medicine_and_history_date_and_time,
                tv_rv_ongoing_medicine_and_history_dr_given_Medicine;
    }
}