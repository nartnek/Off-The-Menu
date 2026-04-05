package app;
public enum Spawns {
    NOTHING(0),
    PLAYER(1),
    PIGNPC(2),
    TRAP(3),
    FARMER(4);

    private int id;

    Spawns(int id) {
        this.id = id;
    }

    public static Spawns fromInt(int id) {
        for (Spawns spawn: values()) {
            if (spawn.id == id) {
                return spawn;
            }
        }
        throw new IllegalArgumentException("Unknown spawn id: " + id);
    }}
