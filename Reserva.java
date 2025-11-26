public class Reserva {
    private int id;
    private Usuario usuario;
    private Recurso recurso;
    private String fechaHora;

    public Reserva(int id, Usuario usuario, Recurso recurso, String fechaHora) {
        this.id = id;
        this.usuario = usuario;
        this.recurso = recurso;
        this.fechaHora = fechaHora;
    }

    public void mostrarInfoReserva() {
        System.out.println("Reserva ID: " + id);
        System.out.println("Fecha y hora: " + fechaHora);
        System.out.println("Usuario: " + usuario);
        System.out.println("Recurso: " + recurso);
    }

    @Override
    public String toString() {
        return "Reserva{id=" + id + ", usuario=" + usuario.getNombre() +
               ", recurso=" + recurso.toString() +
               ", fechaHora='" + fechaHora + "'}";
    }
}
