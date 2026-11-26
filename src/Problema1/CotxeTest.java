package Problema1;

public class CotxeTest {
    public CotxeTest(Cotxe cotxe1, Cotxe cotxe2){
        System.out.println(cotxe1.getModel() + " " + cotxe1.getMatricula());
        System.out.println(cotxe2.getModel() + " " + cotxe2.getMatricula());
        cotxe1.setMatricula("1234A");
        cotxe2.setModel("Seat Leon");
        System.out.println(cotxe1.getModel() + " " + cotxe1.getMatricula());
        System.out.println(cotxe2.getModel() + " " + cotxe2.getMatricula());
    }
}
