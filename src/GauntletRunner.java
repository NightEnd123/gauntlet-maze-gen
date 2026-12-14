import javax.swing.*;
public class GauntletRunner extends JFrame {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    public GauntletRunner()
    {
        super("Gauntlet");

        setSize(WIDTH,HEIGHT);

        //use the ClassTester to test your classes
        //before you start to write the full game
        getContentPane().add( new level_generation() );

        //uncomment this when ready to start
        //building the game
        //getContentPane().add( new BreakOut() );

        setVisible(true);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main( String args[] )
    {
         new GauntletRunner();
    }
}
