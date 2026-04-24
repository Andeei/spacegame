package model.puzzles;

import model.Player;
import java.util.Locale;

// carries one player action to puzzle observers.
// the Core Item puzzles can mark an event handled or cancelled to control normal command flow.
public class PuzzleEvent {

    // Events are sent before or during actions that puzzles may need to intercept.
    public enum Type {
        BEFORE_MOVE,
        USE_ITEM,
        BEFORE_FIGHT
    }

    private final Type type;
    private final Player player;
    private final String roomName;
    private final String value;

    // handled means a puzzle responded
    private boolean handled;
    // cancelled means the normal command should stop.
    private boolean cancelled;

    private PuzzleEvent(Type type, Player player, String roomName, String value) {
        this.type = type;
        this.player = player;
        this.roomName = normalize(roomName);
        this.value = normalize(value);
    }

    public static PuzzleEvent beforeMove(Player player, String direction) {
        return new PuzzleEvent(
                Type.BEFORE_MOVE,
                player,
                player.getCurrentRoomName(),
                direction
        );
    }

    public static PuzzleEvent beforeFight(Player player) {
        return new PuzzleEvent(
                Type.BEFORE_FIGHT,
                player,
                player.getCurrentRoomName(),
                ""
        );
    }

    public static PuzzleEvent useItem(Player player, String target) {
        return new PuzzleEvent(
                Type.USE_ITEM,
                player,
                player.getCurrentRoomName(),
                target
        );
    }

    // the following list are getters
    public Type getType() {
        return type;
    }

    public Player getPlayer() {
        return player;
    }

    public String getRoomName() {
        return roomName;
    }

    public String getDirection() {
        return value;
    }

    public String getTarget() {
        return value;
    }

    public boolean isInRoom(String expectedRoomName) {
        return roomName.equals(normalize(expectedRoomName));
    }

    public boolean isHandled() {
        return handled;
    }

    public void markHandled() {
        this.handled = true;
    }

    public boolean isCancelled() {
        return cancelled;
    }

    public void cancel() {
        this.cancelled = true;
    }

    // Normalize puzzle comparisons so commands like "use Lamp" and "use lamp" match.
    private static String normalize(String value) {
        return value == null ? "" : value.trim().toLowerCase(Locale.ROOT);
    }
}
