package gameobject;
/**
 * Abstract base class for game characters (Mario, Gorilla).
 * Extends GameObject and adds character-specific properties.
 */
public abstract class Character extends GameObject {
    private int health;
    private int speed;
    private String direction;
    
    /**
     * Default constructor for Character.
     */
    public Character() {
        super();
        this.health = 100;
        this.speed = 5;
        this.direction = "RIGHT";
    }
    
    /**
     * Constructor with position parameters.
     * @param x The x-coordinate of the character
     * @param y The y-coordinate of the character
     */
    public Character(int x, int y) {
        super(x, y);
        this.health = 100;
        this.speed = 5;
        this.direction = "RIGHT";
    }
    
    /**
     * Constructor with position and size parameters.
     * @param x The x-coordinate of the character
     * @param y The y-coordinate of the character
     * @param width The width of the character
     * @param height The height of the character
     */
    public Character(int x, int y, int width, int height) {
        super(x, y, width, height);
        this.health = 100;
        this.speed = 5;
        this.direction = "RIGHT";
    }
    
    /**
     * Moves the character in the specified direction.
     * @param direction The direction to move ("UP", "DOWN", "LEFT", "RIGHT")
     */
    public void move(String direction) {
        this.direction = direction;
        switch (direction) {
            case "UP":
                setY(getY() - speed);
                break;
            case "DOWN":
                setY(getY() + speed);
                break;
            case "LEFT":
                setX(getX() - speed);
                break;
            case "RIGHT":
                setX(getX() + speed);
                break;
        }
        System.out.println(getClass().getSimpleName() + " moved " + direction + "!");
    }
    
    /**
     * Moves the character by a specific amount.
     * Method overloading - same method name, different parameters.
     * @param deltaX The change in x-coordinate
     * @param deltaY The change in y-coordinate
     */
    public void move(int deltaX, int deltaY) {
        setX(getX() + deltaX);
        setY(getY() + deltaY);
        System.out.println(getClass().getSimpleName() + " moved by (" + deltaX + ", " + deltaY + ")!");
    }
    
    /**
     * Abstract method for character-specific actions.
     * Must be implemented by subclasses.
     */
    public abstract void performAction();
    
    /**
     * Reduces character's health when taking damage.
     * @param damage The amount of damage to take
     */
    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health < 0) {
            this.health = 0;
        }
    }
    
    /**
     * Checks if the character is alive.
     * @return true if health > 0, false otherwise
     */
    public boolean isAlive() {
        return health > 0;
    }
    
    // Getters and Setters
    public int getHealth() {
        return health;
    }
    
    public void setHealth(int health) {
        this.health = health;
    }
    
    public int getSpeed() {
        return speed;
    }
    
    public void setSpeed(int speed) {
        this.speed = speed;
    }
    
    public String getDirection() {
        return direction;
    }
    
    public void setDirection(String direction) {
        this.direction = direction;
    }
}
