import java.util.Calendar;

public class Person {
    String ID;
    String FirstName;
    String LastName;
    String Title;
    int YOB;

    public Person(String ID, String FirstName, String LastName, String Title, int YOB) {
        this.ID = ID;
        this.FirstName = FirstName;
        this.LastName = LastName;
        this.Title = Title;
        setYOB(YOB);
    }

    public Person(String ID, String FirstName, String LastName) {
        this(ID, FirstName, LastName, "", 2000);
    }

    public Person() {
        this("000000", "", "", "", 2000);
    }

    public String getID() { return ID; }
    public String getFirstName() { return FirstName; }
    public String getLastName() { return LastName; }
    public String getTitle() { return Title; }
    public int getYOB() { return YOB; }

    public void setFirstName(String v) { this.FirstName = v; }
    public void setLastName(String v) { this.LastName = v; }
    public void setTitle(String v) { this.Title = v; }
    public void setYOB(int v) { if (v < 1940 || v > 2010) throw new IllegalArgumentException("YOB out of range 1940..2010"); this.YOB = v; }

    public String fullName() { return FirstName + " " + LastName; }
    public String formalName() { return Title + " " + fullName(); }
    public String getAge() { int year = Calendar.getInstance().get(Calendar.YEAR); return String.valueOf(year - YOB); }
    public String getAge(int year) { if (year < YOB) throw new IllegalArgumentException("year cannot be before YOB"); return String.valueOf(year - YOB); }
    public String toCSV() { return ID + ", " + FirstName + ", " + LastName + ", " + Title + ", " + YOB; }
    public String toJSON() { return "{\"ID\":\"" + esc(ID) + "\",\"firstName\":\"" + esc(FirstName) + "\",\"lastName\":\"" + esc(LastName) + "\",\"title\":\"" + esc(Title) + "\",\"YOB\":" + YOB + "}"; }
    public String toXML() { return "<Person><ID>" + escXml(ID) + "</ID><firstName>" + escXml(FirstName) + "</firstName><lastName>" + escXml(LastName) + "</lastName><title>" + escXml(Title) + "</title><YOB>" + YOB + "</YOB></Person>"; }
    public String toString() { return "Person{ID='" + ID + "', FirstName='" + FirstName + "', LastName='" + LastName + "', Title='" + Title + "', YOB=" + YOB + "}"; }
    public boolean equals(Object o) { if (this == o) return true; if (!(o instanceof Person)) return false; Person p = (Person) o; return YOB == p.YOB && eq(ID,p.ID) && eq(FirstName,p.FirstName) && eq(LastName,p.LastName) && eq(Title,p.Title); }
    private static boolean eq(String a, String b) { return a == null ? b == null : a.equals(b); }
    private static String esc(String s) { return s == null ? "" : s.replace("\"","\\\""); }
    private static String escXml(String s) { if (s == null) return ""; return s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;").replace("\"","&quot;").replace("'","&apos;"); }
}
