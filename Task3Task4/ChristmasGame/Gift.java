import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Collectible Christmas gift that moves horizontally from right to left.
 * Speed increases based on the current level.
 */
public class Gift extends Actor
{
    private int speed;

    /**
     * Sets the gift speed depending on the level.
     */
    public Gift(int level)
    {
        this.speed = 2 + level; // Level 1: 3px, Level 2: 4px, Level 3: 5px
        getImage().scale(40, 40);
    }

    /**
     * Moves left across the screen and respawns on the right when reaching the edge.
     */
    public void act()
    {
        setLocation(getX() - speed, getY());

        if (getX() <= 5)
        {
            setLocation(getWorld().getWidth() - 10, Greenfoot.getRandomNumber(getWorld().getHeight() - 60) + 30);
        }
    }
}