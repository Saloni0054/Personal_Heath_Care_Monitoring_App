package com.mountreachsolution.personalhealthcaremonitoringapp.ExerciseVideo.ExerciseVideoCategorywiseInfo;

import androidx.appcompat.app.AppCompatActivity;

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
import com.mountreachsolution.personalhealthcaremonitoringapp.Comman.Urls;
import com.mountreachsolution.personalhealthcaremonitoringapp.ExerciseVideo.ExerciseVideoCategory.ExerciseVideoCategoryAdapter;
import com.mountreachsolution.personalhealthcaremonitoringapp.ExerciseVideo.ExerciseVideoCategory.POJOExerciseVideoCategory;
import com.mountreachsolution.personalhealthcaremonitoringapp.R;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

import cz.msebera.android.httpclient.Header;

public class ExerciseVideoCategorywiseInfoActivity extends AppCompatActivity {


    List<POJOExerciseVideoCategorywiseInfo> list;
    ExerciseVideoCategorywiseInfoAdapter adapter;
    ListView lv_get_exercise_video_categorywise_info;
    ProgressBar progress;
    TextView tv_no_record;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exercise_video_categorywise_info);

        preferences = PreferenceManager.getDefaultSharedPreferences(ExerciseVideoCategorywiseInfoActivity.this);
        editor = preferences.edit();

        setTitle(preferences.getString("category_name","")+" Video List");
        Toast.makeText(ExerciseVideoCategorywiseInfoActivity.this, "" + preferences.getString("id", ""), Toast.LENGTH_SHORT).show();

        lv_get_exercise_video_categorywise_info = findViewById(R.id.lv_exercise_video_categorywise_info);
        progress = findViewById(R.id.progress);
        list = new ArrayList<>();
        tv_no_record = findViewById(R.id.tv_no_record);

        getExerciseVideoCategorywiseInfo();

    }

    private void getExerciseVideoCategorywiseInfo() {
        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        params.put("category_id", preferences.getString("category_id", ""));
        client.post(Urls.getExerciseVideoCategorywiseInfo, params, new JsonHttpResponseHandler() {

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
                    JSONArray jsonArray = response.getJSONArray("getExerciseVideoCategorywiseInfo");
                    for (int i = 0; i < jsonArray.length(); i++) {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);
                        String id = jsonObject.getString("id");
                        String category_id = jsonObject.getString("category_id");
                        String video_title = jsonObject.getString("video_title");
                        String video_url = jsonObject.getString("video_url");

                        list.add(new POJOExerciseVideoCategorywiseInfo(id, category_id, video_title, video_url, preferences.getString("category_name", "")));

                    }

                    adapter = new ExerciseVideoCategorywiseInfoAdapter(list, ExerciseVideoCategorywiseInfoActivity.this, tv_no_record);
                    lv_get_exercise_video_categorywise_info.setAdapter(adapter);
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override
            public void onFailure(int statusCode, Header[] headers, Throwable throwable, JSONObject errorResponse) {
                super.onFailure(statusCode, headers, throwable, errorResponse);
                Toast.makeText(ExerciseVideoCategorywiseInfoActivity.this, "Could Not Connect", Toast.LENGTH_SHORT).show();
            }
        });
    }
}