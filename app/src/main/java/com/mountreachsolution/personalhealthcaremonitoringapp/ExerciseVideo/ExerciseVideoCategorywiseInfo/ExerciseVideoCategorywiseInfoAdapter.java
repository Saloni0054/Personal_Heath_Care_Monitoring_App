package com.mountreachsolution.personalhealthcaremonitoringapp.ExerciseVideo.ExerciseVideoCategorywiseInfo;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.cardview.widget.CardView;

import com.mountreachsolution.personalhealthcaremonitoringapp.Comman.Urls;
import com.mountreachsolution.personalhealthcaremonitoringapp.ExerciseVideo.ExerciseVideoCategory.POJOExerciseVideoCategory;
import com.mountreachsolution.personalhealthcaremonitoringapp.R;
import com.squareup.picasso.Picasso;

import java.util.List;

public class ExerciseVideoCategorywiseInfoAdapter extends BaseAdapter {

    List<POJOExerciseVideoCategorywiseInfo> list;
    Activity activity;
    TextView tv_no_record;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    public ExerciseVideoCategorywiseInfoAdapter(List<POJOExerciseVideoCategorywiseInfo> list, Activity activity, TextView tv_no_record) {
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
        final ExerciseVideoCategorywiseInfoAdapter.ViewHolder holder;
        final LayoutInflater inflater = (LayoutInflater) activity.getSystemService(Activity.LAYOUT_INFLATER_SERVICE);

        if (view == null) {
            holder = new ExerciseVideoCategorywiseInfoAdapter.ViewHolder();
            view = inflater.inflate(R.layout.lv_exercise_video_categorywise_info, null);

            holder.tie_exercise_video_categorywise_info_category_name = view.findViewById(R.id.tie_exercise_video_categorywise_info_category_name);
            holder.tie_exercise_video_categorywise_info_video_title = view.findViewById(R.id.tie_exercise_video_categorywise_info_video_title);
            holder.tie_exercise_video_categorywise_info_video_url = view.findViewById(R.id.tie_exercise_video_categorywise_info_video_url);

            view.setTag(holder);
        } else {
            holder = (ExerciseVideoCategorywiseInfoAdapter.ViewHolder) view.getTag();
        }

        final POJOExerciseVideoCategorywiseInfo obj = list.get(position);
        holder.tie_exercise_video_categorywise_info_category_name.setText(obj.getCategory_name());
        holder.tie_exercise_video_categorywise_info_video_title.setText(obj.getVideo_title());
        holder.tie_exercise_video_categorywise_info_video_url.setText(obj.getVideo_url());

        return view;
    }

    class ViewHolder {
        TextView tie_exercise_video_categorywise_info_category_name,tie_exercise_video_categorywise_info_video_title,
                tie_exercise_video_categorywise_info_video_url;
    }
}