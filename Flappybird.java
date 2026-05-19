import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Flappybird here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Flappybird extends Actor
{
    private double g = 1;
    private int y = 200;
    private boolean haspressed = false;
    private boolean isalive = true;
    private boolean isacross = false;
    private boolean hasaddscore = false;
    public Flappybird(){
        GreenfootImage image = getImage();
        image.scale(50, 40);
    }
    public void act()
    {
        // atribuir "space" para subir
        if(spacePressed()){
            g =-2;
        }
        g +=0.1; // o valor de g aumenta em 0,1 a cada vez
        y += g; // o valor de y nao muda a taxa constante
        setLocation(getX(), (int)(y));
        // se bater o cabo,ele morre
        if(isTouchpipe()){
            isalive = false;
        }
        // game over
        if(isTouchpipe()){
            isalive = false;
        }
        // depois de bater no cano ou cair, ele desaparece
        if(!isalive){
            getWorld().addObject(new Gameover(), 300, 200);
            getWorld().removeObject(this);
        }
        // adicionar a pontuaçao assim que passar pelo cano
        if(!hasaddscore && isacross && isalive){
            
            Score.add(1);
        }
        hasaddscore = isacross;
        
    }
    public boolean spacePressed(){
        boolean pressed = false;
        if(Greenfoot.isKeyDown("Space")){
            if(!haspressed){//votaçao
                
                pressed = true;               
            }
            haspressed = true;
        }else{
            haspressed = false;
        }
        return pressed;
    }
    // voz ao bater no cabo e cair
    public boolean isTouchpipe(){
        isacross = false;
        for(Pipe pipe : getWorld().getObjects(Pipe.class)){
            if(Math.abs(pipe.getX() - getX()) < 69){
            if(Math.abs(pipe.getY() + 30 - getY()) > 37){
                
                isalive = false;
            }
            isacross = true;
        }
        
    }
    return !isalive;
}
}

