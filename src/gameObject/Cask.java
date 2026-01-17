package gameobject;
/**
 * Represents a Cask (barrel) thrown by the Gorilla in Donkey Pong.
 * Extends GameObject and implements cask-specific behaviors.
 */
public class Cask extends GameObject {
    private int velocityX;
    private int velocityY;
    private boolean isRolling;
    private boolean isFalling;
    private int damage;
    
    /**
     * Default constructor for Cask.
     */
    public Cask() {
        super();
        this.velocityX = 0;
        this.velocityY = 0;
        this.isRolling = false;
        this.isFalling = false;
        this.damage = 10;
    }
    
    /**
     * Constructor with position parameters.
     * @param x The x-coordinate of the cask
     * @param y The y-coordinate of the cask
     */
    public Cask(int x, int y) {
        super(x, y);
        this.velocityX = 3;
        this.velocityY = 0;
        this.isRolling = true;
        this.isFalling = false;
        this.damage = 10;
    }
    
    /**
     * Constructor with position and velocity parameters.
     * @param x The x-coordinate of the cask
     * @param y The y-coordinate of the cask
     * @param velocityX The horizontal velocity of the cask
     * @param velocityY The vertical velocity of the cask
     */
    public Cask(int x, int y, int velocityX, int velocityY) {
        super(x, y);
        this.velocityX = velocityX;
        this.velocityY = velocityY;
        this.isRolling = velocityY == 0;
        this.isFalling = velocityY > 0;
        this.damage = 10;
    }
    
    /**
     * Constructor with position, size, and velocity parameters.
     * @param x The x-coordinate of the cask
     * @param y The y-coordinate of the cask
     * @param width The width of the cask
     * @param height The height of the cask
     * @param velocityX The horizontal velocity of the cask
     * @param velocityY The vertical velocity of the cask
     */
    public Cask(int x, int y, int width, int height, int velocityX, int velocityY) {
        super(x, y, width, height);
        this.velocityX = velocityX;
        this.velocityY = velocityY;
        this.isRolling = velocityY == 0;
        this.isFalling = velocityY > 0;
        this.damage = 10;
    }
    
    /**
     * Overrides the update method from GameObject.
     * Implements cask-specific physics and movement.
     */
    @Override
    public void update() {
        // Update position based on velocity
        setX(getX() + velocityX);
        setY(getY() + velocityY);
        
        // Apply gravity if falling
        if (isFalling) {
            velocityY += 2; // Gravity effect
        }
        
        // Handle bouncing or stopping when hitting boundaries
        // Additional cask-specific update logic
    }
    
    /**
     * Makes the cask start rolling.
     */
    public void startRolling() {
        this.isRolling = true;
        this.isFalling = false;
        this.velocityY = 0;
        System.out.println("cask started rolling!");
    }
    
    /**
     * Makes the cask start rolling with a specific speed.
     * Method overloading - same method name, different parameters.
     * @param speed The speed at which to roll
     */
    public void startRolling(int speed) {
        this.isRolling = true;
        this.isFalling = false;
        this.velocityX = speed;
        this.velocityY = 0;
        System.out.println("cask started rolling with speed " + speed + "!");
    }
    
    /**
     * Makes the cask start falling.
     */
    public void startFalling() {
        this.isFalling = true;
        this.isRolling = false;
        this.velocityY = 5; // Initial fall velocity
        System.out.println("cask started falling!");
    }
    
    /**
     * Makes the cask start falling with a specific initial velocity.
     * Method overloading - same method name, different parameters.
     * @param initialVelocity The initial falling velocity
     */
    public void startFalling(int initialVelocity) {
        this.isFalling = true;
        this.isRolling = false;
        this.velocityY = initialVelocity;
        System.out.println("cask started falling with initial velocity " + initialVelocity + "!");
    }
    
    /**
     * Reverses the horizontal direction of the cask.
     */
    public void reverseDirection() {
        this.velocityX = -this.velocityX;
        System.out.println("cask reversed direction!");
    }
    
    /**
     * Checks if the cask hits Mario.
     * @param mario The Mario object to check collision with
     * @return true if cask hits Mario, false otherwise
     */
    public boolean hitsMario(Mario mario) {
        boolean isHit = checkCollision(mario);
        if (isHit) {
            System.out.println("cask hits Mario!");
            return true;
        }
        System.out.println("cask does not hit Mario!");
        return false;
    }
    
    // Getters and Setters
    public int getVelocityX() {
        return velocityX;
    }
    
    public void setVelocityX(int velocityX) {
        this.velocityX = velocityX;
    }
    
    public int getVelocityY() {
        return velocityY;
    }
    
    public void setVelocityY(int velocityY) {
        this.velocityY = velocityY;
    }
    
    public boolean isRolling() {
        return isRolling;
    }
    
    public void setRolling(boolean rolling) {
        isRolling = rolling;
    }
    
    public boolean isFalling() {
        return isFalling;
    }
    
    public void setFalling(boolean falling) {
        isFalling = falling;
    }
    
    public int getDamage() {
        return damage;
    }
    
    public void setDamage(int damage) {
        this.damage = damage;
    }
}
