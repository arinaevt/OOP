public class Picker extends Worker {
    private static final int PICK_TIME_SEC = 45;

    public Picker(String name) {
        super(name);
    }

    @Override
    public String getRole() {
        return "Сборщик";
    }

    public int getPickTime(int itemCount) {
        return itemCount * PICK_TIME_SEC;
    }
}
