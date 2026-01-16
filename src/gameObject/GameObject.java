package gameObject;
/**
 * Base class for all game objects in Donkey Pong.
 * Provides common properties and methods for all game entities.
 */
public class GameObject {
    private int x;
    private int y;
    private int width;
    private int height;
    private boolean isVisible;
    
    /**
     * Default constructor for GameObject.
     */
    public GameObject() {
        this.x = 0;
        this.y = 0;
        this.width = 0;
        this.height = 0;
        this.isVisible = true;
    }
    
    /**
     * Constructor with position parameters.
     * @param x The x-coordinate of the object
     * @param y The y-coordinate of the object
     */
    public GameObject(int x, int y) {
        this.x = x;
        this.y = y;
        this.width = 0;
        this.height = 0;
        this.isVisible = true;
    }
    
    /**
     * Constructor with position and size parameters.
     * @param x The x-coordinate of the object
     * @param y The y-coordinate of the object
     * @param width The width of the object
     * @param height The height of the object
     */
    public GameObject(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.isVisible = true;
    }
    
    /**
     * Updates the game object's state.
     * This method should be overridden by subclasses.
     */
    public void update() {
        // Base implementation - can be overridden
    }
    
    /**
     * Renders the game object.
     * This method should be overridden by subclasses.
     */
    public void render() {
        // Base implementation - can be overridden
    }
    
    /**
     * Checks if this object collides with another object.
     * @param other The other GameObject to check collision with
     * @return true if objects collide, false otherwise
     */
    public boolean checkCollision(GameObject other) {
        return this.x < other.x + other.width &&
               this.x + this.width > other.x &&
               this.y < other.y + other.height &&
               this.y + this.height > other.y;
    }
    
    // Getters and Setters
    public int getX() {
        return x;
    }
    
    public void setX(int x) {
        this.x = x;
    }
    
    public int getY() {
        return y;
    }
    
    public void setY(int y) {
        this.y = y;
    }
    
    public int getWidth() {
        return width;
    }
    
    public void setWidth(int width) {
        this.width = width;
    }
    
    public int getHeight() {
        return height;
    }
    
    public void setHeight(int height) {
        this.height = height;
    }
    
    public boolean isVisible() {
        return isVisible;
    }
    
    public void setVisible(boolean visible) {
        this.isVisible = visible;
    }
}
