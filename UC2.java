import java.util.Random;
public class UC2{
    static boolean ishumanturn;
    static char humansymbol;
    static char computersymbol;

    public static void main(String[] args){
        tossAndAssignSymbols();
        displaytossResult();
    }
    static void tossAndAssignSymbols(){
        Random random = new Random();
        int toss = random.nextInt(2);
        if (toss == 0){
            ishumanturn = true;
            humansymbol = 'X';
            computersymbol = 'O';
        }
        else{
            ishumanturn = false;
            humansymbol = 'O';
            computersymbol = 'X';
        }
    }

    static void displaytossResult(){
        System.out.println("Game starts!");
        if (ishumanturn){
            System.out.println("Human starts first!");
        }
        else{
            System.out.println("Computer starts first!");
        }
        System.out.println("Human Symbol: " + humansymbol);
        System.out.println("Computer Symbol: " + computersymbol);
    }
}