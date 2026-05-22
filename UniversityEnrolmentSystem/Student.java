/*
Q1 — Constructor [Scenario-Based] 🎯

Tum ek University Enrollment System bana rahe ho.
Student class banao jisme:

Fields: name, rollNo, cgpa
Default constructor jo cgpa = 0.0 set kare
Parameterized constructor jo teeno fields initialize kare
displayInfo() method jo sab print kare

main() mein do students banao — ek default se, ek parameterized se — aur dono ki info display karo. */
class Student {
    String name;
    int RollNumber;
    double cgpa;
    // Default constructor
    Student()
    {
        cgpa = 0.0;
        name = "";
        RollNumber = 0;
    }
    // Parameterized constructor
    Student (String name, int RollNumber,double cgpa)
    {
        this.name=name;
        this.RollNumber=RollNumber;
        this.cgpa=cgpa;
    }
    public void displayInfo()
    {
        System.out.println("Name :" + name);
        System.out.println("Roll Number :" + RollNumber);
        System.out.println("CGPA :" + cgpa);
    }
    
}