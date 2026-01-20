package map;
import gameobject.GameObject;

/**
 * Represents a platform in the Donkey Pong game map.
 * Extends GameObject to represent platforms that Mario can stand on.
 */
public class Platform extends GameObject {
    private boolean isSolid;
    private boolean isBreakable;
    
    /**
     * Default constructor for Platform.
     */
    public Platform() {
        super();
        this.isSolid = true;
        this.isBreakable = false;
    }
    
    /**
     * Constructor with position and size parameters.
     * @param x The x-coordinate of the platform
     * @param y The y-coordinate of the platform
     * @param width The width of the platform
     * @param height The height of the platform
     */
    public Platform(int x, int y, int width, int height) {
        super(x, y, width, height);
        this.isSolid = true;
        this.isBreakable = false;
    }
    
    /**
     * Checks if a GameObject is on this platform.
     * @param gameObject The GameObject to check
     * @return true if the object is on the platform, false otherwise
     */
    public boolean isOnPlatform(GameObject gameObject) {
        boolean isOnPlatform = gameObject.getY() + gameObject.getHeight() == this.getY() &&
                gameObject.getX() + gameObject.getWidth() > this.getX() &&
                gameObject.getX() < this.getX() + this.getWidth();

        System.out.println("isOnPlatform: " + isOnPlatform);
        return isOnPlatform;
    }
    
    // Getters and Setters
    public boolean isSolid() {
        return isSolid;
    }
    
    public void setSolid(boolean solid) {
        isSolid = solid;
    }
    
    public boolean isBreakable() {
        return isBreakable;
    }
    
    public void setBreakable(boolean breakable) {
        isBreakable = breakable;
    }
}
