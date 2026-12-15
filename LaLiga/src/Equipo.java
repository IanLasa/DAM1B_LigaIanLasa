import java.util.*;

public class Equipo {

    private String nombre;
    private String ciudad;
    private int numMaxJugadores;
    private Jugador[] ListaJugadores;

    public Equipo(String nombre, String ciudad){

    }

    public String getNombre() {
        return nombre;
    }

    public String getCiudad() {
        return ciudad;
    }

    public int getNumMaxJugadores() {
        return numMaxJugadores;
    }

    public void mostrarListaJugadores(){
        System.out.println(Arrays.toString(ListaJugadores));
    }

    public void adquirirJugador(Jugador jugador){

    }

    public void venderJugador(String nombreJugador){

    }
}
