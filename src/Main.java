//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
//Test class Circle
    Circle circle = new Circle();
    System.out.println(circle);

    circle = new Circle(3, "brown");
    System.out.println(circle);
    System.out.println("-----------------------------");

//Test class Cylinder
    Cylinder cylinder = new Cylinder();
    System.out.println(cylinder);

    cylinder = new Cylinder(3, 2, "red");
    System.out.println(cylinder);
}
