package model;

public class Student {

    private int id;
    private String name;
    private int age;
    private String course;

    public Student(int id, String name, int age, String course) { //CONSTRUCTOR

       this.id = id;
       this.name =name;
       this.age = age;
       this.course = course;

    }

    //GETTERS (getID, getName, getAge, getCourse)
    public int getId() {return id;}

    public String getName() {return name;}

    public int getAge() {return age;}

    public String getCourse() {return course;}

    //SETTERS
    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public void displayStudent() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
    }


}
