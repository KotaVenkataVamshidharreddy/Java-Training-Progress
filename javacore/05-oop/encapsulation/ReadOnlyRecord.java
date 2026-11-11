public class ReadOnlyRecord {
    private final String recordId;
    private final String description;

    public ReadOnlyRecord(String recordId, String description) {
        this.recordId = recordId;
        this.description = description;
    }

    public String getRecordId() {
        return recordId;
    }

    public String getDescription() {
        return description;
    }

    public static void main(String[] args) {
        ReadOnlyRecord record = new ReadOnlyRecord("R-12", "Completed course");
        System.out.println(record.getRecordId() + ": " + record.getDescription());
    }
}
