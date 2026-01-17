package gameobject;
/**
 * Represents the Gorilla (Donkey Kong) enemy in Donkey Pong.
 * Extends Character and implements Gorilla-specific behaviors.
 */
public class Gorilla extends Character {
    private int throwInterval;
    private int throwCount;
    private boolean isThrowing;
    
    /**
     * Default constructor for Gorilla.
     */
    public Gorilla() {
        super();
        this.throwInterval = 100;
        this.throwCount = 0;
        this.isThrowing = false;
    }
    
    /**
     * Constructor with position parameters.
     * @param x The x-coordinate of the Gorilla
     * @param y The y-coordinate of the Gorilla
     */
    public Gorilla(int x, int y) {
        super(x, y);
        this.throwInterval = 100;
        this.throwCount = 0;
        this.isThrowing = false;
    }
    
    /**
     * Constructor with position and size parameters.
     * @param x The x-coordinate of the Gorilla
     * @param y The y-coordinate of the Gorilla
     * @param width The width of the Gorilla
     * @param height The height of the Gorilla
     */
    public Gorilla(int x, int y, int width, int height) {
        super(x, y, width, height);
        this.throwInterval = 100;
        this.throwCount = 0;
        this.isThrowing = false;
    }
    
    /**
     * Overrides the update method from GameObject.
     * Implements Gorilla-specific update logic.
     */
    @Override
    public void update() {
        throwCount++;
        if (throwCount >= throwInterval) {
            throwCask();
            throwCount = 0;
        }
        // Additional Gorilla-specific update logic
    }
    
    /**
     * Overrides the performAction method from Character.
     * Implements Gorilla's specific action (throwing casks).
     */
    @Override
    public void performAction() {
        throwCask();
        System.out.println("Gorilla performed action (throw cask)!");
    }
    
    /**
     * Makes the Gorilla throw a cask.
     */
    public void throwCask() {
        isThrowing = true;
        // Logic to create and throw a cask
        System.out.println("Gorilla threw a cask!");
    }
    
    /**
     * Makes the Gorilla throw a cask with specified speed.
     * Method overloading - same method name, different parameters.
     * @param throwSpeed The speed at which to throw the cask
     */
    public void throwCask(int throwSpeed) {
        isThrowing = true;
        // Logic to create and throw a cask with specific speed
        System.out.println("Gorilla threw a cask with speed " + throwSpeed + "!");
    }
    
    /**
     * Makes the Gorilla throw multiple casks.
     * Method overloading - same method name, different parameters.
     * @param numberOfCasks The number of casks to throw
     * @param throwSpeed The speed at which to throw the casks
     */
    public void throwCask(int numberOfCasks, int throwSpeed) {
        isThrowing = true;
        // Logic to create and throw multiple casks
        System.out.println("Gorilla threw " + numberOfCasks + " casks with speed " + throwSpeed + "!");
    }
    
    /**
     * Sets the interval between cask throws.
     * @param interval The interval in game ticks
     */
    public void setThrowInterval(int interval) {
        this.throwInterval = interval;
    }
    
    // Getters and Setters
    public int getThrowInterval() {
        return throwInterval;
    }
    
    public int getThrowCount() {
        return throwCount;
    }
    
    public void setThrowCount(int throwCount) {
        this.throwCount = throwCount;
    }
    
    public boolean isThrowing() {
        return isThrowing;
    }
    
    public void setThrowing(boolean throwing) {
        isThrowing = throwing;
    }
}
