public class Estudiante extends Usuario {
    private String programa;

    public Estudiante(int id, String nombre, String programa) {
        super(id, nombre);
        this.programa = programa;
    }

    public void mostrarPrograma() {
        System.out.println("Programa del estudiante: " + programa);
    }

    @Override
    public String toString() {
        return "Estudiante{id=" + getId() + ", nombre='" + getNombre() +
               "', programa='" + programa + "'}";
    }
}
