package Problema9;
import Problema8.Player;
import Problema8.Position;

import java.util.Scanner;
public class Game {
    private static Player[] players = new Player[10];
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int position = 0;
        while (true){
            System.out.println("""
                    ===========================
                    =========Menú Game=========
                    ===========================
                    
                    01-Afegir Jugador
                    02-Eliminar Jugador
                    03-Resetejar Partida
                    04-Mostrar tots els Jugadors
                    """);
            position = scanner.nextInt();
            switch (position){
                case 1:

            }
        }
    }
    public static void addPlayer(String nom, int x, int y){
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < players.length; i++) {
            if(players[i]==null){
                if(i==9){
                    System.out.println("Error, Maxim de jugadors. Elimina un per afegir-ne més");
                    break;
                }
                continue;
            }else{
                System.out.println("Proporciona el nom del jugador i La posició inicial X i Y");
                players[i] = new Player(scanner.nextLine(),scanner.nextInt(), scanner.nextInt());
                break;
            }
        }
    }
    public static void delPlayer(int num){
        
    }
}
