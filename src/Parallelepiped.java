public class Parallelepiped {
    private double height;
    private double length;
    private double width;

    public Parallelepiped(double height, double length, double width) {
        if (height <= 0 || length <= 0 || width <= 0) {
            throw new IllegalArgumentException();
        }
        this.height = height;
        this.length = length;
        this.width = width;
    }

    public void getS(){
        double S = 2*((height * length) + (length * width) + (height * width));
        System.out.println("S: "+S);
    }
    public void getP(){
        double P = (length*width*height);
        System.out.println("P: "+P);
    }

}
