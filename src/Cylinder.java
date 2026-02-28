public class Cylinder {
    private double radius;
    private double height;

    public Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    void getS() {
        double S =  2*Math.PI * radius*( height + radius);
        System.out.println("S: "+S);
    }

    void getP() {
        double P = (Math.PI * radius*radius*height);
        System.out.println("P: "+P);
    }
}
