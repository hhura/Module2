package IslandSource;
public class Island {
    private static volatile Island instance;
    private static int x;
    private static int y;
    private static Cordinate[][] cordinates;

    private Island() {
    }

    public Cordinate getCordinate(int x, int y) {
        return cordinates[x][y];
    }

    public static synchronized Island getInstance() {
        if (instance == null) {
            synchronized (Island.class) {
                if (instance == null) {
                    instance = new Island();
                }
            }
        }
        return instance;
    }

    public synchronized void initIsland() {
        x = 10;
        y = 10;
        cordinates = new Cordinate[x][y];
        for (int i = 0; i < x; i++) {
            for (int j = 0; j < y; j++) {
                cordinates[i][j] = new Cordinate();
            }
        }
    }

    @Override
    public String toString() {
        return "Island{}";
    }

    public void printIsland() {
        for (int i = 0; i < cordinates.length; i++) {
            System.out.println();
            for (int j = 0; j < cordinates[i].length; j++) {
                cordinates[i][j].printInfo();
            }
        }
    }
}
