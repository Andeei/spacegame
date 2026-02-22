package view;

public class GameView {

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
