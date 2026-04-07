import java.io.Serializable;

public class Product implements Serializable {
    public static final int NAME_LEN = 35;
    public static final int DESC_LEN = 75;
    public static final int ID_LEN = 6;
    public static final int RECORD_SIZE = (NAME_LEN + DESC_LEN + ID_LEN) * 2 + 8;

    private String name;
    private String description;
    private String ID;
    private double cost;

    public Product(String name, String description, String ID, double cost) {
        this.name = name;
        this.description = description;
        this.ID = ID;
        this.cost = cost;
    }

    public String getName()        { return name.trim(); }
    public String getDescription() { return description.trim(); }
    public String getID()          { return ID.trim(); }
    public double getCost()        { return cost; }

    public static String padString(String s, int length) {
        if (s.length() > length) s = s.substring(0, length);
        return String.format("%-" + length + "s", s);
    }

    public String getPaddedName()        { return padString(name, NAME_LEN); }
    public String getPaddedDescription() { return padString(description, DESC_LEN); }
    public String getPaddedID()          { return padString(ID, ID_LEN); }
}
