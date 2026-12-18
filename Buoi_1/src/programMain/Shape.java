package programMain;

public abstract class Shape { 
    private String name; 
    
    public Shape(String n) { 
        this.name = n; 
    }
    
    public String getName() { return name; }
    public void setName(String n) { this.name = n; }
    
    public abstract float getArea();
}