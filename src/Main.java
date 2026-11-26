import Problema1.Cotxe;
import Problema1.CotxeTest;
import Problema2.PermisConduir;
import Problema2.PermisTest;
import Problema3.CotxePermis;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String[] noArgs = {};
        int exercici = 0;
        while (true) {

            System.out.println("""
                    
                    ==========================================
                    ==============POO-Adrià-Galí==============
                    ==========================================
                    
                    Selecciona l'exercici:
                    
                    01- Cotxe
                    02- Permís
                    13- Exit
                    """);
            exercici = scanner.nextInt();
            switch (exercici){
                case 1:
                    Cotxe cotxe1 = new Cotxe("BMW Serie 1","1111Z");
                    Cotxe cotxe2 = new Cotxe("Ferrari SuperCars F80","2222F");
                    CotxeTest test = new CotxeTest(cotxe1,cotxe2);
                    break;
                case 2:
                    PermisConduir permisConduir1 = new PermisConduir("Joseph Joestar","B",13);
                    PermisConduir permisConduir2 = new PermisConduir("Diavolo","ADR",20);
                    PermisTest permisTest = new PermisTest(permisConduir1, permisConduir2);
                    break;
                case 3:
                    CotxePermis.main(noArgs);
                    break;
                case 13:
                    System.exit(0);
                    break;
            }
        }
    }
}