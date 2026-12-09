import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class level_generation extends JPanel implements Runnable, KeyListener {
    int[][] arr;
    int tile=25; // num of pixels(trying out 25, aishik we can change it later)
    int rows=23; // screen is 800x600 so 600/25 -1 so its odd bc algo needs odd sizes
    int cols=31; // 800/25 -1
    public level_generation(){
        setBackground(Color.WHITE);

        mazegen a=new mazegen(rows,cols);
        arr=a.generate();
        addKeyListener( this );
        setFocusable( true );
        new Thread(this).start();

    }
    public void paint( Graphics window ){
        window.setColor(Color.WHITE);
        window.fillRect( 0,0, 800, 600);
        window.setColor(Color.BLACK);

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                if(arr[i][j]==1){
                    window.fillRect( j*tile,i*tile,tile,tile);
                }
                if(arr[i][j]==2){
                    window.setColor(Color.RED);
                    window.fillRect( j*tile,i*tile,tile,tile);
                    window.setColor(Color.BLACK);
                }
                if(arr[i][j]==3){
                    window.setColor(Color.BLUE);
                    window.fillRect( j*tile,i*tile,tile,tile);
                    window.setColor(Color.BLACK);
                }
            }
        }
    }
    public void keyPressed(KeyEvent e){}
    public void keyTyped(KeyEvent e)
    {
        keyPressed( e );
    }

    public void keyReleased(KeyEvent e)	{ 	}

    public void run(){
        try
        {
            while( true )
            {
                Thread.sleep( 10 );
                repaint();
            }
        }
        catch( Exception e )
        {
        }
    }

}
