package Problema5;

public class Triangle {
    private int side1;
    private int side2;
    private int side3;
    public Triangle(int side1, int side2, int side3){
        this.side1 = side1;
        this.side2 = side2;
        this.side3 = side3;
    }
    public Triangle(){
        this(3,4,5);
    }
    public int perimetre(){
        return side1+side2+side3;
    }
    public double area(){
        if (side1 + side2 > side3 && side1 + side3 > side2 && side2 + side3 > side1) {
            double s = (side1 + side2 + side3) / 2.0;
            double area = Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
            return area;
        } else {
            System.out.println("error");
            return -1;
        }
    }
}
