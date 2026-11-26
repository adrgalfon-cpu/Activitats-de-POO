package Problema3;

import Problema1.Cotxe;
import Problema2.PermisConduir;
import java.util.Scanner;

public class CotxePermis {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Cotxe cotxe = new Cotxe("Seat Panda","6666X");
        PermisConduir permisConduir = new PermisConduir("Trevor Philips","A",6);
        int selector = 0;
        while (true){
            System.out.println("""
                    ============================================
                    ====================Menú====================
                    ============================================
                    
                    1- Modificar info cotxe
                    2- Modificar info permis
                    3- Mostrar info
                    4- Sortir
                    """);
            selector = scanner.nextInt();
            switch (selector){
                case 1 -> modificarCotxe(cotxe);
                case 2 -> modificarPermis(permisConduir);
                case 3 -> mostrarInfo(cotxe, permisConduir);
                case 4 -> {return;}
            }
        }
    }
    private static void modificarCotxe(Cotxe cotxe){
        Scanner scanner = new Scanner(System.in);
        System.out.println("""
                ============================================
                ==============Qué vols modificar?===========
                ============================================
                
                1- Model
                2- Matricula
                3- Res
                """);
        int selctor = scanner.nextInt();
        switch (selctor){
            case 1:
                scanner.nextLine();
                String model = scanner.nextLine();
                cotxe.setModel(model);
                break;
            case 2:
                scanner.nextLine();
                String matricula = scanner.nextLine();
                cotxe.setMatricula(matricula);
                break;
        }
    }
    private static void modificarPermis(PermisConduir permis){
        Scanner scanner = new Scanner(System.in);
        System.out.println("""
                ============================================
                ==============Qué vols modificar?===========
                ============================================
                
                1- Nom
                2- Tipus
                3- Punts
                4- Res
                """);
        int selctor = scanner.nextInt();
        switch (selctor){
            case 1:
                scanner.nextLine();
                String nom = scanner.nextLine();
                permis.setNom(nom);
                break;
            case 2:
                scanner.nextLine();
                String tipus = scanner.nextLine();
                permis.setTipusPermis(tipus);
                break;
            case 3:
                int punts = scanner.nextInt();
                permis.setPunts(punts);
                break;
        }
    }
    private static void mostrarInfo(Cotxe cotxe, PermisConduir permis){
        System.out.println("""
                ============================================
                =================== Info ===================
                ============================================
                
                Cotxe:
                """);
        System.out.println("Model: " + cotxe.getModel());
        System.out.println("Matricula: " + cotxe.getMatricula());
        System.out.println("""
                
                Permís:
                """);
        permis.imprimirPermis();
    }
}
