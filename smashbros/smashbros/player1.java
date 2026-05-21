import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class player1 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class player1 extends Actor
{
    public static final int GRAVITY = 1;
    protected int ySpeed = 0;
    protected int check = 0;
    protected int timer = 0;
    protected int impulse = 0;
    public int p1rotation = getRotation();
    public int switch1 = 0;
    public void act()
    {
        if (Greenfoot.isKeyDown("left")){
            move(-4);
            switch1 = 1;
        }
        if (Greenfoot.isKeyDown("right")){
            move(4);
            switch1 = 0;
        }
        if (Greenfoot.isKeyDown("l")){
            World MyWorld = getWorld();
            MyWorld.addObject(new projectile(), getX(), getY());
        }
        if ((getY() > 470)){
            ySpeed = 0;
            setLocation(getX() ,470);
            if (Greenfoot.isKeyDown("up")){
                ySpeed=17;
            }    
        }
        
        setLocation(getX(),getY() - ySpeed);
        ySpeed = ySpeed - GRAVITY;
        //((getY()<y2 + 50)||(getY()>y2 - 50))
        //&& (Greenfoot.isKeyDown("left"))
        //&& (Greenfoot.isKeyDown("right")
        Actor platform = getOneIntersectingObject(platform.class);
        if (platform != null){
            int x1 = platform.getX();
            int y1 = platform.getY();
            if ((getX()>x1+70)){
                World MyWorld = getWorld();
                setLocation(x1 + 80, getY());
            }
            else if ((getX()<x1-70)){
                World MyWorld = getWorld();
                setLocation(x1 - 80, getY());
            }
            else if ((getY()>y1) && ((getX()<x1 + 65)||(getX()>x1 - 65))){
                World MyWorld = getWorld();
                setLocation(getX(), y1 + 64);
                ySpeed = 0;
            }
            else if ((getY()<y1) && ((getX()<x1 + 65)||(getX()>x1 - 65))){
                World MyWorld = getWorld();
                setLocation(getX(), y1 - 56);
                ySpeed = 0;
            }
            if ((ySpeed == 0) && (Greenfoot.isKeyDown("up"))){
                ySpeed = 17;
            }
            check = 1;
            timer = 10;
        }
        if (platform == null){
            timer = timer - 1;
            impulse = impulse - 1;
            if (timer > 0){
                if (Greenfoot.isKeyDown("up")&&(impulse<0)){
                    ySpeed = 17;
                    impulse = 10;
                }
            }
        }
        Actor platform2 = getOneIntersectingObject(platform2.class);
        if (platform2 != null){
            int x2 = platform2.getX();
            int y2 = platform2.getY();
            if ((getX()>x2+90)){
                World MyWorld = getWorld();
                setLocation(x2 + 95, getY());
            }
            else if ((getX()<x2-90)){
                World MyWorld = getWorld();
                setLocation(x2 - 95, getY());
            }
            else if ((getY()>y2) && ((getX()<x2 + 89)||(getX()>x2 - 89))){
                World MyWorld = getWorld();
                setLocation(getX(), y2 + 50);
                ySpeed = 0;
            }
            else if ((getY()<y2) && ((getX()<x2 + 89)||(getX()>x2 - 89))){
                World MyWorld = getWorld();
                setLocation(getX(), y2 - 48);
                ySpeed = 0;
            }
            if ((ySpeed == 0) && (Greenfoot.isKeyDown("up")) && (getY()<y2)){
                ySpeed = 17;
            }
            check = 1;
            timer = 10;
        }
        if (platform2 == null){
            timer = timer - 1;
            impulse = impulse - 1;
            if (timer > 0){
                if (Greenfoot.isKeyDown("up")&&(impulse<0)){
                    ySpeed = 17;
                    impulse = 10;
                }
            }
        }
        Actor platform3 = getOneIntersectingObject(platform3.class);
        if (platform3 != null){
            int x3 = platform3.getX();
            int y3 = platform3.getY();
            if ((getX()>x3+270)){
                World MyWorld = getWorld();
                setLocation(x3 + 278, getY());
            }
            else if ((getX()<x3-270)){
                World MyWorld = getWorld();
                setLocation(x3 - 278, getY());
            }
            else if ((getY()>y3) && ((getX()<x3 + 250)||(getX()>x3 - 250))){
                World MyWorld = getWorld();
                setLocation(getX(), y3 + 62);
                ySpeed = 0;
            }
            else if ((getY()<y3) && ((getX()<x3 + 250)||(getX()>x3 - 250))){
                World MyWorld = getWorld();
                setLocation(getX(), y3 - 62);
                ySpeed = 0;
            }
            if ((ySpeed == 0) && (Greenfoot.isKeyDown("up"))){
                ySpeed = 17;
            }
            check = 1;
            timer = 10;
        }
        if (platform3 == null){
            timer = timer - 1;
            impulse = impulse - 1;
            if (timer > 0){
                if (Greenfoot.isKeyDown("up")&&(impulse<0)){
                    ySpeed = 17;
                    impulse = 10;
                }
            }
        }
        Actor seed = getOneIntersectingObject(seed.class);
        if (seed != null) {
            World world;
            world = getWorld();
            setLocation(getX()+100,getY());
            world.removeObject(seed);
        }
        if (getY()>= getWorld().getHeight() - 31)
        {
            World world;
            world = getWorld();
            world.addObject(new title(),400,250);
            world.removeObject(this);
        }
    }
}
