package exam;
import studentinfo.*;

public class Exampleexam {
    
        public static void main(String[] args) {
            student s = new student(11, "Priya", "AIML", 'C'); 
            s.department = "AIML";
            s.RollNo = 11;
            s.Name = "Priya";
            s.section = 'C';
            s.display();
            s.studying(4);
            s.playing();
        }
    
}
