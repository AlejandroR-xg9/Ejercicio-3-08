import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Controlador control = new Controlador();
        Jugadores jugador1 = new Jugadores();
        Jugadores jugador2 = new Jugadores();

        // --- Elección de Pokémon ---
        System.out.println("Elige tus Pokémon (1-8):");
        for (int i = 0; i < control.PokemonArray.length; i++) {
            System.out.println((i + 1) + ". " + control.PokemonArray[i].getNombre());
        }

        for (int x = 0; x < 4; x++) {
            System.out.println("\nJugador 1, elige tu Pokémon #" + (x + 1) + ": ");
            int opcion1 = scanner.nextInt();
            jugador1.addPokemon(control.PokemonArray[opcion1 - 1]);

            System.out.println("Jugador 2, elige tu Pokémon #" + (x + 1) + ": ");
            int opcion2 = scanner.nextInt();
            jugador2.addPokemon(control.PokemonArray[opcion2 - 1]);
        }

        // Asignar habilidades por tipo a todos los Pokémon
        control.asignarHabilidades();

    
        int rondasJugador1 = 0;
        int rondasJugador2 = 0;

        for (int i = 0; i < 4; i++) {
            Pokemon p1 = jugador1.getPokemones().get(i);
            Pokemon p2 = jugador2.getPokemones().get(i);

            System.out.println("\n--- Ronda " + (i + 1) + " ---");
            System.out.println("Jugador 1: " + p1.getNombre() + " (ATQ: " + p1.getAtaque() + ", DEF: " + p1.getDefensa() + ")");
            System.out.println("Jugador 2: " + p2.getNombre() + " (ATQ: " + p2.getAtaque() + ", DEF: " + p2.getDefensa() + ")");

            
            System.out.println("Jugador 1, ¿quieres usar la habilidad especial de " + p1.getNombre() + " (" + p1.getHabilidadEs().getNombre() + ")? (y/n)");
            String usar1 = scanner.next();
            if (usar1.equals("y")) {
                control.aplicarHabilidad(p1, p2);
            }

            
            System.out.println("Jugador 2, ¿quieres usar la habilidad especial de " + p2.getNombre() + " (" + p2.getHabilidadEs().getNombre() + ")? (y/n)");
            String usar2 = scanner.next();
            if (usar2.equals("y")) {
                control.aplicarHabilidad(p2, p1);
            }

            
            int poder1 = p1.getAtaque() - p2.getDefensa();
            int poder2 = p2.getAtaque() - p1.getDefensa();

            System.out.println("\nResultado de la batalla:");
            if (poder1 > poder2) {
                System.out.println(p1.getNombre() + " gana la ronda");
                rondasJugador1++;
            } else if (poder2 > poder1) {
                System.out.println(p2.getNombre() + " gana la ronda");
                rondasJugador2++;
            } else {
                System.out.println("Empate en la ronda");
            }
        }

        // --- Resultado final ---
        System.out.println("\n--- RESULTADO FINAL ---");
        System.out.println("Rondas ganadas por Jugador 1: " + rondasJugador1);
        System.out.println("Rondas ganadas por Jugador 2: " + rondasJugador2);

        if (rondasJugador1 > rondasJugador2) {
            System.out.println("Jugador 1 gana el combate");
        } else if (rondasJugador2 > rondasJugador1) {
            System.out.println("Jugador 2 gana el combate");
        } else {
            System.out.println("El combate termina en empate");
        }

        scanner.close();
    }
}