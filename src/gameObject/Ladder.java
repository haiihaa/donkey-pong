package gameobject;
/**
 * Represents a ladder in the Donkey Pong game map.
 * Extends GameObject to represent ladders that Mario can climb.
 */
public class Ladder extends GameObject {
    private boolean isClimbable;
    
    /**
     * Default constructor for Ladder.
     */
    public Ladder() {
        super();
        this.isClimbable = true;
    }
    
    /**
     * Constructor with position and size parameters.
     * @param x The x-coordinate of the ladder
     * @param y The y-coordinate of the ladder
     * @param width The width of the ladder
     * @param height The height of the ladder
     */
    public Ladder(int x, int y, int width, int height) {
        super(x, y, width, height);
        this.isClimbable = true;
    }
    
    /**
     * Checks if a position is at this ladder.
     * @param x The x-coordinate to check
     * @param y The y-coordinate to check
     * @return true if the position is at the ladder, false otherwise
     */
    public boolean isAtPosition(int x, int y) {
        boolean isAtPosition = x >= this.getX() && x <= this.getX() + this.getWidth() &&
               y >= this.getY() && y <= this.getY() + this.getHeight();

        System.out.println("isAtPosition: " + isAtPosition);
        return isAtPosition;
    }
    
    // Getters and Setters
    public boolean isClimbable() {
        return isClimbable;
    }
    
    public void setClimbable(boolean climbable) {
        isClimbable = climbable;
        System.out.println("set ladder climbable-ability: " + isClimbable);
    }
}
