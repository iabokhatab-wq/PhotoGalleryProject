package com.example.PhotoGalleryProject; // اترك هذا السطر كما هو في ملفك

import java.util.ArrayList;
import java.util.List;

// 1. كلاس لتمثيل الصورة
class Image {
    String title;
    String category;

    public Image(String title, String category) {
        this.title = title;
        this.category = category;
    }

    public void showDetails() {
        System.out.println("الصورة: " + title + " | التصنيف: " + category);
    }
}

// 2. مدير المعرض بنمط Singleton
class GalleryManager {
    private static GalleryManager instance;
    private List<Image> images = new ArrayList<>();

    private GalleryManager() {} 

    public static GalleryManager getInstance() {
        if (instance == null) {
            instance = new GalleryManager();
        }
        return instance;
    }

    public void addImage(String title, String cat) {
        images.add(new Image(title, cat));
    }

    public void displayGallery() {
        System.out.println("--- معرض الصور التفاعلي يعمل بنجاح ---");
        for (Image img : images) {
            img.showDetails();
        }
    }
}

// 3. الكلاس الأساسي (تم تغيير الاسم لـ App ليطابق اسم ملفك)
public class App { 
    public static void main(String[] args) {
        GalleryManager myGallery = GalleryManager.getInstance();
        
        myGallery.addImage("صورة الطبيعة", "طبيعة");
        myGallery.addImage("صورة القدس", "معالم");

        myGallery.displayGallery();
    }
}