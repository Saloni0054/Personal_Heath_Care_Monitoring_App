package com.mountreachsolution.personalhealthcaremonitoringapp.MyBooking;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatButton;
import androidx.recyclerview.widget.RecyclerView;

import com.mountreachsolution.personalhealthcaremonitoringapp.Comman.Urls;
import com.mountreachsolution.personalhealthcaremonitoringapp.R;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class MyBookingAdapter extends RecyclerView.Adapter<MyBookingAdapter.ViewHolder> {
    ArrayList<String> idArrayList,hospitalImageArrayList,hospitalNameArrayList, hospitalMobileNoArrayList,
            hospitalAddressArrayList, hospitalQualificationArrayList, hospitalSpecialistArrayList,
            hospitalCityArrayList, customerProblemArrayList, customerDateArrayList, customerTimeArrayList;
    Activity activity;
    LayoutInflater inflater;

    public MyBookingAdapter(Activity activity, ArrayList<String> idArrayList,
                            ArrayList<String> hospitalImageArrayList,
                            ArrayList<String> hospitalNameArrayList,
                            ArrayList<String> hospitalMobileNoArrayList,
                            ArrayList<String> hospitalAddressArrayList,
                            ArrayList<String> hospitalQualificationArrayList,
                            ArrayList<String> hospitalSpecialistArrayList,
                            ArrayList<String> hospitalCityArrayList, ArrayList<String> customerProblemArrayList,
                            ArrayList<String> customerDateArrayList, ArrayList<String> customerTimeArrayList) {
        this.activity = activity;
        inflater = LayoutInflater.from(activity);
        this.idArrayList = idArrayList;
        this.hospitalImageArrayList = hospitalImageArrayList;
        this.hospitalNameArrayList = hospitalNameArrayList;
        this.hospitalMobileNoArrayList = hospitalMobileNoArrayList;
        this.hospitalAddressArrayList = hospitalAddressArrayList;
        this.hospitalQualificationArrayList = hospitalQualificationArrayList;
        this.hospitalSpecialistArrayList = hospitalSpecialistArrayList;
        this.hospitalCityArrayList = hospitalCityArrayList;
        this.customerProblemArrayList = customerProblemArrayList;
        this.customerDateArrayList = customerDateArrayList;
        this.customerTimeArrayList = customerTimeArrayList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.lv_my_booking, null);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull final ViewHolder holder, final int position) {
        holder.tv_hospital_name.setText(hospitalNameArrayList.get(position));
        holder.tv_hospital_mobile_no.setText((hospitalMobileNoArrayList.get(position)));
        holder.tv_hospital_address.setText(hospitalAddressArrayList.get(position));
        holder.tv_hospital_qualification.setText(hospitalQualificationArrayList.get(position));
        holder.tv_hospital_specialist.setText(hospitalSpecialistArrayList.get(position));
        holder.tv_hospital_city.setText(hospitalCityArrayList.get(position));
        holder.tv_customer_problem.setText(customerProblemArrayList.get(position));
        holder.tv_customer_booking_date.setText(customerDateArrayList.get(position));
        holder.tv_customer_booking_time.setText(customerTimeArrayList.get(position));

        Picasso.get().load(Urls.OnlineImageAddress+""+hospitalImageArrayList.get(position)).placeholder(R.drawable.profileimage)
                .error(R.drawable.image_not_load).into(holder.img_hospital_image);
    }

    @Override
    public int getItemCount() {
        return idArrayList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView tv_hospital_name,tv_hospital_mobile_no,tv_hospital_address,tv_hospital_qualification,
        tv_hospital_specialist,tv_hospital_city,tv_customer_problem,tv_customer_booking_date,tv_customer_booking_time;
        ImageView img_hospital_image;
        AppCompatButton btn_view_details;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            img_hospital_image = itemView.findViewById(R.id.rv_my_booking_hospital_image);
            tv_hospital_name = itemView.findViewById(R.id.tv_rv_my_booking_hospital_name);
            tv_hospital_mobile_no = itemView.findViewById(R.id.tv_rv_my_booking_hospital_mobile_no);
            tv_hospital_address = itemView.findViewById(R.id.tv_rv_my_booking_hospital_address);
            tv_hospital_qualification = itemView.findViewById(R.id.tv_rv_my_booking_hospital_qualification);
            tv_hospital_specialist = itemView.findViewById(R.id.tv_rv_my_booking_hospital_specialist_in);
            tv_hospital_city = itemView.findViewById(R.id.tv_rv_my_booking_hospital_city);
            tv_customer_problem = itemView.findViewById(R.id.tv_rv_my_booking_customer_problem);
            tv_customer_booking_date = itemView.findViewById(R.id.tv_rv_my_booking_customer_booking_date);
            tv_customer_booking_time = itemView.findViewById(R.id.tv_rv_my_booking_customer_time);
        }
    }
}