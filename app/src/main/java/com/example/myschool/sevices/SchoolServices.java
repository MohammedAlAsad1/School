package com.example.myschool.sevices;

import com.example.myschool.models.Grade;
import com.example.myschool.models.School;
import com.example.myschool.models.Student;
import com.example.myschool.models.Teacher;

import java.util.Locale;

public class SchoolServices {
    School school;

    public SchoolServices(School school) {
        this.school = school;
    }

    public School getSchool() {
        return school;
    }

    public void addStudent(){

        this.school.getStudents().add(new Student());
    }
    public void addTeatcher(Teacher teacher){
        this.school.getTeachers().add(new Teacher());
    }

    public void addGrade(Grade grade){
        this.school.getGrades().add(new Grade());
    }

    public void removeStudent(Student student){
        this.school.getStudents().remove(student);
    }
    public void removeTeacher(Teacher teacher){
        this.school.getTeachers().remove(teacher);
    }
    public void removeGrade(Grade grade){
        this.school.getGrades().remove(grade);
    }

    public Student getStudentByName(String name){
      Student a = null;
        for (Student student : this.school.getStudents()){
            if(student.getName().toUpperCase().equals(name.toUpperCase())){
                a = student;
                break;
            }
        }
        return a;
    }
    public Teacher getTeacherByName(String name){
        Teacher b = null;
        for (Teacher teacher: this.school.getTeachers()){
            if (teacher.getName().toUpperCase().equals(name.toUpperCase())){
               b = teacher;
                break;
            }
        }
        return b;
    }

        public Grade getGradeByCode(String code){
        Grade c = null;
        for (Grade grade: this.school.getGrades()){
            if (grade.getName().equals(code)){
                c = grade;
                break;
            }
        }
        return c;

    }


    public void addStudent(Student student) {
    }
}

