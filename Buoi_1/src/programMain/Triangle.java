package programMain;

public class Triangle extends Shape { 
    private float base;
    private float height;

    public Triangle(String n) {
        super(n);
    }

    public Triangle(String n, float b, float h) { 
        super(n); 
        this.base = b;
        this.height = h;
    }

    public float getBase() { return base; }
    public float getHeight() { return height; }
    public void setBase(float b) { this.base = b; }
    public void setHeight(float h) { this.height = h; }

    @Override
    public float getArea() {
        return (float) 0.5 * base * height;
    }
}