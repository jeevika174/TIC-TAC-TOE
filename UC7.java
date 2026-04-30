import java.util.Random;
public class UC7{
    public char[][] board ={
        {'-', '-', '-'},
        {'-', '-', '-'},
        {'-', '-', '-'}
    };
    static char computerSymbol = '0';
    public static void main (String[] args){
        computerMove();
        printBoard();
    }
    static void computerMove(){
        Random rand = new Random();
        int slot, row, col;
        while (true){
            slot = rand.nextInt(9) + 1;
            row = (slot - 1) / 3;
            col = (slot - 1) % 3;

            if (isValidmove(row,col)){
                board[row][col] = computerSymbol;
                System.out.println("Computer slot chosen: " + slot);
                break;
            }
        }
    }
    static boolean isValidmove(int row, int col){
        return (row >= 0 && row < 3 &&
                col >= 0 && col < 3 &&
                board[row][col] == '-');
    }
    static void printBoard(){
        for (int i = 0; i < 3; i++){
            for (int j = 0; j < 3; i++){
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
}