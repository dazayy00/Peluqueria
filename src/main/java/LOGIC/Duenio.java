package LOGIC;

public class Duenio {
    private int idduenio;
    private String nombre;
    private String celDuenio;

    public Duenio() {
    }

    public Duenio(int idduenio, String nombre, String celDuenio) {
        this.idduenio = idduenio;
        this.nombre = nombre;
        this.celDuenio = celDuenio;
    }

    public int getIdduenio() {
        return idduenio;
    }

    public void setIdduenio(int idduenio) {
        this.idduenio = idduenio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCelDuenio() {
        return celDuenio;
    }

    public void setCelDuenio(String celDuenio) {
        this.celDuenio = celDuenio;
    }
    
}
