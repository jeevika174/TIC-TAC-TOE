import java.util.Scanner;
public class UC3{
    public static void main(String[] args){
        int slot = getUserSlot();
        System.out.println("Slot entered: " + slot);
    }
    static int getUserSlot(){
        Scanner input = new Scanner(System.in);
        System.out.println("Enter a number between (1-9): ");
        int slot = input.nextInt();
        return slot;
    }
}