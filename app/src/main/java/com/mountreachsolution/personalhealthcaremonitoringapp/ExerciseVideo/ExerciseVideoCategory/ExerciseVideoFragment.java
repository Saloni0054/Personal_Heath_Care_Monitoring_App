package com.mountreachsolution.personalhealthcaremonitoringapp.ExerciseVideo.ExerciseVideoCategory;

import android.content.SharedPreferences;
import android.os.Bundle;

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

public class ExerciseVideoFragment extends Fragment {

    List<POJOExerciseVideoCategory> list;
    ExerciseVideoCategoryAdapter adapter;
    ListView lv_get_exercise_video;
    ProgressBar progress;
    TextView tv_no_record;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_exercise_video, container, false);

        preferences = PreferenceManager.getDefaultSharedPreferences(getActivity());
        editor = preferences.edit();
        Toast.makeText(getActivity(), "" + preferences.getString("id", ""), Toast.LENGTH_SHORT).show();

        lv_get_exercise_video = view.findViewById(R.id.lv_exercise_video_category);
        progress = view.findViewById(R.id.progress);
        list = new ArrayList<>();
        tv_no_record = view.findViewById(R.id.tv_no_record);

        getExerciseVideoCategory();

        return view;
    }

    private void getExerciseVideoCategory() {
        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        client.post(Urls.getExerciseVideoCategory, params, new JsonHttpResponseHandler() {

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
                    JSONArray jsonArray = response.getJSONArray("getExerciseVideoCategory");
                    for (int i = 0; i < jsonArray.length(); i++) {
                        JSONObject jsonObject = jsonArray.getJSONObject(i);
                        String id = jsonObject.getString("id");
                        String exercise_category_image = jsonObject.getString("exercise_category_image");
                        String exercise_category = jsonObject.getString("exercise_category");

                        list.add(new POJOExerciseVideoCategory(id,exercise_category_image, exercise_category));

                    }

                    adapter = new ExerciseVideoCategoryAdapter(list, getActivity(), tv_no_record);
                    lv_get_exercise_video.setAdapter(adapter);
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