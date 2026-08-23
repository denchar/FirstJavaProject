package org.example;

import java.io.Serializable;
import java.util.List;

public class Student {
    private String studentName;
    private List<Book> bookList;


    public Student(String studentName, List<Book> bookList) {
        this.studentName = studentName;
        this.bookList = bookList;
    }


    @Override
    public String toString() {
        return studentName + ", " + bookList.toString() + "\r";
    }

    public List<Book> getBookList() {
        return bookList;
    }
    public String getStudentName(){
        return studentName;
    }

}

