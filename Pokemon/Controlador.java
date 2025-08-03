public class Controlador{

Habilidad[] HabilidadArray = {
new Habilidad("LlamaFinal", "AtaqueUp", (int) (Math.random()*(100 - 1 + 1) + 1), "Fuego"),
new Habilidad("EscudoNatural", "DefensaUp", (int) (Math.random()*(100 - 1 +1) + 1), "Planta"),
new Habilidad("ImpactoRelampago", "RivalDefensaDown", (int) (Math.random()*(100 - 1 +1) + 1), "Electrico"),
new Habilidad("HidroChorro", "RivalAtaqueDown", (int) (Math.random()*(100 - 1 +1) + 1), "Agua")
};


Pokemon[] PokemonArray = {
new Pokemon("Charmander", "Fuego", 10, 10),
new Pokemon("Bulbasaur", "Planta", 10, 10),
new Pokemon("Squirtle", "Agua", 10, 10),
new Pokemon("Pikachu", "Electrico", 10, 10),
new Pokemon("Mudkip", "Agua", 10, 10),
new Pokemon("Treeko", "Planta", 10, 10),
new Pokemon("Torchic", "Fuego", 10, 10),
new Pokemon("Electrike", "Electrico", 10, 10)
};


public void asignarHabilidades() {
    for (Pokemon p : PokemonArray) {
        for (Habilidad h : HabilidadArray) {
            if (p.getTipo().equalsIgnoreCase(h.getTipo())) {
                p.setHabilidadEs(h);
                break;
            }
        }
    }
}

public void aplicarHabilidad(Pokemon atacante, Pokemon defensor) {
    Habilidad habilidad = atacante.getHabilidadEs();
    String efecto = habilidad.getEfecto();

    switch (efecto) {
        case "AtaqueUp":
            atacante.setAtaque(atacante.getAtaque() + 10);
            System.out.println(atacante.getNombre() + " usó " + habilidad.getNombre() + " y su ataque subió a " + atacante.getAtaque());
            break;

        case "DefensaUp":
            atacante.setDefensa(atacante.getDefensa() + 10);
            System.out.println(atacante.getNombre() + " usó " + habilidad.getNombre() + " y su defensa subió a " + atacante.getDefensa());
            break;

        case "RivalDefensaDown":
            defensor.setDefensa(defensor.getDefensa() - 10);
            System.out.println(atacante.getNombre() + " usó " + habilidad.getNombre() + " y la defensa de " + defensor.getNombre() + " bajó a " + defensor.getDefensa());
            break;

        case "RivalAtaqueDown":
            defensor.setAtaque(defensor.getAtaque() - 10);
            System.out.println(atacante.getNombre() + " usó " + habilidad.getNombre() + " y el ataque de " + defensor.getNombre() + " bajó a " + defensor.getAtaque());
            break;

    }
}

}


