import java.awt.*;
import java.util.ArrayList;

public class Enemy extends Brick {
    String type; // grunt or ghost
    int speed;
    int health;
    int damage;
    Image right1,right2,right3,right4,right5,left1,left2,left3,left4,left5,up1,up2,up3,up4,up5,down1,down2,down3,down4,down5;
    String direction="down";
    int frame=0;
    int tick=0;

    public Enemy(int x,int y, String typ){
        super(x, y, 32,32);//changed the enemies to be bigger esp w/ the new floors and walls
        type=typ;
        if(type.equals("grunt")){
            speed=1;
            health=2;
            damage=1;
        }
        if(type.equals("ghost")){
            speed=1;
            health=1;
            damage=20;
        }
        down1=Toolkit.getDefaultToolkit().getImage(type+"_down1.png");
        down2=Toolkit.getDefaultToolkit().getImage(type+"_down2.png");
        down3=Toolkit.getDefaultToolkit().getImage(type+"_down3.png");
        down4=Toolkit.getDefaultToolkit().getImage(type+"_down4.png");
        down5=Toolkit.getDefaultToolkit().getImage(type+"_down5.png");
        up1=Toolkit.getDefaultToolkit().getImage(type+"_up1.png");
        up2=Toolkit.getDefaultToolkit().getImage(type+"_up2.png");
        up3=Toolkit.getDefaultToolkit().getImage(type+"_up3.png");
        up4=Toolkit.getDefaultToolkit().getImage(type+"_up4.png");
        up5=Toolkit.getDefaultToolkit().getImage(type+"_up5.png");
        left1=Toolkit.getDefaultToolkit().getImage(type+"_left1.png");
        left2=Toolkit.getDefaultToolkit().getImage(type+"_left2.png");
        left3=Toolkit.getDefaultToolkit().getImage(type+"_left3.png");
        left4=Toolkit.getDefaultToolkit().getImage(type+"_left4.png");
        left5=Toolkit.getDefaultToolkit().getImage(type+"_left5.png");
        right1=Toolkit.getDefaultToolkit().getImage(type+"_right1.png");
        right2=Toolkit.getDefaultToolkit().getImage(type+"_right2.png");
        right3=Toolkit.getDefaultToolkit().getImage(type+"_right3.png");
        right4=Toolkit.getDefaultToolkit().getImage(type+"_right4.png");
        right5=Toolkit.getDefaultToolkit().getImage(type+"_right5.png");
    }

    public boolean hitWall(ArrayList<Brick> walls){
        for(Brick b: walls){
            if(intersects(b)){
                return true;
            }
        }
        return false;
    }

    public void move(Player a, ArrayList<Brick> walls){
        int x=a.getX()-getX();
        int y=a.getY()-getY();
        if(Math.abs(x)>Math.abs(y)){
            if(x>0){
                direction="right";
            }
            else{
                direction="left";
            }
        }
        else{
            if(y>0){
                direction="down";
            }
            else{
                direction="up";
            }
        }
        if(a.getX()>getX()){
            setX(getX() + speed);
            if(hitWall(walls)){
                setX(getX()-speed);
            }

        }
        if(a.getX()<getX()){
            setX(getX() - speed);
            if(hitWall(walls)){
                setX(getX()+speed);
            }
        }
        if(a.getY()<getY()){
            setY(getY() - speed);
            if(hitWall(walls)){
                setY(getY()+speed);
            }
        }
        if(a.getY()>getY()){
            setY(getY() + speed);
            if(hitWall(walls)){
                setY(getY()-speed);
            }
        }
    }
    public void paint(Graphics window)
    {
        tick++;
        if(tick>=8){
            tick=0;
            frame++;
        }
        if(frame>=5){
            frame=0;
        }
        Image i=down1;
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
            if(frame==4){
                i=right5;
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
            if(frame==4){
                i=left5;
            }
        }
        if(direction.equals("down")){
            if(frame==0){
                i=down1;
            }
            if(frame==1){
                i=down2;
            }
            if(frame==2){
                i=down3;
            }
            if(frame==3){
                i=down4;
            }
            if(frame==4){
                i=down5;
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
            if(frame==3){
                i=up4;
            }
            if(frame==4){
                i=up5;
            }
        }
        Graphics2D g2 = (Graphics2D) window;
        g2.drawImage(i, getX(), getY(), getW(), getH(), this);
    }

}
