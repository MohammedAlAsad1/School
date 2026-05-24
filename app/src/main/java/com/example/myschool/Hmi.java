package com.example.myschool;

import com.example.myschool.models.Person;
import com.example.myschool.models.School;
import com.example.myschool.models.Student;
import com.example.myschool.models.Teacher;
import com.example.myschool.sevices.SchoolServices;
import com.example.myschool.tools.Actions;
import java.util.Scanner;
public class Hmi {
    private static SchoolServices schoolServices;
    public static void start() {
        Scanner scanner = new Scanner(System.in);
        School school = Hmi.createSchool();
        System.out.println(" Welcome to " + school.getName() + " in " + school.getAddress());
        String action;
        do {
            System.out.println("What do you want to do ? ");
            action = scanner.next();
            switch (action) {
                case "addStudent":
                    Hmi.addStudent();
                    break;
                case "printAllStudents":
                    Hmi.printAllStudents();
                    break;
                case "addTeacher":
                    Hmi.addTeacher();
                    break;
                case "printAllTeachers":
                    Hmi.printAllTeachers();
                    break;
                case "findPersonByName":
                    Hmi.printDataPersonByName(Actions.STUDENT);
                    break;
                case "findTeacherByName":
                    Hmi.printDataPersonByName(Actions.TEACHER);

                    break;
                case "removeStudent":
                    Hmi.removePerson(Actions.STUDENT);
                    break;
                case "removeTeacher":
                    Hmi.removePerson(Actions.TEACHER);
                    break;
            }
        } while (!action.equals("exit"));
    }
    private static School createSchool() {
        School school = new School();
        school.setName("GeelAlWehda");
        school.setAddress("AlQeda");
        school.setPhoneNumber("777777000");
        Hmi.schoolServices = new SchoolServices(school);
        return school;
    }
    private static void addStudent() {
        Scanner reader = new Scanner(System.in);
        Student student = new Student();
        System.out.println("Please enter the name");
        student.setName(reader.next());
        System.out.println("Please enter the age");
        student.setAge(reader.nextInt());
        System.out.println("Please enter the phone number");
        student.setParentPhoneNumber(reader.next());
        Hmi.schoolServices.addStudent(student);
    }
    private static void addTeacher() {
        Scanner reader = new Scanner(System.in);
        Teacher teacher = new Teacher();
        System.out.println("Please enter the name");
        teacher.setName(reader.next());
        System.out.println("Please enter the age");
        teacher.setAge(reader.nextInt());
        System.out.println("Please enter salary");
        teacher.setSalary(reader.nextFloat());
        Hmi.schoolServices.addTeatcher(teacher);
    }
    public static void printAllStudents() {
        for (Student student : Hmi.schoolServices.getSchool().getStudents()) {
            System.out.println(student.getData());
        }
    }
    public static void printAllTeachers () {
        for (Teacher teacher : Hmi.schoolServices.getSchool().getTeachers()) {
            System.out.println(teacher.getData());
        }
    }
    private static void printDataPersonByName(Actions action) {
        Person p = Hmi.findPersonByName(action);
        Hmi.printDataPerson(p);
    }
    private static void printDataPerson(Person person){
        if (person == null) {
            System.out.println("Not found!");
        } else {
            System.out.println(person.getData());
        }
    }
    private static Person findPersonByName(Actions action) {
        Scanner reader = new Scanner(System.in);
        System.out.println("Please enter name ");
        String name = reader.next();
        Person p;
        if (action == Actions.STUDENT){
            p = Hmi.schoolServices.getTeacherByName(name);
        }else {
            p = Hmi.schoolServices.getStudentByName(name);
        }
        return p;
    }
    private static void removePerson(Actions action){
        Person p =Hmi.findPersonByName(action);
        if (p instanceof Student){
            Hmi.schoolServices.removeStudent((Student) p);
        }else {
            Hmi.schoolServices.removeTeacher((Teacher) p);
        }
    }
}
