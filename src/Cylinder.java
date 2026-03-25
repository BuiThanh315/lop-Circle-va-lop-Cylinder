public class Cylinder extends Circle{
    private double height;

    Cylinder(){
        this.height = 1.0;
    }

    Cylinder(double height, double radius, String color){
        super(radius, color);
        this.height = height;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getVolume(){
        return this.height * Math.PI * Math.pow(getRadius(), 2);
    }

    public double getArea(){
        return 2 * Math.PI * getRadius() * (this.height + getRadius());
    }

    @Override
    public String toString(){
        return "A cylinder with height = " + getHeight() + " bottom is "+ super.toString() + ", have area = " + getArea() + " and volume = " + getVolume();
    }
}
