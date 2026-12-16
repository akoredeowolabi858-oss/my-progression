import java.util.Scanner;

public class PerpendicularLineCheck {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        
        System.out.print("Enter x1: ");
        double x1 = input.nextDouble();
        System.out.print("Enter y1: ");
        double y1 = input.nextDouble();

        
        System.out.print("Enter x2: ");
        double x2 = input.nextDouble();
        System.out.print("Enter y2: ");
        double y2 = input.nextDouble();

        
        if (x1 == x2 && y1 == y2) {
            System.out.println("Both points are at the exact same location, so they do not form a unique line.");
        } else if (x1 == x2) {
            System.out.println("The points are on a vertical line, which is perpendicular to the x-axis.");
        } else if (y1 == y2) {
            System.out.println("The points are on a horizontal line, which is perpendicular to the y-axis.");
        } else {
            System.out.println("The points are NOT on a line perpendicular to either axis.");
        }
        
       
    }
}

