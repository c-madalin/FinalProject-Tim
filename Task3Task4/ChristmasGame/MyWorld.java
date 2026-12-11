import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Main game world managing the 3 Christmas levels, score, lives, and win/loss states.
 */
public class MyWorld extends World
{
    private int score = 0;
    private int lives = 3;
    private int level = 1;

    /**
     * Constructor for MyWorld: initializes the 600x400 world and starts Level 1.
     */
    public MyWorld()
    {    
        super(600, 400, 1); 
        setupLevel(1);
    }

    /**
     * Clears previous objects and spawns actors according to the current level.
     */
    private void setupLevel(int newLevel)
    {
        this.level = newLevel;
        removeObjects(getObjects(null)); // Clear all existing actors

        // Spawn player (Santa) on the left side
        addObject(new Santa(), 80, getHeight() / 2);

        // Spawn collectibles and hazards based on level progression
        if (level == 1)
        {
            addObject(new Gift(1), 550, 120);
            addObject(new Gift(1), 580, 280);
            addObject(new Snowflake(1), 300, 30);
            addObject(new Enemy(1), 430, 200);
        }
        else if (level == 2)
        {
            addObject(new Gift(2), 550, 100);
            addObject(new Gift(2), 580, 300);
            addObject(new Snowflake(2), 250, 20);
            addObject(new Snowflake(2), 400, 150);
            addObject(new Enemy(2), 350, 200);
        }
        else if (level == 3)
        {
            addObject(new Gift(3), 550, 90);
            addObject(new Gift(3), 580, 200);
            addObject(new Gift(3), 560, 310);
            addObject(new Snowflake(3), 230, 20);
            addObject(new Snowflake(3), 380, 180);
            addObject(new Enemy(3), 310, 100);
            addObject(new Enemy(3), 460, 300);
        }

        updateHUD();
    }

    /**
     * Updates the top status bar showing Level, Score, and Lives.
     */
    private void updateHUD()
    {
        showText("Level: " + level + "/3   |   Gifts: " + score + "/15   |   Lives: " + lives, 300, 20);
    }

    /**
     * Increases the player's score and advances to the next level at 5 and 10 points.
     */
    public void addScore(int points)
    {
        score += points;

        // Respawn a new gift so there are always gifts to collect
        addObject(new Gift(level), getWidth() - 15, Greenfoot.getRandomNumber(getHeight() - 60) + 30);

        // Check level progression thresholds
        if (score == 5 && level == 1)
        {
            setupLevel(2);
        }
        else if (score == 10 && level == 2)
        {
            setupLevel(3);
        }
        else if (score >= 15)
        {
            updateHUD();
            showText("MERRY CHRISTMAS! YOU DELIVERED ALL 15 GIFTS!", 300, 200);
            Greenfoot.stop();
        }
        else
        {
            updateHUD();
        }
    }

    /**
     * Decreases lives when Santa hits an obstacle; ends the game at 0 lives.
     */
    public void loseLife()
    {
        lives--;
        updateHUD();

        if (lives <= 0)
        {
            showText("GAME OVER! Press Reset to try again.", 300, 200);
            Greenfoot.stop();
        }
    }
}