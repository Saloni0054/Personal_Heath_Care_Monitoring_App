package com.mountreachsolution.personalhealthcaremonitoringapp.ExerciseVideo.ExerciseVideoCategory;

public class POJOExerciseVideoCategory {

    String id,cateory_image,category_name;

    public POJOExerciseVideoCategory(String id, String cateory_image, String category_name) {
        this.id = id;
        this.cateory_image = cateory_image;
        this.category_name = category_name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCateory_image() {
        return cateory_image;
    }

    public void setCateory_image(String cateory_image) {
        this.cateory_image = cateory_image;
    }

    public String getCategory_name() {
        return category_name;
    }

    public void setCategory_name(String category_name) {
        this.category_name = category_name;
    }
}
