package Problema9;
import Problema8.Player;

import java.util.Scanner;
import java.util.concurrent.TimeUnit;

public class Game {
    private static Player[] players = new Player[10];
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        TimeUnit time = TimeUnit.SECONDS;
        int select = 0;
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
            select = scanner.nextInt();
            switch (select){
                case 1:
                    String nom = scanner.next();
                    int x = scanner.nextInt();
                    int y = scanner.nextInt();
                    addPlayer(nom,x,y);
                    break;
                case 2:
                    delPlayer(scanner.next());
                    break;
                case 3:
                    resetPartida();
                    break;
                case 4:
                    mostrarJugadors();
                    time.sleep(1);
                    break;
            }
        }
    }

    public static void addPlayer(String nom, int x, int y){
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < players.length; i++) {
            if(players[i]==null){
                players[i] = new Player(nom,x,y);
                break;
            }else{
                if(i==9){
                    System.out.println("Maxim de jugadors, s'ha d'elimina un per afegir un altre");
                    break;
                }
                continue;
            }
        }
    }
    public static void delPlayer(String nom){
        for (int i = 0; i < players.length; i++) {
            if (players[i] != null && players[i].getName().equals(nom)){
                players[i] = null;
            }
        }
    }
    public static void resetPartida(){
        for(Player p : players){
            p = null;
        }
    }
    public static void mostrarJugadors(){
        for(Player p : players){
            if(p == null){
                continue;
            }else{
                System.out.println(p.toString());
            }
        }
    }
}