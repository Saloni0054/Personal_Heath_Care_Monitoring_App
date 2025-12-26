package com.mountreachsolution.personalhealthcaremonitoringapp.ExerciseVideo.ExerciseVideoCategorywiseInfo;

public class POJOExerciseVideoCategorywiseInfo {

    String id,cateory_id,video_title,video_url,category_name;

    public POJOExerciseVideoCategorywiseInfo(String id, String cateory_id, String video_title, String video_url, String category_name) {
        this.id = id;
        this.cateory_id = cateory_id;
        this.video_title = video_title;
        this.video_url = video_url;
        this.category_name = category_name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCateory_id() {
        return cateory_id;
    }

    public void setCateory_id(String cateory_id) {
        this.cateory_id = cateory_id;
    }

    public String getVideo_title() {
        return video_title;
    }

    public void setVideo_title(String video_title) {
        this.video_title = video_title;
    }

    public String getVideo_url() {
        return video_url;
    }

    public void setVideo_url(String video_url) {
        this.video_url = video_url;
    }

    public String getCategory_name() {
        return category_name;
    }

    public void setCategory_name(String category_name) {
        this.category_name = category_name;
    }
}
