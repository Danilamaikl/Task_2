package models;

import com.google.gson.annotations.SerializedName;

public class Ingredient {

    public String getId() {
        return id;
    }

    @SerializedName("_id")
    private String id;


}
