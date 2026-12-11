import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Spinning snowflake hazard that rotates continuously while falling down.
 */
public class Snowflake extends Actor
{
    private int fallSpeed;
    private int rotationSpeed;

    /**
     * Initializes falling and rotation speeds based on the current level.
     */
    public Snowflake(int level)
    {
        this.fallSpeed = 1 + level;
        this.rotationSpeed = 3 + level;
        getImage().scale(35, 35);
    }

    /**
     * Spins continuously and moves downward; resets at the top when reaching the bottom.
     */
    public void act()
    {
        turn(rotationSpeed); // Continuous rotation
        setLocation(getX(), getY() + fallSpeed);

        if (getY() >= getWorld().getHeight() - 5)
        {
            setLocation(Greenfoot.getRandomNumber(getWorld().getWidth() - 40) + 20, 10);
        }
    }
}