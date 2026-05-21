import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
public class projectile extends Actor
{
    private int switch2 = 0;
    public void projectile(){
        //if (switch1 == 0){
        //    switch2 = 0;
        //}
        //else if (switch1 == 0){
        //    switch2 = 0;
        //}
    }
    public void act()
    {
        move(-4);
         if ((getX() <= 5 ||getX()>= getWorld().getWidth() - 5) || ((getY() <= 5 ||getY()>= getWorld().getHeight() - 5)))
        {
           World world;
           world = getWorld();
           world.removeObject(this);
        }
        
    }
}
