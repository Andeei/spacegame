package view;

import model.Room;
import model.StatUpgradeOption;
import model.entities.enemy.Enemy;

import java.util.Objects;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class GameView {

    // ANSI color codes
    private static final String RESET = "\u001B[0m";
    private static final String YELLOW = "\u001B[33m";
    private static final String CYAN = "\u001B[36m";
    private static final String GREEN = "\u001B[32m";
    private static final String RED = "\u001B[31m";
    private static final String BLUE = "\u001B[34m";
    private static final String WHITE = "\u001B[37m";
    private static final String SPARKLE = "\u2726";
    private static final String PURPLE = "\u001B[35m";

    private static final int SPARKLE_MESSAGE_WIDTH = 112;

    // Colors for items
    public String colorItem(String itemName) {
        return switch (itemName.toLowerCase().trim()) {
            case "lamp" -> YELLOW + itemName + RESET;
            case "key" -> CYAN + itemName + RESET;
            case "sword" -> RED + itemName + RESET;
            case "plasma-cutter" -> BLUE + itemName + RESET;
            default -> GREEN + itemName + RESET;
        };
    }

    // Colors for the item in the description
    public String colorItemDescription(String itemName, String itemDescription) {
        if (itemName == null || itemDescription == null) {
            return itemDescription;
        }

        Pattern itemPattern = Pattern.compile("\\b" + Pattern.quote(itemName) + "\\b", Pattern.CASE_INSENSITIVE);
        Matcher matcher = itemPattern.matcher(itemDescription);
        StringBuffer coloredDescription = new StringBuffer();

        while (matcher.find()) {
            matcher.appendReplacement(coloredDescription, Matcher.quoteReplacement(colorItem(matcher.group())));
        }
        matcher.appendTail(coloredDescription);

        return coloredDescription.toString();
    }

    // Color for the terminal
    public String colorRoomDescription(String roomDescription) {
        if (roomDescription == null) {
            return null;
        }
        return roomDescription.replace("[terminal]", "[" + WHITE + "terminal" + RESET + "]");
    }

    // Display instructions if the player types "help" || "h"
    public void showHelp() {
        System.out.println("\nAvailable commands:");
        System.out.println("  north/south/east/west           - move in a direction");
        System.out.println("  go/move/walk <direction>        - move in a direction");
        System.out.println("  get/take/grab <item>            - pick up an item");
        System.out.println("  inventory ('inventory')         - check terminal");
        System.out.println("  terminal ('use terminal')       - use the terminal");
        System.out.println("  fight ('fight')                 - fight monster");
        System.out.println("  look ('l')                      - look around");
        System.out.println("  undo ('undo' or 'u')            - undo last move (max 3)");
        System.out.println("  help ('help' or 'h')            - show this help");
        System.out.println("  quit/exit ('quit' or 'exit')    - quit the game");
        System.out.println("-".repeat(50));
    }

    // displays a message
    public void showMessage(String message) {
        System.out.println("\n" + message);
    }

    // sparkling message prompt
    public void showSparkleMessage(String message) {
        String[] lines = wrapMessage(message, SPARKLE_MESSAGE_WIDTH).split("\n");
        int contentWidth = 0;
        for (String line : lines) {
            contentWidth = Math.max(contentWidth, line.length());
        }
        int boxWidth = contentWidth + 4;

        String border = sparkleBorder(boxWidth);

        System.out.println();
        System.out.println(YELLOW + border + RESET);
        for (String line : lines) {
            System.out.println(YELLOW + SPARKLE + " " + RESET + line + " "
                    .repeat(contentWidth - line.length()) + YELLOW + " " + SPARKLE + RESET);
        }
        System.out.println(YELLOW + border + RESET);
    }

    // sparkling to box width
    private String sparkleBorder(int width) {
        return SPARKLE + "-".repeat(width - 2) + SPARKLE;
    }

    // wrap message to fit in box width
    private String wrapMessage(String message, int maxWidth) {
        String[] words = message.split("\\s+");
        StringBuilder wrapped = new StringBuilder();
        StringBuilder line = new StringBuilder();

        for (String word : words) {
            if (!line.isEmpty() && line.length() + word.length() + 1 > maxWidth) {
                wrapped.append(line).append("\n");
                line.setLength(0);
            }
            if (!line.isEmpty()) {
                line.append(" ");
            }
            line.append(word);
        }
        return wrapped.append(line).toString();
    }

    public void printStatUpgradeOption(StatUpgradeOption upgrade, int i) {
        String c = switch (upgrade.weight) {
            case 120 -> GREEN;
            case 30 -> BLUE;
            case 10 -> PURPLE;
            case 3 -> RED;
            default -> RESET;
        };
        System.out.println(c + i + ") " + upgrade.name + RESET);
    }

    int count = 0;



    public void printMessage(String message) {
        System.out.println(message);
    }



    public void welcomeMessage(String desc, String items) {
        System.out.println(colorRoomDescription(desc));
        System.out.println(items);
    }


    public void showPrompt() {
        System.out.print("\n>");
    }

    public void render(String lines) {
        // i wanted to have this take a string array but it didnt work :<
        System.out.println("\n" + lines);

    }

    public void printCutScene(Room currentRoom) {
        // print cutscene lines if room has one
        String line = currentRoom.getNextCutSceneLine();

        // check for not viewing
        if (!currentRoom.getViewedCutScene()) {
            while (!Objects.equals(line, "")) {
                this.printMessage(line + "\n");
                // wait one second in between each cutscene line
                try {
                    // wait time calculated based on num of characters
                    long waitTime = ((line.length() / 47) + 2) * 1000L; // 1000L
                    Thread.sleep(waitTime);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                line = currentRoom.getNextCutSceneLine();
            }
            currentRoom.setViewedCutScene(true);
        }
    }


}
