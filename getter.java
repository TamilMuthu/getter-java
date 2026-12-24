import java.io.*;
import java.util.*;


class demo{
public static void main(String[] args){
Student s1 = new Student();
s1.setRollno(10);
s1.setName("Tamil");
s1.setMark(90);

System.out.println("Rollno: " + s1.getRollno());
System.out.println("Name: " + s1.getName());
System.out.println("Mark: " + s1.getMark());
}
}


class Student{

private int rollno;
private String name;
private int mark;

public void setRollno(int rollno){
this.rollno = rollno;
}

public void setName(String name){
this.name=name;
}


public void setMark(int mark){
this.mark=mark;
}

public int getRollno(){
return rollno;
}

public String getName(){
return name;
}

public int getMark(){
return mark;
}


}