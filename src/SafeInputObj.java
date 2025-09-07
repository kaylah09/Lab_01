import java.util.Scanner;

public class SafeInputObj {
    Scanner pipe;

    public SafeInputObj() { this.pipe = new Scanner(System.in); }
    public SafeInputObj(Scanner scanner) { this.pipe = scanner; }

    public String getNonZeroLenString(String prompt) {
        String ret;
        do { System.out.print(prompt + ": "); ret = pipe.nextLine().trim(); } while (ret.length() == 0);
        return ret;
    }

    public int getInt(String prompt) {
        int ret = 0; boolean ok = false;
        do { System.out.print(prompt + ": "); if (pipe.hasNextInt()) { ret = pipe.nextInt(); pipe.nextLine(); ok = true; } else { pipe.nextLine(); } } while (!ok);
        return ret;
    }

    public int getRangedInt(String prompt, int low, int high) {
        int ret;
        do { ret = getInt(prompt + " [" + low + "-" + high + "]"); } while (ret < low || ret > high);
        return ret;
    }

    public double getDouble(String prompt) {
        double ret = 0; boolean ok = false;
        do { System.out.print(prompt + ": "); if (pipe.hasNextDouble()) { ret = pipe.nextDouble(); pipe.nextLine(); ok = true; } else { pipe.nextLine(); } } while (!ok);
        return ret;
    }

    public double getRangedDouble(String prompt, double low, double high) {
        double ret;
        do { ret = getDouble(prompt + " [" + low + "-" + high + "]"); } while (ret < low || ret > high);
        return ret;
    }

    public String getRegExString(String prompt, String regExPattern) {
        String ret;
        do { System.out.print(prompt + ": "); ret = pipe.nextLine().trim(); } while (!ret.matches(regExPattern));
        return ret;
    }

    public boolean getYNConfirm(String prompt) {
        String r;
        do { System.out.print(prompt + " [Y/N]: "); r = pipe.nextLine().trim().toUpperCase(); } while (!(r.equals("Y") || r.equals("N")));
        return r.equals("Y");
    }
}
