package com.mountreachsolution.personalhealthcaremonitoringapp.Admin.Appointment;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.mountreachsolution.personalhealthcaremonitoringapp.Comman.Urls;
import com.mountreachsolution.personalhealthcaremonitoringapp.R;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class MyAppointmentAdapter extends RecyclerView.Adapter<MyAppointmentAdapter.ViewHolder> {
    ArrayList<String> idArrayList,customerNameArrayList, customerMobileNoArrayList,
            customerEmailIDArrayList, customerWeightArrayList, customerDOBArrayList,
            customerGenderArrayList,customerMarritalStatusArrayList,customerProblemArrayList,
            customerDateArrayList, customerTimeArrayList, customerusernameArrayList,customerProfilepPicArrayList;

    Activity activity;
    LayoutInflater inflater;

    public MyAppointmentAdapter(Activity activity,ArrayList<String> idArrayList, ArrayList<String> customerNameArrayList,
                                ArrayList<String> customerMobileNoArrayList, ArrayList<String> customerEmailIDArrayList,
                                ArrayList<String> customerWeightArrayList, ArrayList<String> customerDOBArrayList,
                                ArrayList<String> customerGenderArrayList, ArrayList<String> customerMarritalStatusArrayList,
                                ArrayList<String> customerProblemArrayList, ArrayList<String> customerDateArrayList,
                                ArrayList<String> customerTimeArrayList, ArrayList<String> customerusernameArrayList,
                                ArrayList<String> customerProfilepPicArrayList) {
        this.activity = activity;
        inflater = LayoutInflater.from(activity);
        this.idArrayList = idArrayList;
        this.customerNameArrayList = customerNameArrayList;
        this.customerMobileNoArrayList = customerMobileNoArrayList;
        this.customerEmailIDArrayList = customerEmailIDArrayList;
        this.customerWeightArrayList = customerWeightArrayList;
        this.customerDOBArrayList = customerDOBArrayList;
        this.customerGenderArrayList = customerGenderArrayList;
        this.customerMarritalStatusArrayList = customerMarritalStatusArrayList;
        this.customerProblemArrayList = customerProblemArrayList;
        this.customerDateArrayList = customerDateArrayList;
        this.customerTimeArrayList = customerTimeArrayList;
        this.customerusernameArrayList = customerusernameArrayList;
        this.customerProfilepPicArrayList = customerProfilepPicArrayList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.rv_my_appointment, null);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull final ViewHolder holder, final int position) {
        holder.tv_customer_name.setText(customerNameArrayList.get(position));
        holder.tv_customer_mobile_no.setText((customerMobileNoArrayList.get(position)));
        holder.tv_customer_email_id.setText(customerEmailIDArrayList.get(position));
        holder.tv_customer_weight.setText(customerWeightArrayList.get(position));
        holder.tv_customer_dob.setText(customerDOBArrayList.get(position));
        holder.tv_customer_gender.setText(customerGenderArrayList.get(position));
        holder.tv_customer_marrital_status.setText(customerMarritalStatusArrayList.get(position));
        holder.tv_customer_problem.setText(customerProblemArrayList.get(position));
        holder.tv_customer_booking_date.setText(customerDateArrayList.get(position));
        holder.tv_customer_booking_time.setText(customerTimeArrayList.get(position));

//        Toast.makeText(activity, "Profile Pic"+customerProfilepPicArrayList.get(position), Toast.LENGTH_SHORT).show();
//        Picasso.get().load(Urls.OnlineImageAddress+customerProfilepPicArrayList.get(position))
//                .placeholder(R.drawable.profileimage)
//                .error(R.drawable.profileimage).into(holder.img_patient_image);



    }

    @Override
    public int getItemCount() {
        return idArrayList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView tv_customer_name,tv_customer_mobile_no,tv_customer_email_id,tv_customer_weight,
                tv_customer_dob,tv_customer_gender,tv_customer_marrital_status,
                tv_customer_problem,tv_customer_booking_date,tv_customer_booking_time;
        ImageView img_patient_image;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            img_patient_image = itemView.findViewById(R.id.img_my_appointment_patient_profile_pic);
            tv_customer_name = itemView.findViewById(R.id.tv_rv_my_booking_customer_name);
            tv_customer_mobile_no = itemView.findViewById(R.id.tv_rv_my_booking_customer_mobile_no);
            tv_customer_email_id = itemView.findViewById(R.id.tv_rv_my_booking_customer_email_id);
            tv_customer_weight = itemView.findViewById(R.id.tv_rv_my_booking_customer_weight);
            tv_customer_dob = itemView.findViewById(R.id.tv_rv_my_booking_customer_dob);
            tv_customer_gender = itemView.findViewById(R.id.tv_rv_my_booking_customer_gender);
            tv_customer_marrital_status = itemView.findViewById(R.id.tv_rv_my_booking_customer_marrital_status);
            tv_customer_problem = itemView.findViewById(R.id.tv_rv_my_booking_customer_problem);
            tv_customer_booking_date = itemView.findViewById(R.id.tv_rv_my_booking_customer_booking_date);
            tv_customer_booking_time = itemView.findViewById(R.id.tv_rv_my_booking_customer_time);
        }
    }
}