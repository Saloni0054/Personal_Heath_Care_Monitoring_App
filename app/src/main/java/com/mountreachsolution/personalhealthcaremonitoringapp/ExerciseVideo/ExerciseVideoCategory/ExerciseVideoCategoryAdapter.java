package com.mountreachsolution.personalhealthcaremonitoringapp.ExerciseVideo.ExerciseVideoCategory;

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
import com.mountreachsolution.personalhealthcaremonitoringapp.ExerciseVideo.ExerciseVideoCategorywiseInfo.ExerciseVideoCategorywiseInfoActivity;
import com.mountreachsolution.personalhealthcaremonitoringapp.R;
import com.squareup.picasso.Picasso;

import java.util.List;

public class ExerciseVideoCategoryAdapter extends BaseAdapter {

    List<POJOExerciseVideoCategory> list;
    Activity activity;
    TextView tv_no_record;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    public ExerciseVideoCategoryAdapter(List<POJOExerciseVideoCategory> list, Activity activity, TextView tv_no_record) {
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
        final ExerciseVideoCategoryAdapter.ViewHolder holder;
        final LayoutInflater inflater = (LayoutInflater) activity.getSystemService(Activity.LAYOUT_INFLATER_SERVICE);

        if (view == null) {
            holder = new ExerciseVideoCategoryAdapter.ViewHolder();
            view = inflater.inflate(R.layout.lv_exercise_video_cateogry, null);

            holder.img_exercise_video_category_image = view.findViewById(R.id.img_exercise_video_category_image);
            holder.tv_exercise_video_category_name = view.findViewById(R.id.tv_exercise_video_category_name);
            holder.lv_cv_exercise_video_category = view.findViewById(R.id.lv_cv_exercise_video_category);

            view.setTag(holder);
        } else {
            holder = (ExerciseVideoCategoryAdapter.ViewHolder) view.getTag();
        }

        final POJOExerciseVideoCategory obj = list.get(position);
        holder.tv_exercise_video_category_name.setText(obj.getCategory_name());

        Picasso.get().load(Urls.OnlineImageAddress+""+obj.getCateory_image())
                .placeholder(R.drawable.exercise_video_logo)
                .error(R.drawable.profileimage).into(holder.img_exercise_video_category_image);

        holder.lv_cv_exercise_video_category.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(activity, ExerciseVideoCategorywiseInfoActivity.class);
                editor.putString("category_id",obj.getId()).commit();
                editor.putString("category_image",obj.getCateory_image()).commit();
                editor.putString("category_name",obj.getCategory_name()).commit();
                activity.startActivity(intent);
            }
        });

        return view;
    }

    class ViewHolder {
        ImageView img_exercise_video_category_image;
        TextView tv_exercise_video_category_name;

        CardView lv_cv_exercise_video_category;
    }
}