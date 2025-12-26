package com.mountreachsolution.personalhealthcaremonitoringapp.Admin.Exercise;

import android.app.Activity;
import android.content.DialogInterface;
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
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;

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

public class ExerciseAdapter extends BaseAdapter {

    List<POJOAllExercise> pojoClassList;
    Activity activity;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    public ExerciseAdapter(List<POJOAllExercise> pojoClassList, Activity activity) {
        this.pojoClassList = pojoClassList;
        this.activity = activity;
        preferences = PreferenceManager.getDefaultSharedPreferences(activity);
        editor = preferences.edit();
    }

    @Override
    public int getCount() {
        return pojoClassList.size();
    }

    @Override
    public Object getItem(int position) {
        return pojoClassList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View view, ViewGroup parent) {
        ExerciseAdapter.ViewHolder holder;
        LayoutInflater inflater = (LayoutInflater) activity.getSystemService(Activity.LAYOUT_INFLATER_SERVICE);

        if (view == null) {
            holder = new ExerciseAdapter.ViewHolder();
            view = inflater.inflate(R.layout.lv_all_exercise, null);
            holder.img_my_profile = view.findViewById(R.id.img_my_profile);
            holder.img_delete_exercise_profile = view.findViewById(R.id.img_delete_exercise_profile);
            holder.txt_exercise_name = view.findViewById(R.id.txt_exercise_name);
            holder.btn_add_exercise = view.findViewById(R.id.btn_add_exercise);


            view.setTag(holder);
        } else {
            holder = (ExerciseAdapter.ViewHolder) view.getTag();
        }

        POJOAllExercise pojo = pojoClassList.get(position);
        holder.txt_exercise_name.setText(pojo.getExercise_category());

        Picasso.get().load(Urls.OnlineExerciseImageAddress + pojo.getExercise_category_image()).
                error(R.drawable.image_not_available1).into(holder.img_my_profile);

        holder.img_delete_exercise_profile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                AlertDialog.Builder ad = new AlertDialog.Builder(activity);
                ad.setTitle("")
                        .setMessage("Are You Sure You Want To delete exercise")
                        .setPositiveButton("No", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                                dialogInterface.cancel();
                            }
                        })
                        .setNegativeButton("Yes", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialogInterface, int i) {
                                deleteexercise(Integer.parseInt(pojo.getId()), position);
                            }
                        });

                AlertDialog alertDialog = ad.create();
                alertDialog.show();
                alertDialog.getWindow().setBackgroundDrawableResource(android.R.color.darker_gray);
            }
        });

        holder.btn_add_exercise.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(activity,AddExcerciseActivity.class);
                editor.putString("category_id", pojo.getId()).commit();
                activity.startActivity(intent);
            }
        });
        return view;
    }

    private void deleteexercise(int id, final int position) {

        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();
        params.put("id", "" + id);
        client.post(Urls.urlDeleteExercise, params, new JsonHttpResponseHandler() {
            public void onSuccess(int statusCode, Header[] headers, JSONObject response) {
                try {
                    String aa = response.getString("success");

                    if (aa.equals("1")) {
                        pojoClassList.remove(position);
                        notifyDataSetChanged();
                    } else {
                        Toast.makeText(activity, "Unable to Remove exercise", Toast.LENGTH_SHORT).show();
                    }

                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                // progress.setVisibility(View.GONE);
                // Toast.makeText(AddEventActivity.this, "Could Not Connect", Toast.LENGTH_SHORT).show();
            }
        });

    }//

    class ViewHolder {
        ImageView img_my_profile, img_delete_exercise_profile;
        TextView txt_exercise_name;
        Button btn_add_exercise;

    }
}