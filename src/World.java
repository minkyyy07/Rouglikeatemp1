public class World {
    private final Title[][] tiles;
    private final int width;
    private final int height;

    public World(Title[][] titles) {
        this.tiles = titles;
        this.width = titles.length;
        this.height = titles[0].length;
    }

    public int width() { return width; }
    public int height() { return height; }

    public Title tile(int x, int y) {
        if (x < 0 || x >= width || y < 0 || y >= height) {
            return Title.BOUNDS;
        }
        return tiles[x][y];
    }
}
