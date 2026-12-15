class Student 
{
    int id;
    String name;
    float stipend;

    Student(){}

    Student(int id, String name){
        this.id = id;
        this.name = name;
    }

    Student(int id, String name, float stipend){
        this.id = id;
        this.name = name;
        this.stipend = stipend;
    }

    void display(){
        System.out.println(this.id + " | " + this.name + " | " + this.stipend);
    }
}

class Activity_1 
{
    public static void main(String[] args) 
    {
        Student s1 = new Student();
        Student s2 = new Student(101, "John");
        Student s3 = new Student(102, "Jane", 1500.50f);

        s1.display();
        s2.display();
        s3.display();
    }
}