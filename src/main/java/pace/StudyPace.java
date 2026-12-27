package pace;

public final class StudyPace {
    static String plan(int pages, int days) {
        if (pages < 0 || days <= 0) {
            throw new IllegalArgumentException("Expected pages >= 0 and days > 0");
        }
        int base = pages / days;
        int extra = pages % days;
        if (extra == 0) {
            return days + " x " + base;
        }
        return extra + " x " + (base + 1) + " + " + (days - extra) + " x " + base;
    }

    public static void main(String[] args) {
        try {
            if (args.length != 2) {
                throw new IllegalArgumentException("Usage: java -jar study-pace.jar pages days");
            }
            System.out.println(plan(Integer.parseInt(args[0]), Integer.parseInt(args[1])));
        } catch (IllegalArgumentException ex) {
            System.err.println(ex.getMessage());
            System.exit(2);
        }
    }
}
