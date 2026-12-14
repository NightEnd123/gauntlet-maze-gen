import javax.swing.*;

public class GauntletRunner extends JFrame
{
    public GauntletRunner()
    {
        super("Gauntlet");

        setSize(820, 640);
        getContentPane().add(new level_generation());

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main(String[] args)
    {
        new GauntletRunner();
    }
}