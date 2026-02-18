import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Scanner;

public class EliminarDuplicados {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ArrayList<String> listaNombres = new ArrayList<>();

        System.out.println("Pon nombres, escribe 'fin' para acabar:");

        while (true) {
            String nombre = scanner.nextLine();

            if (nombre.equalsIgnoreCase("fin")) {
                break;
            }

            listaNombres.add(nombre);
        }

        HashSet<String> conjuntoSinDuplicados = new HashSet<>(listaNombres);

        ArrayList<String> listaFinal = new ArrayList<>(conjuntoSinDuplicados);

        Collections.sort(listaFinal);

        System.out.println("\nLista sin duplicados y ordenada alfabéticamente:");
        for (String nombre : listaFinal) {
            System.out.println(nombre);
        }

        scanner.close();
    }
}
