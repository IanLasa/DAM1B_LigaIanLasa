import java.util.*;
public class Liga {

    private String pais;
    private int numMaxEquipos;
    private Equipo[] ListadoEquipos;

    public Liga(String pais){

    }

    public void mostrarListadoEquipos(){
        System.out.println(Arrays.toString(ListadoEquipos));
    }

    public int getNumEquipos() {
        return -1; // por hacer
    }

    public Equipo getEquipo(String nombreEquipo){
        return new Equipo("Marco", "Madrid"); // por hacer
    }

    public String getPais() {
        return pais;
    }

    public void anyadirEquipo(Equipo equipo){
        
    }

}
