package controller;

import commands.Command;
import commands.CommandInvoker;
import handlers.HandlerChain;
import model.Player;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Scanner;

public class GameController {
    private HandlerChain chain;
    private final CommandInvoker invoker = new CommandInvoker();
    private final BufferedReader scanner = new BufferedReader(new InputStreamReader(System.in));

    public GameController(Player player) {
        chain = new HandlerChain(player);
    }

    public void setPlayer(Player player) {
        this.chain = new HandlerChain(player);
    }

    public String getInput() throws IOException {
        return scanner.readLine().trim().toLowerCase();
    }

    // used to flush any potential player inputs that occur during autoplays
    public void flushInput() throws IOException {
        while (scanner.ready()) {
            scanner.readLine();
        }
    }


    public Command parseInput(String input) {
        return chain.parse(input);
    }

    public void invokeCommand(Command cmd) {
        invoker.invoke(cmd);
    }

    public String undo() {
        return this.invoker.undo();
    }
}
