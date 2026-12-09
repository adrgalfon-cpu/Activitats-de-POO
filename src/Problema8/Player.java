package Problema8;
import Problema8.Position;
public class Player {
    private String name;
    private Position position = new Position();
    public Player(String name,int x, int y){
        this.name = name;
        position.setXY(x,y);
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public void moveRight(){
        position.incX();
    }
    public void moveLeft(){
        position.decX();
    }
    public void jump(){
        position.decY();
    }
    public void fall(){
        position.incY();
    }
    @Override
    public String toString(){
        String output = "Player Name: " + getName() +
                        "\nPlayer Position: X = " + position.getX() +" Y= "+ position.getY();
        return output;
    }


}