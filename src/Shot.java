import java.awt.*;
public class Shot extends Brick{
    int xSpeed;
    int ySpeed;
    Image i;

    public Shot(int x, int y, int w, int h, int xs, int ys){
        super(x, y, w, h);
        xSpeed = xs;
        ySpeed=ys;
        i=Toolkit.getDefaultToolkit().getImage("fireball.png");

    }

    public void move(){
        setX(getX() + xSpeed);
        setY(getY() + ySpeed);

    }

    public void paint(Graphics window) {
        Graphics2D g2 = (Graphics2D) window;
        g2.drawImage(i, getX(), getY(), getW(), getH(), this);
    }


}
