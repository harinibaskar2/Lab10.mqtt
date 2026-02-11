public class Blackboard {
    private static Blackboard instance;

    private int redX = 0, redY = 0;
    private int blueX = 0, blueY = 0;

    private Blackboard() {}

    public static Blackboard getInstance() {
        if (instance == null)
            instance = new Blackboard();
        return instance;
    }

    public void setRed(int x, int y) {
        redX = x;
        redY = y;
        System.out.println("Blackboard red: (" + redX + "," + redY + ")");
    }

    public void setBlue(int x, int y) {
        blueX = x;
        blueY = y;
        System.out.println("Blackboard blue: (" + blueX + "," + blueY + ")");
    }

    public int getRedX() { return redX; }
    public int getRedY () { return redY; }
    public int getBlueX() { return blueX; }
    public int getBlueY() { return blueY; }


}
