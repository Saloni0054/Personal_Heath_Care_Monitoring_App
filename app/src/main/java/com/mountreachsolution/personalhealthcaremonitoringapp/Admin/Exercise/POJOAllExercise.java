package com.mountreachsolution.personalhealthcaremonitoringapp.Admin.Exercise;

public class POJOAllExercise {

    String id,exercise_category_image,exercise_category;

    public POJOAllExercise(String id, String exercise_category_image, String exercise_category) {
        this.id = id;
        this.exercise_category_image = exercise_category_image;
        this.exercise_category = exercise_category;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getExercise_category_image() {
        return exercise_category_image;
    }

    public void setExercise_category_image(String exercise_category_image) {
        this.exercise_category_image = exercise_category_image;
    }

    public String getExercise_category() {
        return exercise_category;
    }

    public void setExercise_category(String exercise_category) {
        this.exercise_category = exercise_category;
    }
}
