package in.keshav.util;

public class Calculator {
    public static void main(String[] args) {
        Circle cir =new Circle(5.5);
        Rectangle rec =new Rectangle(7,3);
        double circArea = Math.PI*Math.pow(cir.radius, 2);
        int  recArea = rec.radius*rec.breadth;
        System.out.printf("area of circle is :%f , area of rectangle: %d",
                circArea,recArea);
    }
}
