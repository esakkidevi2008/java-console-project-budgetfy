public enum Category {
    HOUSING("RENT/REPAIR"),
    EMI("MONTHLY"),
    RECHARGE_BILLS("MONTHLY"),
    GROCERIES("MONTHLY"),
    TRANSPORT("MONTHLY"),
    HEALTH("MEDICINE"),
    LIFESTYLE("SELF");

    private final String bucket;

    Category(String bucket) {
        this.bucket = bucket;
    }

    public String getBucket() {
        return bucket;
    }
}
