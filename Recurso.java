public class Recurso {
    private int id;
    private String nombre;

    public Recurso(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public void mostrarInfoRecurso() {
        System.out.println("Recurso ID: " + id + ", Nombre: " + nombre);
    }

    @Override
    public String toString() {
        return "Recurso{id=" + id + ", nombre='" + nombre + "'}";
    }
}
