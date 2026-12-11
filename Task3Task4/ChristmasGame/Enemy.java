import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Holiday enemy hazard that picks random target coordinates on the screen
 * and moves toward them continuously.
 */
public class Enemy extends Actor
{
    private int speed;
    private int targetX;
    private int targetY;
    private boolean hasTarget = false;

    /**
     * Sets movement speed based on the current level and scales the sprite.
     */
    public Enemy(int level)
    {
        this.speed = 1 + level; // Level 1: 2px, Level 2: 3px, Level 3: 4px
        getImage().scale(50, 60);
    }

    /**
     * Picks a random destination point and moves toward it.
     * Once reached, selects a new random destination.
     */
    public void act()
    {
        // Pick an initial target once the enemy is added to the world
        if (!hasTarget)
        {
            pickNewTarget();
            hasTarget = true;
        }

        // Move toward the target coordinates while keeping the sprite upright
        turnTowards(targetX, targetY);
        move(speed);
        setRotation(0);

        // If close enough to the target, choose a new random position
        if (Math.abs(getX() - targetX) <= speed && Math.abs(getY() - targetY) <= speed)
        {
            pickNewTarget();
        }
    }

    /**
     * Generates random (X, Y) coordinates inside the visible world boundaries.
     */
    private void pickNewTarget()
    {
        World world = getWorld();
        targetX = Greenfoot.getRandomNumber(world.getWidth() - 60) + 30;
        targetY = Greenfoot.getRandomNumber(world.getHeight() - 60) + 30;
    }
}