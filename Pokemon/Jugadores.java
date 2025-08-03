import java.util.ArrayList;

public class Jugadores {
    private ArrayList<Pokemon> Pokemones = new ArrayList<>();
    private int Ronda;
    private int Victoria;
    
    public ArrayList<Pokemon> getPokemones() {
        return Pokemones;
    }
    public void addPokemon(Pokemon pokemon) {
        Pokemones.add(pokemon);
    }
    public int getRonda() {
        return Ronda;
    }
    public void setRonda(int ronda) {
        Ronda = ronda;
    }
    public int getVictoria() {
        return Victoria;
    }
    public void setVictoria(int victoria) {
        Victoria = victoria;
    }
    
    
}
