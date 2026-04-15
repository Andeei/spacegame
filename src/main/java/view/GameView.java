package view;

public class GameView {

    // ANSI color codes
    private static final String RESET = "\u001B[0m";
    private static final String YELLOW = "\u001B[33m";
    private static final String CYAN = "\u001B[36m";
    private static final String GREEN = "\u001B[32m";
    private static final String RED = "\u001B[31m";

    // Colors for items
    public String colorItem(String itemName) {
        return switch (itemName.toLowerCase().trim()) {
            case "lamp"     -> YELLOW + itemName + RESET;
            case "key"      -> CYAN + itemName + RESET;
            case "sword"    -> RED + itemName + RESET;
            default         -> GREEN + itemName + RESET;
        };
    }

    public String colorItemDescription(String itemName, String itemDescription) {
        String coloredItem = colorItem(itemName);
        return itemDescription.replace(itemName, coloredItem);
    }

    // Game welcome message
    public void showWelcome() {
        System.out.println("Welcome to game!!");
    }

    // Display instructions if the player types "help" || "h"
    public void showHelp() {
        System.out.println("\nAvailable commands:");
        System.out.println("  north/south/east/west           - move in a direction");
        System.out.println("  go/move/walk <direction>        - move in a direction");
        System.out.println("  get/take/grab <item>            - pick up an item");
        System.out.println("  look (l)                        - look around");
        System.out.println("  undo ('undo' or 'u')                        - undo last move (max 3)");
        System.out.println("  help ('help' or 'h')                        - show this help");
        System.out.println("  quit/exit (q)                   - quit the game");
        System.out.println("-".repeat(50));
    }

    // displays message
    public void showMessage(String message) {
        System.out.println("\n" +message);
    }

    int count = 0;


    public void printMessage( String message ) {
        System.out.println( message );
    }


    public void welcomeMessage( String desc, String items ) {
        System.out.println( desc );
        System.out.println( items );
    }


    public void showPrompt() {
        System.out.print( "\n>" );
    }

    public void render( String lines ) {
        // i wanted to have this take a string array but it didnt work :<
        System.out.println( "\n" + lines );

    }


}
