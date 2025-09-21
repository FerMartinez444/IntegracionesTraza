import java.util.HashSet;
import java.util.Set;
import java.util.Objects;

public class Pais {
    private Long id;
    private String nombre;
    private Set<Provincia> provincias = new HashSet<>();

    public Pais(Long id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public Long getId() {
        return id;
    }

    public Set<Provincia> getProvincias() {
        return provincias;
    }

    public void agregarProvincia(Provincia p) {
         provincias.add(p);
         p.setPais(this);
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Pais)) return false;
        Pais that = (Pais) o;
        return Objects.equals(id, this.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Pais{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                '}';
    }
}
