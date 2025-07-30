package com.example;

public class Course {
    private int _id;
    private String _name;
    private String _description;
    private String _author_name;

    public Course(int id, String name, String description, String author_name) {
        _id = id;
        _name = name;
        _description = description;
        _author_name = author_name;
    }

    public String toString() {
        return "id: " + _id +
                "\nName: " + _name +
                "\nDescription: " + _description +
                "\nAuthor: " + _author_name;
    }
}
