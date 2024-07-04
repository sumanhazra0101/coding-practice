package org.example.Springcontroller;

import java.util.ArrayList;

public class Details {
    private static ArrayList<Details> Details = new ArrayList<>();
    private String name;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    private int age;

    Details(String name,int age){
        this.name = name;
        this.age = age;
    }
    public void insert(){
        Details.add(this);
    }
    public static Details returnByName(String name){
        for(Details detail : Details){
            if(detail.name.equals(name)){
                return detail;
            }
        }
        return null;
    }

    public String toString(){
        return "the details is: name: "+this.name +" age: "+this.age;
    }

}
