import java.util.*;

public class Equipo {

    private String nombre;
    private String ciudad;
    private final int numMaxJugadores = 22;
    private Jugador[] listaJugadores;

    public Equipo(String nombre, String ciudad){
        this.nombre = nombre;
        this.ciudad = ciudad;


        listaJugadores = new Jugador[numMaxJugadores];
    }

    public String getNombre() {
        return nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public int getNumJugadores() {
        int counter = 0;

        for (Jugador j : listaJugadores){
            if (j == null) break;
            counter++;
        }
        return counter;
    }

    public void mostrarListaJugadores(){
        System.out.println(Arrays.toString(listaJugadores));
    }

    public void adquirirJugador(Jugador jugador){

        if (getNumJugadores() == 22){
            System.out.println("El equipo esta lleno. Tendrás que vender a alguien...");
        } else {
            listaJugadores[getNumJugadores() - 1] = jugador;
        }
    }

    public void venderJugador(String nombreJugador){
        boolean encontrado = false;
        for (int i = 0; i < getNumJugadores(); i++){
            if (encontrado){
                listaJugadores[i - 1] = listaJugadores[i];
            }
            if (listaJugadores[i].getNombre().equals(nombreJugador)){
                encontrado = true;
            }
        }
        if(encontrado){
            listaJugadores[getNumJugadores() - 1] = null;
        } else {
            System.out.println("No se ha encontrado el jugador...");
        }
    }
}
