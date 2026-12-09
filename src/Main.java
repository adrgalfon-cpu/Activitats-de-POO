import Problema1.Cotxe;
import Problema1.CotxeTest;
import Problema2.PermisConduir;
import Problema2.PermisTest;
import Problema3.CotxePermis;
import Problema5.Triangle;
import Problema6.Comptador;
import Problema7.BiComptador;
import Problema9.Game;

import java.sql.Time;
import java.util.concurrent.*;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) throws InterruptedException {
        TimeUnit time = TimeUnit.SECONDS;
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
                    03- Permís Cotxe
                    04- Preguntes
                    05- Triangle
                    06- Comptador 0-9
                    07- Comptador Doble 0-9 0-9 
                    08- És part de 09
                    09- Game, Player i Position
                    10- 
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
                case 4:
                    System.out.println("""
                            • Quants objectes Alumne es creen al programa?
                              
                                Es creen 5
                                
                            • Les assignacions entre variables del tipus Alumne 
                              (com per exemple alumne3 = alumne1) fan una còpia de l'objecte?
                                
                                No, només agafen la referencia del lloc en memoria
                                
                            • Les assignacions entre variables del tipus Alumne (com per exemple alumne3 = alumne1)
                              fan que les dues variables apuntin al mateix objecte 
                              (és a dir podem accedir al mateix objecte amb els dos noms: alumne1 i alumne3)?
                              
                                Si
                            """);
                    break;
                case 5:
                    System.out.println("""
                            Triangle de costat 1: 6
                            Triangle de costat 2: 8
                            Triangle de costat 3: 5
                            
                            
                            """);
                    Triangle triangle = new Triangle(6,8,5);
                    System.out.println("El perimetre: " + triangle.perimetre());
                    System.out.println("L'Area: " + triangle.area());
                    break;
                case 6:
                    Comptador comptador = new Comptador();
                    System.out.println(comptador.getNumComptador());
                    comptador.setNumComptador((byte)9);
                    System.out.println(comptador.getNumComptador());
                    comptador.incrementarNumComptador();
                    System.out.println(comptador.getNumComptador());
                    break;
                case 7:
                    Comptador comptador1 = new Comptador();
                    Comptador comptador2 = new Comptador();
                    BiComptador comptadorDoble = new BiComptador(comptador1,comptador2);
                    System.out.println("Incrementem 12 vegades");
                    for (int i = 0; i < 12; i++) {
                        comptadorDoble.augmentarBiComptador();
                    }
                    System.out.println("Numero Segon: " + comptadorDoble.getComptador2());
                    System.out.println("Numero Primer: " + comptadorDoble.getComptador1());
                    System.out.println(comptadorDoble.getBiComptador());
                    time.sleep(2);
                    break;
                case 8:
                case 9:
                    Game.main(noArgs);
                    break;
                case 10:
                    break;
                case 11:
                    break;
                case 12:
                    break;
                case 13:
                    System.exit(0);
                    break;
            }
        }
    }
}