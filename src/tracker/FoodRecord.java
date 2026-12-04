package tracker;

/**
 * Instantiable class representing a food waste or saving log entry.
 */
public class FoodRecord {
    private String id;
    private String foodDescription;
    private String statusImpact; // "Wasted Food" or "Saved / Reused Food"
    private double amount;
    private String dateLogged;

    public FoodRecord() {
        this.id = "";
        this.foodDescription = "";
        this.statusImpact = "Wasted Food";
        this.amount = 0.0;
        this.dateLogged = "";
    }

    public FoodRecord(String id, String foodDescription, String statusImpact, double amount, String dateLogged) {
        this.id = id;
        this.foodDescription = foodDescription;
        this.statusImpact = statusImpact;
        this.amount = amount;
        this.dateLogged = dateLogged;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFoodDescription() {
        return foodDescription;
    }

    public void setFoodDescription(String foodDescription) {
        this.foodDescription = foodDescription;
    }

    public String getStatusImpact() {
        return statusImpact;
    }

    public void setStatusImpact(String statusImpact) {
        this.statusImpact = statusImpact;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getDateLogged() {
        return dateLogged;
    }

    public void setDateLogged(String dateLogged) {
        this.dateLogged = dateLogged;
    }
}