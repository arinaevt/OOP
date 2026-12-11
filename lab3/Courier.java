public class Courier extends Worker {
    private int coordX;
    private int coordY;
    private boolean returning;

    public Courier(String name, int coordX, int coordY) {
        super(name);
        this.coordX = coordX;
        this.coordY = coordY;
        this.returning = false;
    }

    @Override
    public String getRole() {
        return "Курьер";
    }

    public int getCoordX() {
        return coordX;
    }

    public int getCoordY() {
        return coordY;
    }

    public boolean isReturning() {
        return returning;
    }

    public void setReturning(boolean returning) {
        this.returning = returning;
    }

    public int getDeliveryTime(int userX, int userY) {
        double dist = Math.sqrt(Math.pow(coordX - userX, 2) + Math.pow(coordY - userY, 2));
        return (int) (dist * 30) + 60 + 60;
    }

    public int getReturnTime(int userX, int userY) {
        double dist = Math.sqrt(Math.pow(coordX - userX, 2) + Math.pow(coordY - userY, 2));
        return (int) (dist * 30);
    }

    public boolean shouldAppear() {
        return Math.random() > 0.1;
    }
}
