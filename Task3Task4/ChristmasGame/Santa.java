import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * The player character (Santa) controlled using keyboard arrows or WASD.
 * Collects gifts to advance through the 3 levels and avoids hazards.
 */
public class Santa extends Actor
{
    private int speed = 5;              // Movement speed in pixels
    private int invulnerableTimer = 0;  // Cooldown frames after taking damage
    
    /**
     * Scales Santa's image to fit the game world nicely.
     */
    public Santa()
    {
        getImage().scale(45, 65);
    }

    /**
     * Main act loop: handles movement, collisions, and invulnerability cooldown.
     */
    public void act()
    {
        handleMovement();
        checkCollisions();
        
        if (invulnerableTimer > 0)
        {
            invulnerableTimer--;
        }
    }

    /**
     * Moves Santa up, down, left, or right based on arrow keys or WASD.
     */
    private void handleMovement()
    {
        if (Greenfoot.isKeyDown("up") || Greenfoot.isKeyDown("w"))
        {
            setLocation(getX(), getY() - speed);
        }
        if (Greenfoot.isKeyDown("down") || Greenfoot.isKeyDown("s"))
        {
            setLocation(getX(), getY() + speed);
        }
        if (Greenfoot.isKeyDown("left") || Greenfoot.isKeyDown("a"))
        {
            setLocation(getX() - speed, getY());
        }
        if (Greenfoot.isKeyDown("right") || Greenfoot.isKeyDown("d"))
        {
            setLocation(getX() + speed, getY());
        }
    }

    /**
     * Checks if Santa touches a Gift (adds score) or an obstacle (loses a life).
     */
    private void checkCollisions()
    {
        MyWorld world = (MyWorld) getWorld();
        
        // Check collision with a Gift
        Actor gift = getOneIntersectingObject(Gift.class);
        if (gift != null)
        {
            world.removeObject(gift);
            world.addScore(1);
            return;
        }

        // Check collision with hazards (Snowflake or Enemy) if not invulnerable
        if (invulnerableTimer == 0)
        {
            Actor snowflake = getOneIntersectingObject(Snowflake.class);
            Actor enemy = getOneIntersectingObject(Enemy.class);
            
            if (snowflake != null || enemy != null)
            {
                if (snowflake != null) world.removeObject(snowflake);
                if (enemy != null) world.removeObject(enemy);
                
                world.loseLife();
                invulnerableTimer = 40; // Brief protection so you don't lose all lives at once
            }
        }
    }
}