public class Usuario {
    private int id;
    private String nombre;

    public Usuario(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int getId() { 
        return id; 
    }
    
    public String getNombre() { 
        return nombre; 
    }

    public void mostrarInfoUsuario() {
        System.out.println("Usuario ID: " + id + ", Nombre: " + nombre);
    }

    @Override
    public String toString() {
        return "Usuario{id=" + id + ", nombre='" + nombre + "'}";
    }
}
