import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class platform here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class platform extends Actor
{
    /**
     * Act - do whatever the platform wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    
    public void act()
    {
        spawnpower();
    }
    public void spawnpower(){
        int powerupspawn=Greenfoot.getRandomNumber(10);
        if (powerupspawn==1){
            World world=getWorld();
            world.addObject(new powerup(),400,0);
        }
    }
}
