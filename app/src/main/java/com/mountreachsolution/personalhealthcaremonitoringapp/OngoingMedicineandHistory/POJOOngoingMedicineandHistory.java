package com.mountreachsolution.personalhealthcaremonitoringapp.OngoingMedicineandHistory;

public class POJOOngoingMedicineandHistory {

    String id,medicine_image,problem,date_time,precaution;

    public POJOOngoingMedicineandHistory(String id, String medicine_image, String problem, String date_time, String precaution) {
        this.id = id;
        this.medicine_image = medicine_image;
        this.problem = problem;
        this.date_time = date_time;
        this.precaution = precaution;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getMedicine_image() {
        return medicine_image;
    }

    public void setMedicine_image(String medicine_image) {
        this.medicine_image = medicine_image;
    }

    public String getProblem() {
        return problem;
    }

    public void setProblem(String problem) {
        this.problem = problem;
    }

    public String getDate_time() {
        return date_time;
    }

    public void setDate_time(String date_time) {
        this.date_time = date_time;
    }

    public String getPrecaution() {
        return precaution;
    }

    public void setPrecaution(String precaution) {
        this.precaution = precaution;
    }
}
