import java.awt.*;
import java.util.ArrayList;

public class Player extends Brick
{
    private int speed;
    private Color color;
    private String name;
    private int health;
    String direction;
    Image down1;
    Image down2;
    Image down3;
    Image left1;
    Image left2;
    Image left3;
    Image left4;
    Image right1;
    Image right2;
    Image right3;
    Image right4;
    Image up1;
    Image up2;
    Image up3;
    int frame=0;
    int tick=0;
    boolean moving=false;
    Image shoot;
    Player a;
    public Player(int ex, int wy, int wd, int ht, int spd, Color col, String n)
    {
        super(ex, wy, wd, ht);
        speed = spd;
        color = col;
        name = n;
        health = 2000;
        direction="down";
        down1=Toolkit.getDefaultToolkit().getImage("player_down1.png");
        down2=Toolkit.getDefaultToolkit().getImage("player_down2.png");
        down3=Toolkit.getDefaultToolkit().getImage("player_down3.png");
        up1=Toolkit.getDefaultToolkit().getImage("player_up1.png");
        up2=Toolkit.getDefaultToolkit().getImage("player_up2.png");
        up3=Toolkit.getDefaultToolkit().getImage("player_up3.png");
        left1=Toolkit.getDefaultToolkit().getImage("player_left1.png");
        left2=Toolkit.getDefaultToolkit().getImage("player_left2.png");
        left3=Toolkit.getDefaultToolkit().getImage("player_left3.png");
        left4=Toolkit.getDefaultToolkit().getImage("player_left4.png");
        right1=Toolkit.getDefaultToolkit().getImage("player_right1.png");
        right2=Toolkit.getDefaultToolkit().getImage("player_right2.png");
        right3=Toolkit.getDefaultToolkit().getImage("player_right3.png");
        right4=Toolkit.getDefaultToolkit().getImage("player_right4.png");
    }

    public boolean hitWall(ArrayList<Brick> walls){
        for(Brick b: walls){
            if(intersects(b)){
                return true;
            }
        }
        return false;
    }
    public void setSpeed(int s) { speed = s; }
    public int getSpeed() { return speed; }

    public int getHealth() { return health; }
    public void setHealth(int h) { health = h; }

    public void moveUp(ArrayList<Brick> walls) {
        moving=true;
        direction="up";
        setY(getY() - speed);
        if(hitWall(walls)){
            setY(getY()+speed);
        }
    }
    public void moveDown(ArrayList<Brick> walls) {
        moving=true;
        direction="down";
        setY(getY() + speed);
        if(hitWall(walls)){
            setY(getY()-speed);
        }
    }
    public void moveLeft(ArrayList<Brick> walls) {
        moving=true;
        direction="left";
        setX(getX() - speed);
        if(hitWall(walls)){
            setX(getX()+speed);
        }
    }
    public void moveRight(ArrayList<Brick> walls) {
        moving=true;
        direction="right";
        setX(getX() + speed);
        if(hitWall(walls)){
            setX(getX()-speed);
        }
    }
    public void moveDiag(int xDir, int yDir) {
        setX(getX() + (speed * xDir));
        setY(getY() + (speed * yDir));
    }


    public void paint(Graphics window)
    {
        int count=3;
        if(direction.equals("left") || direction.equals("right")){
            count=4;
        }
        if(moving){
            tick++;
            if(tick>=8){
                tick=0;
                frame++;
            }
        }
        else{
            frame=0;
        }
        if(frame>=count){
            frame=0;
        }
        Image i=down1;
        Graphics2D g2 = (Graphics2D) window;
        if(direction.equals("down")){
            if(frame==0){
                i=down1;
            }
            if(frame==1){
                i=down2;
            }
            if(frame==2) {
                i = down3;
            }
        }
        if(direction.equals("left")){
            if(frame==0){
                i=left1;
            }
            if(frame==1){
                i=left2;
            }
            if(frame==2){
                i=left3;
            }
            if(frame==3){
                i=left4;
            }
        }
        if(direction.equals("right")){
            if(frame==0){
                i=right1;
            }
            if(frame==1){
                i=right2;
            }
            if(frame==2){
                i=right3;
            }
            if(frame==3){
                i=right4;
            }

        }
        if(direction.equals("up")){
            if(frame==0){
                i=up1;
            }
            if(frame==1){
                i=up2;
            }
            if(frame==2){
                i=up3;
            }
        }
        g2.drawImage(i, getX(), getY(), getW(), getH(), this);
    }
}