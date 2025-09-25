import java.util.Scanner;

public class EscapeRoom {
    public static Scanner sc = new Scanner(System.in);
    public static int m = 60;
    public static int score = 0;

    public static String[] validCommands = {
            "right", "left", "up", "down", "r", "l", "u", "d",
            "jump", "jr", "jumpright", "jl", "jumpleft", "ju", "jumpup", "jd", "jumpdown",
            "pickup", "p",
            "spring", "s",
            "replay",
            "end", "quit", "q",
            "help", "?"
    };

    public static void main(String[] args) {

        // Only print this once per game session
        System.out.println("Welcome to EscapeRoom!");
        System.out.println("Get to the other side of the room, avoiding walls and invisible traps.");
        System.out.println("Pick up all the prizes, and use 'help' to see valid commands.\n");
        System.out.println("MAKE SURE WHEN YOU REACH THE FAR RIGHT WALL TO PRESS (q) TO END");

        mainMenu();

    }

    public static void mainMenu() { // this allows the creation to show the user the commands before the game instead of using help at the beggening
        System.out.println("Valid commands:");
        System.out.println("Movement: right (r), left (l), up (u), down (d)");
        System.out.println("Jump: jr (jumpright), jl (jumpleft), ju (jumpup), jd (jumpdown)");
        System.out.println("pickup (p) - pick up prize");
        System.out.println("spring (s) - spring a trap if one exists");
        System.out.println("replay - reset the game");
        System.out.println("end or quit (q) - end the game");
        System.out.println("help or ? - show this menu");
        System.out.println("Start Game = (s)");
        String input = sc.nextLine();
        if (input.toLowerCase().equals("s")) {
            startGame();
        }

    }

    public static void startGame() {
        boolean inGame = true; // while the user is in the game 
        GameGUI game = new GameGUI();
        game.createBoard();
        while (inGame) { // while the user is in the Game...
            System.out.println("\nEnter command > "); // prompt user to enter command
            String input = sc.nextLine().toLowerCase(); // create a variable to store user input 

            boolean moved = false; // variable to contain if the user has moved or not to add steps

            if (input.equals("right") || input.equals("r")) { // beginning of the if else if statements ( two valid inputs for most)
                score += 1; // add score since it is valid 
                score += game.movePlayer(m, 0); // move the player by the number of pixels given
                moved = true; // the user has moved so steps gets added 
            } else if (input.equals("left") || input.equals("l")) {
                score += 1;
                score += game.movePlayer(-m, 0);
                moved = true;
            } else if (input.equals("up") || input.equals("u")) {
                score += 1;
                score += game.movePlayer(0, -m);
                moved = true;
            } else if (input.equals("down") || input.equals("d")) {
                score += 1;
                score += game.movePlayer(0, m);
                moved = true;
            } else if (input.equals("jr") || input.equals("jumpright")) {
                score += 1;
                score += game.movePlayer(2 * m, 0); // jump moves the user 2X 
                moved = true;
            } else if (input.equals("jl") || input.equals("jumpleft")) {
                score += 1;
                score += game.movePlayer(-2 * m, 0);
                moved = true;
            } else if (input.equals("ju") || input.equals("jumpup")) {
                score += 1;
                score += game.movePlayer(0, -2 * m);
                moved = true;
            } else if (input.equals("jd") || input.equals("jumpdown")) {
                score += 1;
                score += game.movePlayer(0, 2 * m);
                moved = true;
            } else if (input.equals("pickup") || input.equals("p")) {
                score += game.pickupPrize();
            } else if (input.equals("spring") || input.equals("s")) {
                if (game.isTrap(0, 0)) {
                    score += game.springTrap(0, 0); // lets user spring a trap if they think it is ahead 
                } else {
                    System.out.println("No trap to spring here.");
                    score -= 5;
                }
            } else if (input.equals("replay")) { // replay code 
                System.out.println("Replaying game...");
                System.out.println("Previous Score: " + score);
                System.out.println("Previous Steps: " + game.getSteps());
                score += game.replay();
                System.out.println("Game has been reset.");
                break; // Restart game
            } else if (input.equals("h") || input.equals("?")) { // help code giving commands
                System.out.println("Valid commands:");
                System.out.println("Movement: right (r), left (l), up (u), down (d)");
                System.out.println("Jump: jr (jumpright), jl (jumpleft), ju (jumpup), jd (jumpdown)");
                System.out.println("pickup (p) - pick up prize");
                System.out.println("spring (s) - spring a trap if one exists");
                System.out.println("replay - reset the game");
                System.out.println("end or quit (q) - end the game");
                System.out.println("help or ? - show this menu");
                continue;
            } else if (input.equals("r")) { 
                startGame();
                return;
            }

            else if (input.equals("end") || input.equals("quit") || input.equals("q")) { // quit commands
                inGame = false; //user is not in the game anymore
                continue;
            } else {
                System.out.println("Invalid command."); // for invalid commands subtract the code 
                score -= 3;
                
            }

            if (moved && game.isTrap(0, 0)) { // whenever the user moves and there is a trap randomly...
                System.out.println("You stepped on a trap!");
                score += game.springTrap(0, 0);
            }

            System.out.println("Current Score: " + score);
        }

        // End of one game session
        score += game.endGame(); // end game whenever user reaches right wall and enters q
        System.out.println("\nFinal Score = " + score);
        System.out.println("Total Steps = " + game.getSteps());
        System.out.println("Thanks for playing EscapeRoom!");
        sc.close();
    
    }

}
