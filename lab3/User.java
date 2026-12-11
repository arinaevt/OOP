public class User {
    private final String name;
    private final int coordX;
    private final int coordY;

    public User(String name, int coordX, int coordY) {
        this.name = name;
        this.coordX = coordX;
        this.coordY = coordY;
    }

    public String getName() {
        return name;
    }

    public int getCoordX() {
        return coordX;
    }

    public int getCoordY() {
        return coordY;
    }

    public double distanceTo(int x, int y) {
        return Math.sqrt(Math.pow(coordX - x, 2) + Math.pow(coordY - y, 2));
    }
}
