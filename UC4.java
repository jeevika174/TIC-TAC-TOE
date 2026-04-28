import java.util.Scanner;

public class UC4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter slot number (1-9): ");
        int slot = sc.nextInt();

        if (slot < 1 || slot > 9) {
            System.out.println("Invalid slot! Please enter a number between 1 and 9.");
        } else {
            System.out.println("Slot: " + slot);
            System.out.println("Row: " + getRowFromSlot(slot));
            System.out.println("Column: " + getColFromSlot(slot));
        }

        sc.close();
    }

    static int getRowFromSlot(int slot) {
        return (slot - 1) / 3;
    }

    static int getColFromSlot(int slot) {
        return (slot - 1) % 3;
    }
}