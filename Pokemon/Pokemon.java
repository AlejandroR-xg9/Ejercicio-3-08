public class Pokemon{
    private String Nombre;
    private String Tipo;
    private int Ataque;
    private int Defensa;
    private Habilidad HabilidadEs;

    public Pokemon(String nombre, String tipo, int ataque, int defensa){
        this.Nombre = nombre;
        this.Tipo = tipo;
        this.Ataque = ataque;
        this.Defensa = defensa;
    }
    
    public String getNombre() {
        return Nombre;
    }
    public void setNombre(String nombre) {
        Nombre = nombre;
    }
    public String getTipo() {
        return Tipo;
    }
    public void setTipo(String tipo) {
        Tipo = tipo;
    }
    public int getAtaque() {
        return Ataque;
    }
    public void setAtaque(int ataque) {
        Ataque = ataque;
    }
    public int getDefensa() {
        return Defensa;
    }
    public void setDefensa(int defensa) {
        Defensa = defensa;
    }

    public Habilidad getHabilidadEs() {
        return HabilidadEs;
    }

    public void setHabilidadEs(Habilidad habilidadEs) {
        HabilidadEs = habilidadEs;
    }
    
}