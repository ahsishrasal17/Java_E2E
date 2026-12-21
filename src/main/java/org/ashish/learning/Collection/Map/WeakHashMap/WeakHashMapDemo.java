package org.ashish.learning.Collection.Map.WeakHashMap;

import java.util.WeakHashMap;

public class WeakHashMapDemo {

    static void main() {
        WeakHashMap<String, Image> weakHashMap = new WeakHashMap<>();
        weakHashMap.put(new String("img1"), new Image("Image 1"));
        weakHashMap.put( new String("img2"), new Image("Image 2"));
        System.out.println(weakHashMap);
        System.gc();
        simulateApplicationRunning();
        System.out.println("Cache After Running(Some entries may be cleared): " + weakHashMap);
    }

    public static void simulateApplicationRunning(){
        try{
            System.out.println("Simulating application...");
            Thread.sleep(10000);
        }catch (InterruptedException e){
            e.printStackTrace();
        }
    }
}



class Image{
    String name;

    public Image(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Image{" +
                "name='" + name + '\'' +
                '}';
    }
}
