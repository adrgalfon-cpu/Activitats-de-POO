package Problema8;

public class Position {

    private int x;
    private int y;

    public Position(){
        x = 0;
        y = 0;
    }

    public Position(int x, int y){
        this.x = x;
        this.y = y;
    }

    public void setXY(int x, int y){
        this.x = x;
        this.y = y;
    }

    public int getX(){
        return x;
    }

    public void setX(int x){
        this.x = x;
    }

    public void incX(){
        x ++;
    }

    public void decX(){
        x--;
    }

    public int getY(){
        return y;
    }

    public void setY(int y){
        this.y = y;
    }

    public void incY(){
        y++;
    }

    public void decY(){
        y--;
    }

}
