package studentinfo;
public class student
    {
        int RollNo;
            String Name;
            String department;
            char section;
        public void studying(int no_hours)
        {
            System.out.println("the student is studying for "+ no_hours+" hours.");;

            
        
        }
        public void playing() {
            System.out.println("Student is playing");
            
        }
   

public static void main(String[] args) {
    student s = new student();
    student s2 = new student();
    s.department = "CSE-AI";
    s.RollNo = 16;
    s.Name = "Nishchay";
    s.section = 'C';
    s.display();
    s.studying(3);
    s.playing();
    s2.display();



}
public void display() {
    System.out.println("Name: " + Name);
    System.out.println("Roll No: " + RollNo);
    System.out.println("Department: " + department);
    System.out.println("Section: " + section);
    
    }
}