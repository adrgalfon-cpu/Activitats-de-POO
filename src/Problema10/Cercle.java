package Problema10;

public class Cercle {
    private double radi;
    private double perimetre;
    private double area;
    public Cercle( int radi ){
        this.radi = radi;
        perimetre = 2 * Math.PI * radi;
        area = Math.PI * Math.pow( radi, 2 );
    }

    public void setRadi( double radi ) {
        this.radi = radi;
        perimetre = 2 * Math.PI * radi;
        area = Math.PI * Math.pow( radi, 2 );
    }
    public void setArea( double area ){
        this.area = area;
        radi = Math.sqrt( area / Math.PI );
        perimetre = 2 * Math.PI * radi;
    }

    public void setPerimetre(double perimetre) {
        this.perimetre = perimetre;
        radi = perimetre / (2*Math.PI);
        area = Math.PI * Math.pow( radi, 2 );
    }


}