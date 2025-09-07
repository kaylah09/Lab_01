public class Product {
    String ID;
    String Name;
    String Description;
    double Cost;

    public Product(String ID, String Name, String Description, double Cost) {
        this.ID = ID;
        this.Name = Name;
        this.Description = Description;
        setCost(Cost);
    }

    public Product(String ID, String Name) {
        this(ID, Name, "", 0.0);
    }

    public Product() {
        this("000000", "", "", 0.0);
    }

    public String getID() { return ID; }
    public String getName() { return Name; }
    public String getDescription() { return Description; }
    public double getCost() { return Cost; }

    public void setName(String v) { this.Name = v; }
    public void setDescription(String v) { this.Description = v; }
    public void setCost(double v) { if (v < 0) throw new IllegalArgumentException("cost cannot be negative"); this.Cost = v; }

    public String toCSV() { return ID + ", " + Name + ", " + Description + ", " + String.format("%.2f", Cost); }
    public String toJSON() { return "{\"ID\":\"" + esc(ID) + "\",\"name\":\"" + esc(Name) + "\",\"description\":\"" + esc(Description) + "\",\"cost\":" + String.format("%.2f", Cost) + "}"; }
    public String toXML() { return "<Product><ID>" + escXml(ID) + "</ID><name>" + escXml(Name) + "</name><description>" + escXml(Description) + "</description><cost>" + String.format("%.2f", Cost) + "</cost></Product>"; }
    public String formattedCost() { return String.format("%.2f", Cost); }
    public String nameAndPrice() { return Name + " $" + formattedCost(); }
    public String toString() { return "Product{ID='" + ID + "', Name='" + Name + "', Description='" + Description + "', Cost=" + String.format("%.2f", Cost) + "}"; }
    public boolean equals(Object o) { if (this == o) return true; if (!(o instanceof Product)) return false; Product p = (Product) o; return Double.compare(p.Cost, Cost) == 0 && eq(ID,p.ID) && eq(Name,p.Name) && eq(Description,p.Description); }
    private static boolean eq(String a, String b) { return a == null ? b == null : a.equals(b); }
    private static String esc(String s) { return s == null ? "" : s.replace("\"","\\\""); }
    private static String escXml(String s) { if (s == null) return ""; return s.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;").replace("\"","&quot;").replace("'","&apos;"); }
}
