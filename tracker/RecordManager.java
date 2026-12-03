package tracker;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Manages FoodRecord objects using an ArrayList according to the UML design.
 */
public class RecordManager {
    private final ArrayList<FoodRecord> records;
    private static final String DEFAULT_FILE_PATH = "food_records.csv";
    private int counter;

    public RecordManager() {
        this.records = new ArrayList<>();
        this.counter = 1;
    }

    public String generateNextId() {
        return "TRK-" + (100 + (counter++));
    }

    public void addRecord(FoodRecord r) {
        if (r != null) {
            records.add(r);
        }
    }

    public List<FoodRecord> displayRecords() {
        return new ArrayList<>(records);
    }

    public FoodRecord searchRecord(String id) {
        if (id == null) {
            return null;
        }
        for (FoodRecord r : records) {
            if (id.equalsIgnoreCase(r.getId())) {
                return r;
            }
        }
        return null;
    }

    public boolean deleteRecord(String id) {
        FoodRecord target = searchRecord(id);
        if (target != null) {
            return records.remove(target);
        }
        return false;
    }

    public boolean removeRecordAt(int index) {
        if (index >= 0 && index < records.size()) {
            records.remove(index);
            return true;
        }
        return false;
    }

    public double calculateTotals() {
        double total = 0.0;
        for (FoodRecord r : records) {
            total += r.getAmount();
        }
        return total;
    }

    public double getTotalAmountByType(String impactType) {
        double sum = 0.0;
        for (FoodRecord r : records) {
            if (impactType != null && impactType.equalsIgnoreCase(r.getStatusImpact())) {
                sum += r.getAmount();
            }
        }
        return sum;
    }

    public void saveToFile() {
        saveToFile(DEFAULT_FILE_PATH);
    }

    public void saveToFile(String filePath) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (FoodRecord r : records) {
                String safeDesc = r.getFoodDescription().replace(",", " ");
                String safeStatus = r.getStatusImpact().replace(",", " ");
                writer.write(String.join(",",
                        r.getId(),
                        safeDesc,
                        safeStatus,
                        String.valueOf(r.getAmount()),
                        r.getDateLogged()));
                writer.newLine();
            }
        } catch (IOException ex) {
            System.err.println("Error saving records: " + ex.getMessage());
        }
    }

    public void loadFromFile() {
        loadFromFile(DEFAULT_FILE_PATH);
    }

    public void loadFromFile(String filePath) {
        File file = new File(filePath);
        if (!file.exists()) {
            return;
        }

        records.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 5) {
                    String id = parts[0].trim();
                    String desc = parts[1].trim();
                    String status = parts[2].trim();
                    double amt = Double.parseDouble(parts[3].trim());
                    String date = parts[4].trim();
                    records.add(new FoodRecord(id, desc, status, amt, date));
                }
            }
        } catch (IOException | NumberFormatException ex) {
            System.err.println("Error loading records: " + ex.getMessage());
        }
    }

    public String buildImpactReport() {
        double totalWasted = getTotalAmountByType("Wasted Food");
        double totalSaved = getTotalAmountByType("Saved / Reused Food");

        return "=== SUSTAINABILITY IMPACT REPORT ===\n"
                + "Total Tracked Entries: " + records.size() + "\n"
                + String.format("Total Quantity (All): %.2f kg\n", calculateTotals())
                + String.format("Total Wasted Food: %.2f kg\n", totalWasted)
                + String.format("Total Saved / Reused Food: %.2f kg\n", totalSaved)
                + "Aligned with UN SDG 12 Goals.";
    }
}