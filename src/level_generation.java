import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import java.io.File;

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
    int tile=40; // num of pixels(trying out 25, aishik we can change it later)// i put this as 40, i think it looks better more zoomed in
    int rows=23; // screen is 800x600 so 600/25 -1 so its odd bc algo needs odd sizes
    int cols=31; // 800/25 -1
    double zoom=1.5;
    int screenw=800;
    int screenh=600;
    int camx;
    int camy;
    Image wall=new ImageIcon("wall_03.png").getImage();
    Image floor =new ImageIcon("floor_03.png").getImage();
    Image torch=new ImageIcon("torch.png").getImage();//i lwk dunno how to put torches randomly... could you do that aidan pls
    Image stairs = new ImageIcon("stairs.png").getImage();
    Image start = new ImageIcon("feature_02.png").getImage();
    Font retroFont;
    int score = 0;
    int level = 1;
    public level_generation(){
        setBackground(Color.BLACK);

        try {
            retroFont = Font.createFont(
                    Font.TRUETYPE_FONT,
                    new File("PressStart2P-Regular.ttf")
            );
        } catch(Exception e) {
            e.printStackTrace();
        }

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
        p=new Player(gen.startc*tile+2, gen.startr*tile+2,30,30,2,Color.GREEN,"Testing");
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
            level++;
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
                        score+=100;
                        break;
                    }
                }
            }
        }
        Graphics2D g2=(Graphics2D)window;
        g2.setColor(new Color(10,10,10));
        g2.fillRect(0,0,getWidth(),getHeight());

        Graphics2D hud = (Graphics2D) g2.create();
        g2.clipRect(0,0,getWidth()-300,getHeight());
        int gameWidth = getWidth() - 300;
        int gameHeight = getHeight();
        camx =p.getX()+p.getW()/2-(int)(gameWidth/(2*zoom));
        camy= p.getY()+p.getH()/2-(int)(gameHeight/(2*zoom));
        g2.scale(zoom,zoom);
        g2.translate(-camx,-camy);
        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                g2.drawImage(floor,j*tile,i*tile,tile,tile,null);
            }
        }
        for(Brick a:walls){
            g2.drawImage(wall,a.getX(),a.getY(),tile,tile,null);
        }
        g2.drawImage(stairs,exit.getX(),exit.getY(),tile,tile,null);
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[0].length; j++) {
                if(arr[i][j]==3){
                    g2.drawImage(start,j*tile,i*tile,tile,tile,null);
                }
            }
        }
        for(Shot a:shots){
            a.paint(g2);
        }
        for(Enemy a:enemies){
            a.paint(g2);
        }
        p.paint(g2);
        g2.dispose();
        drawHUD(hud);
        hud.dispose();

    }

    public void drawHUD(Graphics2D g) {

        int x = getWidth() - 300;

        // BLACK BACKGROUND
        g.setColor(Color.BLACK);
        g.fillRect(x, 0, 300, getHeight());

        // TITLE
        g.setColor(Color.BLUE);
        g.setFont(retroFont.deriveFont(17f));
        g.drawString("GAUNTLET", x+20, 45);

        // LEVEL
        g.setColor(Color.WHITE);
        g.setFont(retroFont.deriveFont(13f));
        g.drawString("LEVEL", x+25, 105);
        g.drawString("" + level, x+220, 105);

        // DR. DOOM
        g.setColor(Color.GREEN);
        g.setFont(retroFont.deriveFont(12f));
        g.drawString("DR. DOOM", x+55, 175);

        // SCORE AND HEALTH
        g.setFont(retroFont.deriveFont(10f));
        g.drawString("SCORE", x+20, 220);
        g.drawString("HEALTH", x+155, 220);

        g.setFont(retroFont.deriveFont(12f));
        g.drawString("" + score, x+20, 250);
        g.drawString("" + p.getHealth(), x+155, 250);

        // ENEMIES
        g.setColor(Color.RED);
        g.setFont(retroFont.deriveFont(12f));
        g.drawString("ENEMIES", x+65, 330);

        g.setColor(Color.WHITE);
        g.drawString("" + enemies.size(), x+130, 370);

        // CONTROLS
        g.setColor(Color.YELLOW);
        g.drawString("CONTROLS", x+40, 450);

        g.setColor(Color.WHITE);
        g.setFont(retroFont.deriveFont(9f));

        g.drawString("UP - MOVE", x+20, 490);
        g.drawString("DOWN - MOVE", x+20, 520);
        g.drawString("LEFT - MOVE", x+20, 550);
        g.drawString("RIGHT - MOVE", x+155, 490);
        g.drawString("SPACE - SHOOT", x+155, 520);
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