import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

public class level_generation extends JPanel implements Runnable, KeyListener {
    int[][] arr;
    ArrayList<Brick> walls;
    mazegen gen;
    Player p;
    Brick exit;
    boolean[] dir=new boolean[4];
    int tile=25; // num of pixels(trying out 25, aishik we can change it later)
    int rows=23; // screen is 800x600 so 600/25 -1 so its odd bc algo needs odd sizes
    int cols=31; // 800/25 -1
    public level_generation(){
        setBackground(Color.WHITE);

        gen=new mazegen(rows,cols);
        buildLevel();
        addKeyListener( this );
        setFocusable( true );
        new Thread(this).start();

    }
    public void buildLevel(){
        arr=gen.generate();
        walls=new ArrayList<>();
        for(int i=0;i<rows;i++){
            for (int j = 0; j < cols; j++) {
                if(arr[i][j]==1){
                    walls.add(new Brick(j*tile,i*tile,tile,tile));
                }
            }
        }
        p=new Player(gen.startc*tile+2, gen.startr*tile+2,20,20,2,Color.GREEN,"Testing");
        exit=new Brick(gen.exitc*tile,gen.exitr*tile,tile,tile);

    }
    public void paint( Graphics window ){
        if(dir[0]){
            p.moveUp(walls);
        }if(dir[1]){
            p.moveDown(walls);
        }
        if(dir[2]){
            p.moveLeft(walls);
        }
        if(dir[3]){
            p.moveRight(walls);
        }
        if(p.intersects(exit)){
            buildLevel();
        }
        window.setColor(Color.WHITE);
        window.fillRect( 0,0, 800, 600);
        window.setColor(Color.BLACK);
        for(Brick a:walls){
            a.paint(window);
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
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
        p.paint(window);

    }
    public void keyPressed(KeyEvent e){
        if(e.getKeyCode()==KeyEvent.VK_UP){
            dir[0]=true;
        }
        if(e.getKeyCode()==KeyEvent.VK_DOWN){
            dir[1]=true;
        }
        if(e.getKeyCode()==KeyEvent.VK_LEFT){
            dir[2]=true;
        }
        if(e.getKeyCode()==KeyEvent.VK_RIGHT){
            dir[3]=true;
        }
    }
    public void keyTyped(KeyEvent e)
    {
        keyPressed( e );
    }

    public void keyReleased(KeyEvent e)	{
        if(e.getKeyCode()==KeyEvent.VK_UP){
            dir[0]=false;
        }
        if(e.getKeyCode()==KeyEvent.VK_DOWN){
            dir[1]=false;
        }
        if(e.getKeyCode()==KeyEvent.VK_LEFT){
            dir[2]=false;
        }
        if(e.getKeyCode()==KeyEvent.VK_RIGHT){
            dir[3]=false;
        }
    }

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
