import java.util.HashSet;
import java.util.Set;
import java.util.Objects;

public class Localidad {
    private Long id;
    private String nombre;
    private Provincia provincia;
    private Set<Domicilio> domicilios = new HashSet<>();

    public Localidad(Long id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public Provincia getProvincia() {
        return provincia;
    }

    public void setProvincia(Provincia provincia) {
        this.provincia = provincia;
    }

    public Set<Domicilio> getDomicilios() {
        return domicilios;
    }

    public void agregarDomicilio(Domicilio d) {
        domicilios.add(d);
        d.setLocalidad(this);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Localidad)) return false;
        Localidad that = (Localidad) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Localidad{" +
                "nombre='" + nombre + '\'' +
                ", id=" + id +
                '}';
    }
}
