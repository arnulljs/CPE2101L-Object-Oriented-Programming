import java.util.Scanner;


public class tictactoe{
	
	private char[][] board;
	private int moves;
	private char player;
	private char winner;
	static Scanner k = new Scanner(System.in);
	
	public tictactoe() {
		board  = new char[3][3];
		player = 'X';
		winner = ' ';
		moves = 0;		
		restartGame();	
	}
	
	public void restartGame() {
		for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = ' ';
            }
        }
        player = 'X';
        winner = ' ';
        moves = 0;	
	}
	
	public char getPlayer() {
		return player;
	}
	
	public char getWinner() {
        return winner;
    }
	
	public void readInput() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Current Player is: " + player + "\nEnter your move in rows and columns: ");
        int row = scanner.nextInt();
        int col = scanner.nextInt();

        while (!addMove(row, col)) {
            System.out.print("Input is invalid. Please try again. ");
            row = scanner.nextInt();
            col = scanner.nextInt();
        }
    }
	
	public void displayBoard() {
		System.out.println("Board: ");
		for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
		}
	}
	
	public boolean addMove(int row, int col) {
        if (row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == ' ') {
            board[row][col] = player;
            moves++;
            return true;
        }
		return false;
	}
	
	public boolean winnerCheck() {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == player && board[i][1] == player && board[i][2] == player) {
                winner = player;
                return true;
            }
            if (board[0][i] == player && board[1][i] == player && board[2][i] == player) {
                winner = player;
                return true;
            }
        }
        if (board[0][0] == player && board[1][1] == player && board[2][2] == player) {
            winner = player;
            return true;
        }
        if (board[0][2] == player && board[1][1] == player && board[2][0] == player) {
            winner = player;
            return true;
        }
        return false;		
	}
	
	public boolean drawCheck() {
	        return moves == 9 && winner == ' ';
	    }
	
    public void switchPlayer() {
        if (player == 'X') {
        	player='O';
        }else {
        	player='X';
        }
    }
}