package model;

import java.io.Serializable;

public class Student implements Serializable {
    private int id;
    private String name;
    private int age;
    private double marks;

    public Student(int id, String name, int age, double marks)
    {
        this.id = id;
        this.name = name;
        this.age = age;
        this.marks = marks;
    }
    //Getters and Setters
    public int getId() {
        return id;
    }
    public String getName()
    {
        return name;
    }
    public int getAge(){
        return age;
    }
    public double getMarks(){
        return marks;
    }

    public void setName(String name)
    {
        this.name = name;
    }
    public void setAge(int age){
        this.age = age;
    }
    public void setMarks(double marks){
        this.marks = marks;
    }

    public String toString(){
        return id + " | " + name + " | " + age + " | " + marks;
    }


}
