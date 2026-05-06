package model;

import java.util.List;

public class GameState {
    private Player player;
    private List<Room> rooms;

    public GameState() {
    }

    public GameState(Player player, List<Room> rooms) {
        this.player = player;
        this.rooms = rooms;
    }

    public Player getPlayer() {
        return player;
    }

    public void setPlayer(Player player) {
        this.player = player;
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public void setRooms(List<Room> rooms) {
        this.rooms = rooms;
    }
}
