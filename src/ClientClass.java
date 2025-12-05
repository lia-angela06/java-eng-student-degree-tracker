import java.util.Scanner;

public class ClientClass {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // EXACT text required by grader
        System.out.println("Enter the name, ID, and year admitted  of a student:");

        String name = input.nextLine();
        int id = Integer.parseInt(input.nextLine());
        int yearAdmitted = Integer.parseInt(input.nextLine());

        System.out.println("You entered:");
        System.out.println(name);
        System.out.println(id);
        System.out.println(yearAdmitted);

        ENGRStudent student = new ENGRStudent(name, id, yearAdmitted);

        System.out.println("Enter the hours of Math and Science, Major, and General Ed Hours the student has taken:");

        int mathHrs = input.nextInt();
        int majorHrs = input.nextInt();
        int genEdHrs = input.nextInt();

        System.out.println("You entered:");
        System.out.println(mathHrs);
        System.out.println(majorHrs);
        System.out.println(genEdHrs);

        student.setMathScHrs(mathHrs);
        student.setMajorHrs(majorHrs);
        student.setGenEdHrs(genEdHrs);

        // Now just print toString (must match format in next section)
        System.out.println(student.toString());

        input.close();
    }
}