package com.mountreachsolution.personalhealthcaremonitoringapp.RequestForDiet;

public class POJOHospital {
    String id,hospital_image,hospital_name,hospital_mobile_no,hospital_email_id,hospital_address,hospital_country,
            hospital_state,hospital_city,hospital_specialist_in,hospital_qualification,hospital_achievements;

    public POJOHospital(String id, String hospital_image, String hospital_name, String hospital_mobile_no,
                        String hospital_email_id, String hospital_address, String hospital_country,
                        String hospital_state, String hospital_city, String hospital_specialist_in,
                        String hospital_qualification, String hospital_achievements) {
        this.id = id;
        this.hospital_image = hospital_image;
        this.hospital_name = hospital_name;
        this.hospital_mobile_no = hospital_mobile_no;
        this.hospital_email_id = hospital_email_id;
        this.hospital_address = hospital_address;
        this.hospital_country = hospital_country;
        this.hospital_state = hospital_state;
        this.hospital_city = hospital_city;
        this.hospital_specialist_in = hospital_specialist_in;
        this.hospital_qualification = hospital_qualification;
        this.hospital_achievements = hospital_achievements;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String gethospital_image() {
        return hospital_image;
    }

    public void sethospital_image(String hospital_image) {
        this.hospital_image = hospital_image;
    }

    public String gethospital_name() {
        return hospital_name;
    }

    public void sethospital_name(String hospital_name) {
        this.hospital_name = hospital_name;
    }

    public String gethospital_mobile_no() {
        return hospital_mobile_no;
    }

    public void sethospital_mobile_no(String hospital_mobile_no) {
        this.hospital_mobile_no = hospital_mobile_no;
    }

    public String gethospital_email_id() {
        return hospital_email_id;
    }

    public void sethospital_email_id(String hospital_email_id) {
        this.hospital_email_id = hospital_email_id;
    }

    public String gethospital_address() {
        return hospital_address;
    }

    public void sethospital_address(String hospital_address) {
        this.hospital_address = hospital_address;
    }

    public String gethospital_country() {
        return hospital_country;
    }

    public void sethospital_country(String hospital_country) {
        this.hospital_country = hospital_country;
    }

    public String gethospital_state() {
        return hospital_state;
    }

    public void sethospital_state(String hospital_state) {
        this.hospital_state = hospital_state;
    }

    public String gethospital_city() {
        return hospital_city;
    }

    public void sethospital_city(String hospital_city) {
        this.hospital_city = hospital_city;
    }

    public String gethospital_specialist_in() {
        return hospital_specialist_in;
    }

    public void sethospital_specialist_in(String hospital_specialist_in) {
        this.hospital_specialist_in = hospital_specialist_in;
    }

    public String gethospital_qualification() {
        return hospital_qualification;
    }

    public void sethospital_qualification(String hospital_qualification) {
        this.hospital_qualification = hospital_qualification;
    }

    public String gethospital_achievements() {
        return hospital_achievements;
    }

    public void sethospital_achievements(String hospital_achievements) {
        this.hospital_achievements = hospital_achievements;
    }
}
