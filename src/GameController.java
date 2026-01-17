import gameobject.Mario;
import gameobject.Gorilla;
import gameobject.Cask;
import gameobject.Ladder;
import map.Map;
import map.Platform;

public class GameController {
    
    public static void main(String[] args) {
        System.out.println("=== Donkey Pong Game Simulation ===");
        System.out.println();
        
        // Initialize game characters
        Mario mario = new Mario(50, 100);
        Gorilla gorilla = new Gorilla(200, 50);
        
        System.out.println("Game started! Mario and Gorilla are ready.");
        System.out.println();
        
        // Simulate Mario's movement
        System.out.println("--- Mario's Actions ---");
        mario.move("UP");
        mario.move("RIGHT");
        mario.move("DOWN");
        mario.move("LEFT");
        mario.move(10, 15);
        mario.jump();
        mario.jump(20);
        mario.performAction();
        mario.collectItem(100);
        mario.collectItem(50, 2.0);
        mario.loseLife();
        
        System.out.println();
        
        // Simulate Gorilla's movement
        System.out.println("--- Gorilla's Actions ---");
        gorilla.move("UP");
        gorilla.move("LEFT");
        gorilla.move("RIGHT");
        gorilla.move("DOWN");
        gorilla.move(-5, 10);
        gorilla.throwCask();
        gorilla.throwCask(15);
        gorilla.throwCask(3, 10);
        gorilla.performAction();
        
        System.out.println();
        
        // Simulate Cask's movement
        System.out.println("--- Cask's Actions ---");
        Cask cask = new Cask(100, 50);
        cask.startRolling();
        cask.startRolling(10);
        cask.startFalling();
        cask.startFalling(15);
        cask.reverseDirection();
        cask.hitsMario(mario);
        
        System.out.println();
        
        // Simulate Ladder's actions
        System.out.println("--- Ladder's Actions ---");
        Ladder ladder = new Ladder(150, 200, 20, 100);
        ladder.setClimbable(true);
        ladder.setClimbable(false);
        ladder.isAtPosition(150, 200);
        ladder.isAtPosition(500, 500);
        
        System.out.println();
        
        // Simulate Map's actions
        System.out.println("--- Map's Actions ---");
        Map map = new Map(800, 600);
        map.initialize();
        map.isWithinBounds(100, 100);
        map.isWithinBounds(-10, -10);
        map.isWithinBounds(mario);
        map.getPlatform(0);
        map.getPlatform(15);
        map.getLadder(0);
        map.getLadder(10);
        map.canClimbAt(mario);
        map.isOnPlatform(cask);
        
        System.out.println();
        
        // Simulate Platform's actions
        System.out.println("--- Platform's Actions ---");
        Platform platform = new Platform(0, 500, 800, 20);
        platform.isOnPlatform(mario);
        platform.isOnPlatform(cask);
        
        System.out.println();
        System.out.println("=== Game Simulation Complete ===");
    }
}
