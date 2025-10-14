
class Student{
    String name;
    String last;
    double grade;
    Student(String n,String l,double g){
        name = n;
        last = l;
        grade = g;
    }
    void display(){
        System.out.println("Name: " + name + " " + last + ", Grade: " + grade);
    }
}

class exo2_2_lab2{
    public static void main(String[] args){
        Student[] database = {new Student("faiz","hazma",10),new Student("nce","ko",15.1)};
        for (Student s : database) {
            s.display();
        }
    }
}