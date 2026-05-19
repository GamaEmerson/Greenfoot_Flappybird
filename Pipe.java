import lang.stride.*;
import java.util.*;
import greenfoot.*;

/**
 * 
 */
public class Pipe extends Actor
{

    /**
     * Act - do whatever the Pipe wants to do. This method is called whenever the 'Act' or 'Run' button gets pressed in the environment.
     */
    public Pipe(){
        GreenfootImage image = getImage();
        image.scale(500, 900);
    }
    public void act()
    {
        setLocation(getX() -1, getY());
        if(getX() <= 1){
            setLocation(getX() + 600, Greenfoot.getRandomNumber(250)+50);
        }
    }
}
