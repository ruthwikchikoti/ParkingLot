package models;

public class Gate {
    private int id;
    private String location;
    private boolean isEntry;
    private boolean isExit;
    
    public Gate(int id, String location, boolean isEntry, boolean isExit) {
        this.id = id;
        this.location = location;
        this.isEntry = isEntry;
        this.isExit = isExit;
    }
    
    public int getId() {
        return id;
    }
    
    public String getLocation() {
        return location;
    }
    
    public boolean isEntry() {
        return isEntry;
    }
    
    public boolean isExit() {
        return isExit;
    }
}