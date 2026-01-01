import java.awt.Color;

public enum Title {
    FLOOR(new Color(30, 30, 30), '.'),
    WALL(new Color(100, 100, 100), '#');

    private final Color color;
    private final char glyph;

    Title(Color color, char glyph) {
        this.color = color;
        this.glyph = glyph;
    }

    public Color color() { return color; }
    public char glyph() { return glyph; }

    public boolean isDiggable() { return this == WALL; }

    public boolean isGround() {
        return this != WALL && this != BOUNDS;
    }
}
