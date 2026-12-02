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
        this.c2.incrementarNumComptador();
    }
}
