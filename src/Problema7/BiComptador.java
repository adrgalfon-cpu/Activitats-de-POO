package Problema7;

import Problema6.Comptador;

public class BiComptador {
    private Comptador c1;
    private Comptador c2;
    public BiComptador(Comptador c1, Comptador c2){
        this.c1 = c1;
        this.c2 = c2;
    }
    public void augmentarBiComptador(){
        if(c1.getNumComptador()==9){
            c2.incrementarNumComptador();
        }
        c1.incrementarNumComptador();
    }
    public int getBiComptador(){
        return (c2.getNumComptador()*10)+(c1.getNumComptador());
    }
    public int getComptador2(){
        return c2.getNumComptador();
    }
    public int getComptador1(){
        return c1.getNumComptador();
    }
}
