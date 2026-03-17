import java.awt.image.BufferedImage;

public enum Tiles {
    ENVIRONMENT_001(0, "tile_environment_001.png", false),
    ENVIRONMENT_002(1, "tile_environment_002.png", false),
    ENVIRONMENT_003(2, "tile_environment_003.png", false),
    ENVIRONMENT_004(3, "tile_environment_004.png", false),
    ENVIRONMENT_005(4, "tile_environment_005.png", false),
    ENVIRONMENT_006(5, "tile_environment_006.png", false),
    ENVIRONMENT_007(6, "tile_environment_007.png", false),
    ENVIRONMENT_008(7, "tile_environment_008.png", false),
    ENVIRONMENT_009(8, "tile_environment_009.png", false),
    ENVIRONMENT_010(9, "tile_environment_010.png", false),
    ENVIRONMENT_011(10, "tile_environment_011.png", false),
    ENVIRONMENT_012(11, "tile_environment_012.png", false),
    ENVIRONMENT_013(12, "tile_environment_013.png", false),
    ENVIRONMENT_014(13, "tile_environment_014.png", false),
    ENVIRONMENT_015(14, "tile_environment_015.png", false),
    ENVIRONMENT_016(15, "tile_environment_016.png", false),
    ENVIRONMENT_017(16, "tile_environment_017.png", false),
    ENVIRONMENT_018(17, "tile_environment_018.png", false),
    ENVIRONMENT_019(18, "tile_environment_019.png", false),
    ENVIRONMENT_020(19, "tile_environment_020.png", false),
    ENVIRONMENT_021(20, "tile_environment_021.png", false),
    ENVIRONMENT_022(21, "tile_environment_022.png", false),

    FENCE_000(22, "tile_fence_000.png", true),
    FENCE_001(23, "tile_fence_001.png", true),
    FENCE_002(24, "tile_fence_002.png", true),
    FENCE_003(25, "tile_fence_003.png", true),
    FENCE_004(26, "tile_fence_004.png", true),
    FENCE_005(27, "tile_fence_005.png", true),
    FENCE_006(28, "tile_fence_006.png", true),
    FENCE_007(29, "tile_fence_007.png", true),
    FENCE_008(30, "tile_fence_008.png", true),
    FENCE_009(31, "tile_fence_009.png", true),
    FENCE_010(32, "tile_fence_010.png", true),
    FENCE_011(33, "tile_fence_011.png", true),
    FENCE_012(34, "tile_fence_012.png", true),
    FENCE_013(35, "tile_fence_013.png", true),
    FENCE_014(36, "tile_fence_014.png", true),
    FENCE_015(37, "tile_fence_015.png", true),

    HAY(38, "tile_hay.png", true),
    PLANT_000(39, "tile_plant_000.png", true),
    PLANT_001(40, "tile_plant_001.png", true),
    PLANT_002(41, "tile_plant_002.png", true),

    TRAP_ELECTRIC_FENCE(42, "trap_electric_fence.png", false),

    BARNHOUSE_CLOSED(43, "structure_barnhouse_closed.png", true),
    BARNHOUSE_OPEN(44, "structure_barnhouse_open.png", true),
    HOUSE(45, "structure_house.png", true);

    private final int id;
    private final String imageName;
    public boolean collision;

    public BufferedImage image;

    Tiles(int id, String imageName, boolean collision) {
        this.id = id;
        this.imageName = imageName;
        this.collision = collision;
    }

    public int getId() {
        return id;
    }

    public String getImageName() {
        return imageName;
    }

    public boolean hasCollision() {
        return collision;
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