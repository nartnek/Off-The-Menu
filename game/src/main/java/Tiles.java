import java.awt.image.BufferedImage;

public enum Tiles {
    GRASS(0),
    HAY(1),
    PATH(2);

    private int id;

    protected BufferedImage image;
    protected boolean collision = false;
    Tiles(int id) {
        this.id = id;
    }

    public static Tiles fromInt(int id) {
        for (Tiles tile : values()) {
            if (tile.id == id) {
                return tile;
            }
        }
        throw new IllegalArgumentException("Unknown tile id: " + id);
    }
}
