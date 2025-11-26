public class Profesor extends Usuario {
    private String departamento;

    public Profesor(int id, String nombre, String departamento) {
        super(id, nombre);
        this.departamento = departamento;
    }

    public void mostrarDepartamento() {
        System.out.println("Departamento: " + departamento);
    }

    @Override
    public String toString() {
        return "Profesor{id=" + getId() + ", nombre='" + getNombre() +
               "', departamento='" + departamento + "'}";
    }
}
    