package com.mountreachsolution.personalhealthcaremonitoringapp.Admin.Patient;

public class POJOAllPatient {
    String id,profile_pic,name,mobile_no,email,weight,dob,gender,marrital_status,username;

    public POJOAllPatient(String id, String profile_pic, String name, String mobile_no, String email, String weight, String dob, String gender, String marrital_status, String username) {
        this.id = id;
        this.profile_pic = profile_pic;
        this.name = name;
        this.mobile_no = mobile_no;
        this.email = email;
        this.weight = weight;
        this.dob = dob;
        this.gender = gender;
        this.marrital_status = marrital_status;
        this.username = username;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getProfile_pic() {
        return profile_pic;
    }

    public void setProfile_pic(String profile_pic) {
        this.profile_pic = profile_pic;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMobile_no() {
        return mobile_no;
    }

    public void setMobile_no(String mobile_no) {
        this.mobile_no = mobile_no;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getWeight() {
        return weight;
    }

    public void setWeight(String weight) {
        this.weight = weight;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getMarrital_status() {
        return marrital_status;
    }

    public void setMarrital_status(String marrital_status) {
        this.marrital_status = marrital_status;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
}
