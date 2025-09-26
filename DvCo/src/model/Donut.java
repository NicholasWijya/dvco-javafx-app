package model;

public class Donut {
    private String DonutID;
    private String DonutName;
    private String DonutDescription;
    private int DonutPrice;

    public Donut(String donutID, String donutName, String donutDescription, int donutPrice) {
        this.DonutID = donutID;
        this.DonutName = donutName;
        this.DonutDescription = donutDescription;
        this.DonutPrice = donutPrice;
    }

    public String getDonutID() {
        return DonutID;
    }

    public String getDonutName() {
        return DonutName;
    }

    public String getDonutDescription() {
        return DonutDescription;
    }

    public int getDonutPrice() {
        return DonutPrice;
    }
}
