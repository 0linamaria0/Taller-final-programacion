import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        // Crear recursos
        Recurso sala = new Recurso(1, "Sala de Estudio 101");

        
        Estudiante est = new Estudiante(1, "Lina Londoño", "Tecnología en Sistemas");
        Profesor prof = new Profesor(2, "Cristian Echeverri", "Ingeniería");

        // ArrayList de reservas
        ArrayList<Reserva> reservas = new ArrayList<>();

        // Crear reservas
        Reserva r1 = new Reserva(1, est, sala, "2025-11-25 10:00");
        Reserva r2 = new Reserva(2, prof, sala, "2025-11-25 11:00");

        reservas.add(r1);
        reservas.add(r2);

        // Mostrar información
        System.out.println("=== Información de Usuarios ===");
        est.mostrarInfoUsuario();
        est.mostrarPrograma();
        prof.mostrarInfoUsuario();
        prof.mostrarDepartamento();

        System.out.println("\n=== Información de Recurso ===");
        sala.mostrarInfoRecurso();

        System.out.println("\n=== Información de Reservas ===");
        for (Reserva r : reservas) {
            r.mostrarInfoReserva();
            System.out.println();
        } 

            //Ejemplo run Usuario
        /*Usuario u = new Usuario(1, "Lina Londoño");
        u.mostrarInfoUsuario();
         System.out.println(u); */

    }
}
