import java.util.*;
class Student {
String name;
int rollno;

Student(String name,int rollno) {
this.name=name;
this.rollno=rollno;
}
}

class stu {
public static void main(String[] args) {
ArrayList<Student> list=new ArrayList<>();

list.add(new Student("Anbu",101));
list.add(new Student("Kavi",102));

for(Student s:list) {
System.out.println(s.rollno+" "+s.name);
}
}
}
