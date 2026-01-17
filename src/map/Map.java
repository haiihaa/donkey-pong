package map;

import gameobject.Cask;
import gameobject.GameObject;
import gameobject.Ladder;
import gameobject.Mario;

/**
 * Represents the game map/level in Donkey Pong.
 * Contains platforms, ladders, and game boundaries.
 */
public class Map {
    private int width;
    private int height;
    private Platform[] platforms;
    private Ladder[] ladders;
    private int levelNumber;
    private String levelName;
    
    /**
     * Default constructor for Map.
     */
    public Map() {
        this.width = 800;
        this.height = 600;
        this.platforms = new Platform[10];
        this.ladders = new Ladder[5];
        this.levelNumber = 1;
        this.levelName = "Level 1";
    }
    
    /**
     * Constructor with dimensions.
     * @param width The width of the map
     * @param height The height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
        this.platforms = new Platform[10];
        this.ladders = new Ladder[5];
        this.levelNumber = 1;
        this.levelName = "Level 1";
    }
    
    /**
     * Constructor with dimensions and level information.
     * @param width The width of the map
     * @param height The height of the map
     * @param levelNumber The level number
     * @param levelName The name of the level
     */
    public Map(int width, int height, int levelNumber, String levelName) {
        this.width = width;
        this.height = height;
        this.platforms = new Platform[10];
        this.ladders = new Ladder[5];
        this.levelNumber = levelNumber;
        this.levelName = levelName;
    }
    
    /**
     * Initializes the map with default platforms and ladders.
     */
    public void initialize() {
        // Initialize platforms and ladders
        createDefaultPlatforms();
        createDefaultLadders();
        System.out.println("Map initialized!");
    }
    
    /**
     * Creates default platforms for the map.
     */
    private void createDefaultPlatforms() {
        // Create platforms at different heights
        for (int i = 0; i < platforms.length; i++) {
            platforms[i] = new Platform(0, height - (i + 1) * 80, width, 20);
        }
    }
    
    /**
     * Creates default ladders for the map.
     */
    private void createDefaultLadders() {
        // Create ladders connecting platforms
        for (int i = 0; i < ladders.length; i++) {
            ladders[i] = new Ladder(100 + i * 150, height - (i + 1) * 80, 20, 80);
        }
        System.out.println("Default platforms created!");
    }
    
    /**
     * Checks if a position is within map boundaries.
     * @param x The x-coordinate to check
     * @param y The y-coordinate to check
     * @return true if position is within bounds, false otherwise
     */
    public boolean isWithinBounds(int x, int y) {
        boolean isWithinBounds = x >= 0 && x <= width && y >= 0 && y <= height;
        if (isWithinBounds) {
            System.out.println("Position is within bounds!");
        } else {
            System.out.println("Position is not within bounds!");
        }
        return isWithinBounds;
    }
    
    /**
     * Checks if a position is within map boundaries.
     * Method overloading - same method name, different parameters.
     * @param gameObject The GameObject to check bounds for
     * @return true if object is within bounds, false otherwise
     */
    public boolean isWithinBounds(GameObject gameObject) {
        boolean isWithinBounds = gameObject.getX() >= 0 && 
               gameObject.getX() + gameObject.getWidth() <= width &&
               gameObject.getY() >= 0 && 
               gameObject.getY() + gameObject.getHeight() <= height;
        if (isWithinBounds) {
            System.out.println("Object is within bounds!");
        } else {
            System.out.println("Object is not within bounds!");
        }
        return isWithinBounds;
    }
    
    /**
     * Gets the platform at a specific index.
     * @param index The index of the platform
     * @return The Platform at the specified index
     */
    public Platform getPlatform(int index) {
        if (index >= 0 && index < platforms.length) {
            System.out.println("Platform found at index " + index + "!");
            return platforms[index];
        }
        System.out.println("No platform found at index " + index + "!");
        return null;
    }
    
    /**
     * Gets the ladder at a specific index.
     * @param index The index of the ladder
     * @return The Ladder at the specified index
     */
    public Ladder getLadder(int index) {
        if (index >= 0 && index < ladders.length) {
            System.out.println("Ladder found at index " + index + "!");
            return ladders[index];
        }
        System.out.println("No ladder found at index " + index + "!");
        return null;
    }
    
    /**
     * Checks if Mario can climb at a specific position.
     * @param mario The Mario object to check
     * @return true if Mario can climb, false otherwise
     */
    public boolean canClimbAt(Mario mario) {
        for (Ladder ladder : ladders) {
            if (ladder != null && ladder.isAtPosition(mario.getX(), mario.getY())) {
                System.out.println("Mario can climb at position (" + mario.getX() + ", " + mario.getY() + ")!");
                return true;
            }
        }
        System.out.println("Mario cannot climb at position (" + mario.getX() + ", " + mario.getY() + ")!");
        return false;
    }
    
    /**
     * Checks if a cask is on a platform.
     * @param cask The Cask object to check
     * @return true if cask is on a platform, false otherwise
     */
    public boolean isOnPlatform(Cask cask) {
        for (Platform platform : platforms) {
            if (platform != null && platform.isOnPlatform(cask)) {
                System.out.println("Cask is on platform!");
                return true;
            }
        }
        System.out.println("Cask is not on any platform!");
        return false;
    }
    
    // Getters and Setters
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
    
    public Platform[] getPlatforms() {
        return platforms;
    }
    
    public void setPlatforms(Platform[] platforms) {
        this.platforms = platforms;
    }
    
    public Ladder[] getLadders() {
        return ladders;
    }
    
    public void setLadders(Ladder[] ladders) {
        this.ladders = ladders;
    }
    
    public int getLevelNumber() {
        return levelNumber;
    }
    
    public void setLevelNumber(int levelNumber) {
        this.levelNumber = levelNumber;
    }
    
    public String getLevelName() {
        return levelName;
    }
    
    public void setLevelName(String levelName) {
        this.levelName = levelName;
    }
}
