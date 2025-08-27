import java.util.Scanner;

class student
{
    void main()
    {
        long number;
        Scanner sc = new Scanner(System.in);
        String name;
        System.out.println("Enter your Name");
        name = sc.nextLine();
        System.out.println("Enter your roll number");
        number = sc.nextLong();
        sc.nextLine(); //Consume the newline character left by nextLong()
        char sec;
        System.out.println("Enter your section");

        sec = sc.nextLine().charAt(0);
        System.out.println("****Student Details****");
        System.out.println("Name = "+ name);
        System.out.println("Roll Number = "+ number);
        System.out.println("Section = "+ sec);
        sc.close();
    }
}
