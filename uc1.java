public class UC1{
    public static void printBoard(char[][] board){
        for (int i=0; i < 3; i++){
            System.out.println(" " + board[i][0] + "   | " + board[i][1] + "   | " + board[i][2]);
            if (i < 2){
                System.out.println("----|----|----");
            }
        }
    }
    public static void main(String[] args){
        char[][] board = new char[3][3];
        printBoard(board);
    }
}