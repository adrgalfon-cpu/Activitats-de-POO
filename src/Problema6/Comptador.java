package Problema6;

public class Comptador {
    private byte valor;
    public Comptador(){
        this.valor = 0;
    }
    public void setNumComptador(byte valor){
        this.valor = (valor<10&&valor>-1) ? valor : 0;
    }
    public void incrementarNumComptador(){
        setNumComptador((byte)(getNumComptador()+1));
    }
    public byte getNumComptador(){
        return this.valor;
    }
}

