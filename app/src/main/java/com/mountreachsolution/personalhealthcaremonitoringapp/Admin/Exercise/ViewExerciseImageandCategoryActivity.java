package com.mountreachsolution.personalhealthcaremonitoringapp.Admin.Exercise;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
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

public class ViewExerciseImageandCategoryActivity extends AppCompatActivity {

    List<POJOAllExercise> list;
    ListView lv_all_Exercise;
    TextView tv_no_records;
    ProgressBar progressBar;
    ExerciseAdapter adapter;
    SharedPreferences preferences;
    SharedPreferences.Editor editor;
    FloatingActionButton fab;
    private SearchView etSearchText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_exercise_imageand_category);

        setTitle("View Exercise");
        etSearchText = findViewById(R.id.etSearchCategory);
        list = new ArrayList<>();
        lv_all_Exercise =  findViewById(R.id.lv_all_exercise);
        tv_no_records =  findViewById(R.id.tv_no_records);
        progressBar =  findViewById(R.id.progressBar);

        fab = findViewById(R.id.fab1);

        getAllExercise();

        etSearchText.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                searchExercise(query);
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                searchExercise(newText);
                return true;
            }
        });

        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent1 = new Intent(ViewExerciseImageandCategoryActivity.this, AddExerciseCategoryandImageActivity.class);
                startActivity(intent1);
            }
        });
    }

    private void searchExercise(String query) {

        List<POJOAllExercise> tempcenterlist = new ArrayList();
        tempcenterlist.clear();

        for (POJOAllExercise d : list) {
            if (d.getExercise_category().toUpperCase().contains(query.toUpperCase()))
                tempcenterlist.add(d);
        }

        adapter = new ExerciseAdapter(tempcenterlist,ViewExerciseImageandCategoryActivity.this);
        lv_all_Exercise.setAdapter(adapter);

    }

    public void getAllExercise()
    {
        AsyncHttpClient client = new AsyncHttpClient();
        RequestParams params = new RequestParams();

        client.post(Urls.urlGetAllExercise, params, new JsonHttpResponseHandler(){

            public void onStart()
            {
                progressBar.setVisibility(View.VISIBLE);
                super.onStart();
            }

            public void onSuccess(int statusCode, Header[] headers, JSONObject response)
            {
                try {
                    progressBar.setVisibility(View.GONE);
                    JSONArray jarry = response.getJSONArray("getAllExercise");
                    if (jarry.isNull(0))
                    {
                        tv_no_records.setVisibility(View.VISIBLE);
                        tv_no_records.setText("No Exercise Available. \n Add Using Below Button");
                    }

                    for (int i = 0; i < jarry.length(); i++){
                        JSONObject jsonObject = jarry.getJSONObject(i);
                        String id = jsonObject.getString("id");
                        String exercise_category_image = jsonObject.getString("exercise_category_image");
                        String exercise_category = jsonObject.getString("exercise_category");

                        list.add(new POJOAllExercise(id,exercise_category_image,exercise_category));
                    }

                    adapter = new ExerciseAdapter(list, ViewExerciseImageandCategoryActivity.this);
                    lv_all_Exercise.setAdapter(adapter);

                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            public void onFailure(int statusCode, Header[] headers, String res, Throwable t)
            {
                Toast.makeText(ViewExerciseImageandCategoryActivity.this, "could not connect", Toast.LENGTH_LONG).show();

            }

        });

    }


}