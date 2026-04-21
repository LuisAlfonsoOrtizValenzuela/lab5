import java.util.*;

public class Campeonato {
    public static void main(String[] args) {

        ArrayList<CocheDeCarreras> coches = new ArrayList<>();

        coches.add(new PrototipoLM("TOYOTA", "SUPRA", 400, false));
        coches.add(new PrototipoLM("PEUGOT", "305A", 350, true));

        coches.add(new GranTurismo("NISSAN", "GTR", 310, 75));
        coches.add(new GranTurismo("LAMBORGINI", "VENENO", 400, 40));

        for(CocheDeCarreras c : coches) {

            c.mostrarDatos();
            c.competir();
        }

    }
}