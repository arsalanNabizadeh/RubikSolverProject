package rubik;

import cs.min2phase.Tools;
import java.util.Scanner;


public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        RubikSolver solver = new RubikSolver();

        System.out.println("Choose mode:");
        System.out.println("1 - Enter cube manually");
        System.out.println("2 - Generate random scramble");
        System.out.print("Your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        String cube;

        if (choice == 1) {
            // حالت دستی
            System.out.println("Enter cube state (54 characters, U/R/F/D/L/B):");
            cube = scanner.nextLine().trim();
        } else {
            // حالت تصادفی
            cube = Tools.randomCube();
            System.out.println("Random scramble generated:");
            System.out.println(cube);
        }

        System.out.println("\nSolving...");
        String solution = solver.solve(cube);

        System.out.println("\nSolution moves:");
        System.out.println(solution);
    }
}
