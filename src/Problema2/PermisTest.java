package Problema2;

public class PermisTest {
    public PermisTest(PermisConduir permis1, PermisConduir permis2){
        permis1.imprimirPermis();
        permis2.imprimirPermis();
        permis1.setTipusPermis("C");
        System.out.println(permis1.getTipusPermis());
        permis2.setNom("Doppio");
        System.out.println(permis2.getNom());
        permis1.setPunts(20);
        System.out.println(permis1.getPunts());
        permis1.restarPunts(12);
        System.out.println();
        permis1.imprimirPermis();
        System.out.println();
        permis2.imprimirPermis();
    }
}
