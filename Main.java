
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== CHESS MOVE CHECKER =====");

        System.out.println("1. Rook");
        System.out.println("2. Bishop");
        System.out.println("3. King");

        System.out.print("Select a piece: ");
        int choice = sc.nextInt();

        ChessPiece piece = null;

        switch (choice) {

            case 1:
                piece = new Rook();
                break;

            case 2:
                piece = new Bishop();
                break;

            case 3:
                piece = new King();
                break;

            default:
                System.out.println("Invalid selection!");
                sc.close();
                return;
        }

        System.out.print("Enter starting square: ");
        String start = sc.next().toUpperCase();

        System.out.print("Enter ending square: ");
        String end = sc.next().toUpperCase();

        if (piece.canMove(start, end)) {

            System.out.println("VALID MOVE");
            System.out.println("The piece can move from "
                    + start + " to " + end);

        } else {

            System.out.println("INVALID MOVE");
            System.out.println("The piece cannot move from "
                    + start + " to " + end);
        }

        sc.close();
    }
}
