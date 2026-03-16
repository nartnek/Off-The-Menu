
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;



// {example} how to use:
// Image farmerFrame = SpriteLoader.getEntitySprite("farmer", "walk", "down", 1);

import javax.swing.ImageIcon;
import java.awt.Image;
import java.net.URL;

/**
 * @author nimarad
 * this class has a factory method for sprite image object creation.
 * Since we need to load different sprites. (sprite_name, direction) like: (Farmer, up)
 */
public class getImage {

    private static final String BASE_PATH = "src/main/resources/assets/";

    /**
     * Loads an entity sprite based on convention:
     * entity_[entityName]_walk_[direction]_[index].png
     */
    public static Image getEntitySprite(String entityName, String action, String direction, int index) {
        String fileName = String.format("entity_%s_%s_%s_%02d.png",
                entityName, action, direction, index);
        // Assuming entity files are in the 'entity' or respective entity folders
        return loadImage(entityName + "/" + fileName);
    }

    /**
     * Loads UI or Object assets based on convention:
     * [category]_[name].png
     */
    public static Image getAsset(String category, String name) {
        String fileName = String.format("%s_%s.png", category, name);
        return loadImage(category + "/" + fileName);
    }

    // Helper method to load images safelyyyyy
    private static Image loadImage(String path) {
        String fullPath = BASE_PATH + path;
        try {
            return new ImageIcon(fullPath).getImage();
        } catch (Exception e) {
            System.err.println("Could not load image at: " + fullPath);
            return null; // Or return a bad image ??????
        }
    }
}
