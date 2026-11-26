package Problema2;

public class PermisConduir {
    private String nom;
    private String tipusPermis;
    private int punts;
    public PermisConduir(String nom, String tipusPermis, int punts){
        this.nom = nom;
        this.tipusPermis = tipusPermis;
        this.punts = punts;
    }
    public void setNom (String nouNom){
        nom = nouNom;
    }
    public void setTipusPermis(String nouTipusPermis){
        tipusPermis = nouTipusPermis;
    }
    public void setPunts(int nouPunts){
        punts = nouPunts;
    }

    public String getNom() {
        return nom;
    }

    public String getTipusPermis() {
        return tipusPermis;
    }

    public int getPunts() {
        return punts;
    }

    public void imprimirPermis(){
        System.out.println("Titular: "+nom);
        System.out.println("Tipus: "+tipusPermis);
        System.out.println("Punts: "+punts);
        System.out.println();
    }
    public void restarPunts(int resta){
        punts-=resta;
    }
}
