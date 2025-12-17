public enum RoomTypes {
    STANDARD("Standard"),
    JUNIOR("Junior"),
    MASTER("Master");

    private final String displayName;
    
    RoomTypes(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
