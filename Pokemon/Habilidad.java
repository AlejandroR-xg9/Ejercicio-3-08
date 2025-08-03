public class Habilidad{
    private String Nombre;
    private String Efecto;
    private int Probabilidad;
    private String Tipo;

public Habilidad(String nombre, String efecto, int probabilidad, String tipo){
    this.Nombre = nombre;
    this.Efecto = efecto;
    this.Probabilidad = probabilidad;
    this.Tipo = tipo;

}
    public String getNombre() {
        return Nombre;
    }
    public void setNombre(String nombre) {
        Nombre = nombre;
    }
    public String getEfecto() {
        return Efecto;
    }
    public void setEfecto(String efecto) {
        Efecto = efecto;
    }
    public int getProbabilidad() {
        return Probabilidad;
    }
    public void setProbabilidad(int probabilidad) {
        Probabilidad = probabilidad;
    }
    public String getTipo() {
        return Tipo;
    }
    public void setTipo(String tipo) {
        Tipo = tipo;
    }
    
}