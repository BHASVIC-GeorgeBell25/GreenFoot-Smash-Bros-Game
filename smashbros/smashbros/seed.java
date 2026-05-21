import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
 
/**
* Write a description of class seed here.
* 
* @author (your name) 
* @version (a version number or a date)
*/
public class seed extends Actor
{
    private int direction;
    private int y;
    private int x;
    /**
     * Act - do whatever the seed wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        move();
        despawn();
    }
    public void move(){
        MyWorld world=(MyWorld)getWorld();
        direction=world.getdirection();
        x=getX();
        if(direction==0){
            //while(x>0||x<799){
                move(10);
        //}
        }
        else{
         //  while(x>0||x<799){
                move(-10);
        }
    }
    public void despawn(){
        x=getX();
        if(x<=0 || x>=799){
            World world =getWorld();
            world.removeObject(this);
        }
    }
}