package gameobject;
/**
 * Represents Mario, the main character in Donkey Pong.
 * Extends Character and implements Mario-specific behaviors.
 */
public class Mario extends Character {
    private int score;
    private int lives;
    private boolean isJumping;
    
    /**
     * Default constructor for Mario.
     */
    public Mario() {
        super();
        this.score = 0;
        this.lives = 3;
        this.isJumping = false;
    }
    
    /**
     * Constructor with position parameters.
     * @param x The x-coordinate of Mario
     * @param y The y-coordinate of Mario
     */
    public Mario(int x, int y) {
        super(x, y);
        this.score = 0;
        this.lives = 3;
        this.isJumping = false;
    }
    
    /**
     * Constructor with position and size parameters.
     * @param x The x-coordinate of Mario
     * @param y The y-coordinate of Mario
     * @param width The width of Mario
     * @param height The height of Mario
     */
    public Mario(int x, int y, int width, int height) {
        super(x, y, width, height);
        this.score = 0;
        this.lives = 3;
        this.isJumping = false;
    }
    
    /**
     * Overrides the update method from GameObject.
     * Implements Mario-specific update logic.
     */
    @Override
    public void update() {
        if (isJumping) {
            // Handle jumping animation/logic
            setY(getY() - 10);
            isJumping = false;
        }
        // Additional Mario-specific update logic
    }
    
    /**
     * Overrides the performAction method from Character.
     * Implements Mario's specific action (jumping).
     */
    @Override
    public void performAction() {
        jump();
        System.out.println("Mario performed action (jump)!");
    }
    
    /**
     * Makes Mario jump.
     */
    public void jump() {
        if (!isJumping) {
            isJumping = true;
        }
        System.out.println("Mario jumped!");
    }
    
    /**
     * Makes Mario jump to a specific height.
     * Method overloading - same method name, different parameters.
     * @param jumpHeight The height to jump
     */
    public void jump(int jumpHeight) {
        if (!isJumping) {
            isJumping = true;
            setY(getY() - jumpHeight);
        }
        System.out.println("Mario jumped with height " + jumpHeight + "!");
    }
    
    /**
     * Collects a power-up or item.
     * @param points The points to add to score
     */
    public void collectItem(int points) {
        this.score += points;
        System.out.println("Current score: " + this.score);
    }
    
    /**
     * Collects a power-up or item with bonus multiplier.
     * Method overloading - same method name, different parameters.
     * @param points The base points to add
     * @param multiplier The multiplier for the points
     */
    public void collectItem(int points, double multiplier)
    {
        this.score += (int)(points * multiplier);
        System.out.println("Current score: " + this.score);
    }
    
    /**
     * Loses a life when hit by a cask or falling.
     */
    public void loseLife() {
        this.lives--;
        if (this.lives <= 0) {
            setHealth(0);
        }

        System.out.println("Lose life, current lives: " + this.lives);
    }
    
    /**
     * Checks if Mario can climb ladders.
     * @return true if Mario can climb
     */
    public boolean canClimb() {
        return true;
    }
    
    // Getters and Setters
    public int getScore() {
        return score;
    }
    
    public void setScore(int score) {
        this.score = score;
    }
    
    public int getLives() {
        return lives;
    }
    
    public void setLives(int lives) {
        this.lives = lives;
    }
    
    public boolean isJumping() {
        return isJumping;
    }
    
    public void setJumping(boolean jumping) {
        isJumping = jumping;
    }
}
