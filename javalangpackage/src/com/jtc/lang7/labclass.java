package com.jtc.lang7;

import java.util.Objects;

public class labclass {

    public static void main(String[] args) {

        System.out.println("******** hashCode() ********");

        Student st1 = new Student(101, "Sunil", 9876543210L);
        Student st2 = new Student(102, "Rahul", 9876543211L);
        Student st3 = new Student(101, "Sunil", 9876543210L);
        Student st4 = st1;

        System.out.println("st1 HashCode : " + st1.hashCode());
        System.out.println("st2 HashCode : " + st2.hashCode());
        System.out.println("st3 HashCode : " + st3.hashCode());
        System.out.println("st4 HashCode : " + st4.hashCode());

        System.out.println();

        System.out.println("******** == Operator ********");

        System.out.println("st1 == st2 : " + (st1 == st2));
        System.out.println("st1 == st3 : " + (st1 == st3));
        System.out.println("st1 == st4 : " + (st1 == st4));

        System.out.println();

        System.out.println("******** equals() ********");

        System.out.println("st1.equals(st2) : " + st1.equals(st2));
        System.out.println("st1.equals(st3) : " + st1.equals(st3));
        System.out.println("st1.equals(st4) : " + st1.equals(st4));

        System.out.println();

        System.out.println("******** toString() ********");

        System.out.println(st1);
        System.out.println(st2);

        System.out.println();

        System.out.println("******** getClass() ********");

        ClassService.showClassInfo(st1);

        System.out.println();

        Employee emp1 = new Employee(1, "Raj", 9876543210L);
        Employee emp2 = new Employee(2, "Amit", 9876543211L);

        System.out.println(emp1);
        System.out.println(emp2);
    }
}

class ClassService {

    static void showClassInfo(Object obj) {

        Class<?> cl = obj.getClass();

        System.out.println("Class Name   : " + cl.getName());
        System.out.println("Simple Name  : " + cl.getSimpleName());
        System.out.println("Package      : " + cl.getPackage());
        System.out.println("Super Class  : " + cl.getSuperclass());

        Class<?>[] interfaces = cl.getInterfaces();

        System.out.println("Interfaces :");

        for (Class<?> in : interfaces) {
            System.out.println(in.getName());
        }
    }
}

interface Inter1 {
}

interface Inter2 {
}

class Person {
}

class Student extends Person implements Inter1, Inter2 {

    private int sid;
    private String name;
    private long phone;

    public Student(int sid, String name, long phone) {

        this.sid = sid;
        this.name = name;
        this.phone = phone;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (obj == null || getClass() != obj.getClass())
            return false;

        Student st = (Student) obj;

        return sid == st.sid &&
               phone == st.phone &&
               Objects.equals(name, st.name);
    }

    @Override
    public int hashCode() {

        return Objects.hash(sid, name, phone);
    }

    @Override
    public String toString() {

        return "Student [sid=" + sid +
                ", name=" + name +
                ", phone=" + phone + "]";
    }
}

class Employee {

    private int eid;
    private String name;
    private long phone;

    public Employee(int eid, String name, long phone) {

        this.eid = eid;
        this.name = name;
        this.phone = phone;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (obj == null || getClass() != obj.getClass())
            return false;

        Employee emp = (Employee) obj;

        return eid == emp.eid &&
               phone == emp.phone &&
               Objects.equals(name, emp.name);
    }

    @Override
    public int hashCode() {

        return Objects.hash(eid, name, phone);
    }

    @Override
    public String toString() {

        return "Employee [eid=" + eid +
                ", name=" + name +
                ", phone=" + phone + "]";
    }
}