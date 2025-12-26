package com.mountreachsolution.personalhealthcaremonitoringapp.RequestForDiet;

import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.app.ProgressDialog;
import android.app.TimePickerDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.TextView;
import android.widget.TimePicker;
import android.widget.Toast;

import com.android.volley.DefaultRetryPolicy;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.textfield.TextInputEditText;
import com.mountreachsolution.personalhealthcaremonitoringapp.Comman.Urls;
import com.mountreachsolution.personalhealthcaremonitoringapp.R;

import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class FixedAppointmentActivity extends AppCompatActivity {

    TextInputEditText tie_problem;
    TextView tv_hospital_name,tv_hospital_address,tv_hospital_qualification,tv_hospital_specailist,tv_hospital_city,
            tv_booking_date,tv_booking_time;
    Button btn_book_appointment;
    ProgressDialog progressDialog;

    SharedPreferences preferences;
    SharedPreferences.Editor editor;
    String hospital_id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_fixed_appointment);
        setTitle("Fixed Appointment");

        preferences = PreferenceManager.getDefaultSharedPreferences(FixedAppointmentActivity.this);
        editor = preferences.edit();

        tie_problem = findViewById(R.id.tie_fixed_meeting_appointment_problem);
        tv_hospital_name = findViewById(R.id.tv_fixed_meeting_hospital_name);
        tv_hospital_address = findViewById(R.id.tv_fixed_meeting_hospital_address);
        tv_hospital_qualification = findViewById(R.id.tv_fixed_meeting_hospital_qualification);
        tv_hospital_specailist = findViewById(R.id.tv_fixed_meeting_hospital_specialist_in);
        tv_hospital_city = findViewById(R.id.tv_fixed_meeting_hospital_city);
        tv_booking_date = findViewById(R.id.tv_fixed_meeting_date);
        tv_booking_time = findViewById(R.id.tv_fixed_meeting_time);
        btn_book_appointment = findViewById(R.id.btn_fixed_meeting_appointment_appointment);

        Intent intent = getIntent();
        hospital_id = intent.getStringExtra("hospital_id");
        String hospital_name = intent.getStringExtra("hospital_name");
        String hospital_address = intent.getStringExtra("hospital_address");
        String hospital_qualification = intent.getStringExtra("hospital_qualification");
        String hospital_specialist = intent.getStringExtra("hospital_specialist");
        String hospital_city = intent.getStringExtra("hospital_city");

        Toast.makeText(this, ""+hospital_id, Toast.LENGTH_SHORT).show();

        tv_hospital_name.setText(hospital_name);
        tv_hospital_address.setText(hospital_address);
        tv_hospital_qualification.setText(hospital_qualification);
        tv_hospital_specailist.setText(hospital_specialist);
        tv_hospital_city.setText(hospital_city);

        tv_booking_date.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // on below line we are getting
                // the instance of our calendar.
                final Calendar c = Calendar.getInstance();

                // on below line we are getting
                // our day, month and year.
                int year = c.get(Calendar.YEAR);
                int month = c.get(Calendar.MONTH);
                int day = c.get(Calendar.DAY_OF_MONTH);

                // on below line we are creating a variable for date picker dialog.
                DatePickerDialog datePickerDialog = new DatePickerDialog(
                        // on below line we are passing context.
                        FixedAppointmentActivity.this,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker view, int year,
                                                  int monthOfYear, int dayOfMonth) {
                                // on below line we are setting date to our text view.
                                tv_booking_date.setText(dayOfMonth + "-" + (monthOfYear + 1) + "-" + year);

                            }
                        },
                        // on below line we are passing year,
                        // month and day for selected date in our date picker.
                        year, month, day);
                // at last we are calling show to
                // display our date picker dialog.
                datePickerDialog.show();
            }
        });

        // on below line we are adding click
        // listener for our pick date button
        tv_booking_time.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // on below line we are getting the
                // instance of our calendar.
                // Getting the current current time
                Date date = new Date();
                // set format in 12 hours
                SimpleDateFormat formatTime = new SimpleDateFormat("hh.mm aa");
                // hh = hours in 12hr format
                // mm = minutes
                // aa = am/pm
                // display time as per format
                String time = formatTime.format(
                        date); // changing the format of 'date'

                // display time as per format
                System.out.println(
                        "Current Time in AM/PM Format is : " + time);
                Toast.makeText(FixedAppointmentActivity.this, ""+time, Toast.LENGTH_SHORT).show();
                final Calendar c = Calendar.getInstance();

                // on below line we are getting our hour, minute.
                int hour = c.get(Calendar.HOUR_OF_DAY);
                int minute = c.get(Calendar.MINUTE);

                // on below line we are initializing our Time Picker Dialog
                TimePickerDialog timePickerDialog = new TimePickerDialog(FixedAppointmentActivity.this,
                        new TimePickerDialog.OnTimeSetListener() {
                            @Override
                            public void onTimeSet(TimePicker view, int hourOfDay,
                                                  int minute) {
                                // on below line we are setting selected time
                                // in our text view.
                                tv_booking_time.setText(hourOfDay + ":" + minute);
                            }
                        }, hour, minute, true);
                // at last we are calling show to
                // display our time picker dialog.
                timePickerDialog.show();
            }
        });

        btn_book_appointment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (tie_problem.getText().toString().equals("") || tie_problem.getText().toString().isEmpty()) {
                    tie_problem.setError("Please Enter Your Problem");
                } else if (tv_booking_date.getText().toString().equals("") || tv_booking_date.getText().toString().isEmpty()) {
                    tv_booking_date.setError("Select Your Date");
                } else if (tv_booking_time.getText().toString().equals("") || tv_booking_time.getText().toString().isEmpty()) {
                    tv_booking_time.setError("Select Your Time");
                } else {
                    progressDialog = new ProgressDialog(FixedAppointmentActivity.this);
                    progressDialog.setTitle("Booking Your Appointment");
                    progressDialog.setCancelable(true);
                    progressDialog.setCanceledOnTouchOutside(true);
                    progressDialog.setMessage("Please Wait...");
                    progressDialog.show();
                    bookMyAppointment();
                }
            }
        });
    }

    private void bookMyAppointment() {
        StringRequest stringRequest = new StringRequest(Request.Method.POST, Urls.urlBookMyAppointment,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {

                        try {
                            JSONObject obj = new JSONObject(response);
                            String success = obj.getString("success");

                            if (success.equals("1")) {
                                Toast.makeText(FixedAppointmentActivity.this, response, Toast.LENGTH_SHORT).show();
                                Intent i = new Intent(FixedAppointmentActivity.this, ThankYouActivity.class);
                                startActivity(i);
                                finish();
                                Toast.makeText(FixedAppointmentActivity.this, "Appointment Successfully Book", Toast.LENGTH_SHORT).show();
                                progressDialog.dismiss();
                            } else {
                                String message = obj.getString("message");
                                Toast.makeText(FixedAppointmentActivity.this, message, Toast.LENGTH_SHORT).show();
                                Toast.makeText(FixedAppointmentActivity.this, response, Toast.LENGTH_SHORT).show();
                                progressDialog.dismiss();
                            }

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }

                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(FixedAppointmentActivity.this, error.toString(), Toast.LENGTH_SHORT).show();
                        progressDialog.dismiss();
                    }
                }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<String, String>();
                params.put("id", preferences.getString("customer_id", ""));
                params.put("hospital_id", hospital_id);
                params.put("problem", tie_problem.getText().toString());
                params.put("booking_date", tv_booking_date.getText().toString());
                params.put("booking_time", tv_booking_time.getText().toString());
                return params;
            }
        };

        stringRequest.setRetryPolicy(new DefaultRetryPolicy(20 * 1000, 1, 1.0f));
        RequestQueue requestQueue = Volley.newRequestQueue(FixedAppointmentActivity.this);
        requestQueue.add(stringRequest);

    }
}