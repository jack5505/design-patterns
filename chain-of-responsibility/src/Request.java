public class Request {
    private String description;
    private int amount;
    private Level level;
    private Boolean isResolved = false;

    public Request(String description, int amount) {
        this.description = description;
        this.amount = amount;
    }

    public Request(String description, int amount, Level level) {
        this.description = description;
        this.amount = amount;
        this.level = level;
    }
    public Level getLevel() {
        return level;
    }
    public Boolean getResolved() {
        return isResolved;
    }
    public void setResolved(Boolean resolved) {
        isResolved = resolved;
    }

    public String getDescription() {
        return description;
    }

    public int getAmount() {
        return amount;
    }
    enum Level {
        LOW,
        MEDIUM,
        HIGH
    }
}
