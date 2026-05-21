import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MyWorld extends World
{
    protected int direction = 0;
    
    /**
     * Constructor for objects of class MyWorld.
     * 
     */
    public MyWorld()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(800, 500, 1); 
        prepare();
    }
    
    /**
     * Prepare the world for the start of the program.
     * That is: create the initial objects and add them to the world.
     */
    private void prepare()
    {
        player1 player1 = new player1();
        addObject(player1,110,362);

        platform3 platform3 = new platform3();
        addObject(platform3,394,284);
        platform2 platform2 = new platform2();
        addObject(platform2,240,99);
        platform2 platform22 = new platform2();
        addObject(platform22,566,143);
        removeObject(platform3);
        platform22.setLocation(265,313);
        platform2.setLocation(569,242);
        platform22.setLocation(251,306);
        platform22.setLocation(261,164);
        platform2.setLocation(548,165);
        platform3 platform32 = new platform3();
        addObject(platform32,401,297);
        platform22.setLocation(276,149);
        platform2.setLocation(555,159);
        platform22.setLocation(257,157);
        player1.setLocation(240,215);
        platform32.setLocation(421,381);
        player1.setLocation(214,309);
        platform22.setLocation(273,243);
        platform2.setLocation(561,244);
        platform2 platform23 = new platform2();
        addObject(platform23,417,123);
        lorax lorax = new lorax();
        addObject(lorax,553,305);
        platform32.setLocation(607,408);
        lorax.setLocation(243,307);
        player1.setLocation(562,309);
        lorax.setLocation(226,309);
        platform32.setLocation(335,382);
        platform32.setLocation(499,376);
        platform32.setLocation(409,401);
        platform32.setLocation(422,378);
        platform32.setLocation(429,406);
        platform32.setLocation(421,396);
    }

    public void leftdirection(){
        direction=1;
    }
 
    public void rightdirection(){
        direction=0;
    }
 
    public int getdirection(){
        return direction;
    }
}
