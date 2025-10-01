public class tictactoeTest{
public static void main(String[] args) {
    tictactoe game = new tictactoe();

    while (!game.drawCheck() && game.getWinner() == ' ') {
        game.displayBoard();
        game.readInput();

        if (game.winnerCheck()) {
            game.displayBoard();
            System.out.println("The player: " + game.getPlayer() + " is the winner!");
            break;
        }

        game.switchPlayer();
    }

    if (game.drawCheck()) {
        System.out.println("The game ends in a draw!");
    }
}
}