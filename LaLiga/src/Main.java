//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.*;

public class Main {
    public static Scanner scanner = new Scanner (System.in);

    public static void main(String[] args) {
        System.out.println("----Primero creamos una LIGA----");
        System.out.println("¿Que nombre le quieres poner?");
        String nombreLiga = Main.scanner.nextLine();

        Liga liga = new Liga(nombreLiga);



    }

    public static int menuLiga(){
        System.out.println("MENU DE LA LIGA");
        System.out.println("1- Insertar Equipo");
        System.out.println("2- Insertar Jugador");
        System.out.println("3- Ver equipos de la liga");
        System.out.println("4- Ver jugadores de un equipo");
        System.out.println("5- Vender jugador");
        System.out.println("6- Salir" + "\n");
        System.out.print("¿Que quieres hacer? (1 - 6): ");

        return Main.scanner.nextInt();
    }

    public static void insertarEquipo(){
        System.out.println("\n" + "Inserta el nombre del equipo: ");
        String nombre = Main.scanner.nextLine();
        System.out.println();
    }
}