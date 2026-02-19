package com.example.ex11062;

public class Costume {
    private int image;
    private String name;
    private String category;
    private int level;
    private String Accessories;

    public Costume(int image, String name, String category, int level, String accessories) {
        this.image = image;
        this.name = name;
        this.category = category;
        this.level = level;
        Accessories = accessories;
    }

    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public String getAccessories() {
        return Accessories;
    }

    public void setAccessories(String accessories) {
        Accessories = accessories;
    }
}
