public class Sphere extends Shape {

    private double radius;

    public Sphere(double radius) {
        this.radius = radius;
    }

    @Override
    public String toString() {
        return "Surface Area: " + surface_area() + "\nVolume: " + volume();
    }
}
