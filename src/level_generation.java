import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

public class level_generation extends JPanel implements Runnable, KeyListener {
    int[][] arr;
    ArrayList<Brick> walls;
    ArrayList<Shot> shots;
    int cd=0;
    mazegen gen;
    Player p;
    ArrayList<Enemy> enemies;
    Brick exit;
    boolean[] dir=new boolean[5];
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
        enemies=new ArrayList<>();
        for(int i=0;i<5;i++){
            int r=0;
            int c=0;
            while(arr[r][c]!=0 || Math.abs(r-gen.startr)+Math.abs(c-gen.startc)<=8){
                r=(int)(Math.random()*rows);
                c=(int)(Math.random()*cols);
            }
            String t="grunt";
            if(Math.random()<0.5){
                t="ghost";
            }
            enemies.add(new Enemy(c*tile+2,r*tile+2,t));
        }

        walls=new ArrayList<>();
        shots=new ArrayList<>();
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
        p.moving=false;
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
        if(cd>0){
            cd--;
        }
        if(dir[4] && cd==0){
            int xs=0;
            int ys=0;
            if(p.direction.equals("right")){
                xs=5;
            }
            if(p.direction.equals("left")){
                xs=-5;
            }
            if(p.direction.equals("up")){
                ys=-5;
            }
            if(p.direction.equals("down")){
                ys=5;
            }
            int x=p.getX()+5;
            int y=p.getY()+5;
            shots.add(new Shot(x,y,10,10,xs,ys));
            cd=10;
        }
        for(int i=shots.size()-1;i>=0;i--){
            Shot s=shots.get(i);
            s.move();
            for(Brick b: walls){
                if(s.intersects(b)){
                    shots.remove(i);
                    break;
                }
            }
        }
        for(int i=enemies.size()-1;i>=0;i--){
            Enemy a=enemies.get(i);
            a.move(p,walls);
            if(a.intersects(p)){
                p.setHealth(p.getHealth()-a.damage);
                if(a.type.equals("ghost")){
                    enemies.remove(i);
                }
            }
        }
        for(int i=enemies.size()-1;i>=0;i--){
            for(int j=shots.size()-1;j>=0;j--){
                if(enemies.get(i).intersects(shots.get(j))){
                    shots.remove(j);
                    enemies.get(i).health--;
                    if(enemies.get(i).health<=0){
                        enemies.remove(i);
                        break;
                    }
                }
            }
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
        for(Shot a:shots){
            a.paint(window);
        }
        for(Enemy a:enemies){
            a.paint(window);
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
        if(e.getKeyCode()==KeyEvent.VK_SPACE){
            dir[4]=true;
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
        if(e.getKeyCode()==KeyEvent.VK_SPACE){
            dir[4]=false;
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
