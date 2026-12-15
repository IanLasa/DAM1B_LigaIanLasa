import java.util.*;
public class Liga {

    private String pais;
    private final int numMaxEquipos = 20;
    private Equipo[] listadoEquipos;

    public Liga(String pais){
        this.pais = pais;
        listadoEquipos = new Equipo[numMaxEquipos];
    }

    public void mostrarListadoEquipos(){
        System.out.println(Arrays.toString(listadoEquipos));
    }

    public int getNumEquipos() {
        int counter = 0;

        for (Equipo E : listadoEquipos){
            if (E == null) break;
            counter ++;
        }
        return counter;
    }

    public Equipo getEquipo(String nombreEquipo){

        for (Equipo E : listadoEquipos){
            if (E.getNombre().equals(nombreEquipo)){
                return E;
            }
        }
        System.out.println("No hay un equipo con ese nombre...");
        return null;
    }

    public String getPais() {
        return pais;
    }

    public void anyadirEquipo(Equipo equipo){
        listadoEquipos[getNumEquipos()] = equipo;
    }

}
