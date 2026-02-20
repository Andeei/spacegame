package view;

public class GameView {

    int count = 0;


    public void printMessage( String message ) {
        System.out.println( message );
    }


    public void message1() {
        count++;
        System.out.println( "This is message " + count + "..." );
        System.out.println( "Type quit, esc, or exit to exit." );
    }

    public void showPrompt() {
        System.out.print( "\n>" );
    }


}
